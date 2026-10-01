// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link Double3Ops} whose leading storage
 * parameter is a {@link java.nio.ByteBuffer}. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code Double3Ops}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class Double3OpsKernelsByteBuffer {
    private Double3OpsKernelsByteBuffer() {}

    public static java.nio.ByteBuffer add_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.add_unsafe(_destBase, _srcBase, otherX, otherY, otherZ);
        return dest;
    }

    public static java.nio.ByteBuffer add_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, otherX + _selfx);
        dest.putDouble(destOffset + 8, otherY + _selfy);
        dest.putDouble(destOffset + 16, otherZ + _selfz);
        return dest;
    }

    public static java.nio.ByteBuffer add_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3OpsKernelsAddress.add_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.ByteBuffer add_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        dest.putDouble(destOffset, _otherx + _selfx);
        dest.putDouble(destOffset + 8, _othery + _selfy);
        dest.putDouble(destOffset + 16, _otherz + _selfz);
        return dest;
    }

    public static java.nio.ByteBuffer div_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double scalar) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.div_unsafe(_destBase, _srcBase, scalar);
        return dest;
    }

    public static java.nio.ByteBuffer div_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double scalar) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, _selfx / scalar);
        dest.putDouble(destOffset + 8, _selfy / scalar);
        dest.putDouble(destOffset + 16, _selfz / scalar);
        return dest;
    }

    public static java.nio.ByteBuffer div_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.div_unsafe(_destBase, _srcBase, otherX, otherY, otherZ);
        return dest;
    }

    public static java.nio.ByteBuffer div_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, _selfx / otherX);
        dest.putDouble(destOffset + 8, _selfy / otherY);
        dest.putDouble(destOffset + 16, _selfz / otherZ);
        return dest;
    }

    public static java.nio.ByteBuffer div_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3OpsKernelsAddress.div_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.ByteBuffer div_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        dest.putDouble(destOffset, _selfx / _otherx);
        dest.putDouble(destOffset + 8, _selfy / _othery);
        dest.putDouble(destOffset + 16, _selfz / _otherz);
        return dest;
    }

    public static java.nio.ByteBuffer fma_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double b, double cX, double cY, double cZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.fma_unsafe(_destBase, _srcBase, b, cX, cY, cZ);
        return dest;
    }

    public static java.nio.ByteBuffer fma_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double b, double cX, double cY, double cZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            dest.putDouble(destOffset, java.lang.Math.fma(_selfx, b, cX));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(_selfy, b, cY));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(_selfz, b, cZ));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            dest.putDouble(destOffset, _selfx * b + cX);
            dest.putDouble(destOffset + 8, _selfy * b + cY);
            dest.putDouble(destOffset + 16, _selfz * b + cZ);
            return dest;
        }
    }

    public static java.nio.ByteBuffer fma_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer c, int cOffset, double b) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _cBase = UnsafeOpsHolder.U.getLong(c, UnsafeCopy.BB_ADDRESS_OFFSET) + cOffset;
        Double3OpsKernelsAddress.fma_unsafe(_destBase, _srcBase, _cBase, b);
        return dest;
    }

    public static java.nio.ByteBuffer fma_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer c, int cOffset, double b) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _cx = c.getDouble(cOffset);
            double _cy = c.getDouble(cOffset + 8);
            double _cz = c.getDouble(cOffset + 16);
            dest.putDouble(destOffset, java.lang.Math.fma(_selfx, b, _cx));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(_selfy, b, _cy));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(_selfz, b, _cz));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _cx = c.getDouble(cOffset);
            double _cy = c.getDouble(cOffset + 8);
            double _cz = c.getDouble(cOffset + 16);
            dest.putDouble(destOffset, _selfx * b + _cx);
            dest.putDouble(destOffset + 8, _selfy * b + _cy);
            dest.putDouble(destOffset + 16, _selfz * b + _cz);
            return dest;
        }
    }

    public static java.nio.ByteBuffer fma_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double bX, double bY, double bZ, double cX, double cY, double cZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.fma_unsafe(_destBase, _srcBase, bX, bY, bZ, cX, cY, cZ);
        return dest;
    }

    public static java.nio.ByteBuffer fma_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double bX, double bY, double bZ, double cX, double cY, double cZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            dest.putDouble(destOffset, java.lang.Math.fma(_selfx, bX, cX));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(_selfy, bY, cY));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(_selfz, bZ, cZ));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            dest.putDouble(destOffset, _selfx * bX + cX);
            dest.putDouble(destOffset + 8, _selfy * bY + cY);
            dest.putDouble(destOffset + 16, _selfz * bZ + cZ);
            return dest;
        }
    }

    public static java.nio.ByteBuffer fma_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer b, int bOffset, java.nio.ByteBuffer c, int cOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _bBase = UnsafeOpsHolder.U.getLong(b, UnsafeCopy.BB_ADDRESS_OFFSET) + bOffset;
        long _cBase = UnsafeOpsHolder.U.getLong(c, UnsafeCopy.BB_ADDRESS_OFFSET) + cOffset;
        Double3OpsKernelsAddress.fma_unsafe(_destBase, _srcBase, _bBase, _cBase);
        return dest;
    }

    public static java.nio.ByteBuffer fma_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer b, int bOffset, java.nio.ByteBuffer c, int cOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _bx = b.getDouble(bOffset);
            double _by = b.getDouble(bOffset + 8);
            double _bz = b.getDouble(bOffset + 16);
            double _cx = c.getDouble(cOffset);
            double _cy = c.getDouble(cOffset + 8);
            double _cz = c.getDouble(cOffset + 16);
            dest.putDouble(destOffset, java.lang.Math.fma(_selfx, _bx, _cx));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(_selfy, _by, _cy));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(_selfz, _bz, _cz));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _bx = b.getDouble(bOffset);
            double _by = b.getDouble(bOffset + 8);
            double _bz = b.getDouble(bOffset + 16);
            double _cx = c.getDouble(cOffset);
            double _cy = c.getDouble(cOffset + 8);
            double _cz = c.getDouble(cOffset + 16);
            dest.putDouble(destOffset, _selfx * _bx + _cx);
            dest.putDouble(destOffset + 8, _selfy * _by + _cy);
            dest.putDouble(destOffset + 16, _selfz * _bz + _cz);
            return dest;
        }
    }

    public static java.nio.ByteBuffer mul_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double scalar) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.mul_unsafe(_destBase, _srcBase, scalar);
        return dest;
    }

    public static java.nio.ByteBuffer mul_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double scalar) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, scalar * _selfx);
        dest.putDouble(destOffset + 8, scalar * _selfy);
        dest.putDouble(destOffset + 16, scalar * _selfz);
        return dest;
    }

    public static java.nio.ByteBuffer mul_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.mul_unsafe(_destBase, _srcBase, otherX, otherY, otherZ);
        return dest;
    }

    public static java.nio.ByteBuffer mul_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, otherX * _selfx);
        dest.putDouble(destOffset + 8, otherY * _selfy);
        dest.putDouble(destOffset + 16, otherZ * _selfz);
        return dest;
    }

    public static java.nio.ByteBuffer mul_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3OpsKernelsAddress.mul_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.ByteBuffer mul_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        dest.putDouble(destOffset, _otherx * _selfx);
        dest.putDouble(destOffset + 8, _othery * _selfy);
        dest.putDouble(destOffset + 16, _otherz * _selfz);
        return dest;
    }

    public static java.nio.ByteBuffer negate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.negate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer negate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, -_selfx);
        dest.putDouble(destOffset + 8, -_selfy);
        dest.putDouble(destOffset + 16, -_selfz);
        return dest;
    }

    public static java.nio.ByteBuffer sub_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.sub_unsafe(_destBase, _srcBase, otherX, otherY, otherZ);
        return dest;
    }

    public static java.nio.ByteBuffer sub_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, _selfx - otherX);
        dest.putDouble(destOffset + 8, _selfy - otherY);
        dest.putDouble(destOffset + 16, _selfz - otherZ);
        return dest;
    }

    public static java.nio.ByteBuffer sub_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3OpsKernelsAddress.sub_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.ByteBuffer sub_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        dest.putDouble(destOffset, _selfx - _otherx);
        dest.putDouble(destOffset + 8, _selfy - _othery);
        dest.putDouble(destOffset + 16, _selfz - _otherz);
        return dest;
    }

    public static java.nio.ByteBuffer makeUniformDirection_unsafe(java.nio.ByteBuffer dest, int destOffset, double u, double v) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3OpsKernelsAddress.makeUniformDirection_unsafe(_destBase, u, v);
        return dest;
    }

    public static java.nio.ByteBuffer makeUniformDirection_api(java.nio.ByteBuffer dest, int destOffset, double u, double v) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _t0 = v * 6.283185307179586;
            double _t3 = 2.0 * java.lang.Math.sqrt(java.lang.Math.fma(-u, u, u));
            dest.putDouble(destOffset, _t3 * Math.cosWithSin(_t0));
            dest.putDouble(destOffset + 8, _t3 * Math.sinWithCos(_t0));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(2.0, u, -1.0));
            return dest;
        } else {
            double _t0 = v * 6.283185307179586;
            double _t3 = 2.0 * java.lang.Math.sqrt(u * (1 - u));
            dest.putDouble(destOffset, _t3 * Math.cosWithSin(_t0));
            dest.putDouble(destOffset + 8, _t3 * Math.sinWithCos(_t0));
            dest.putDouble(destOffset + 16, 2.0 * u - 1.0);
            return dest;
        }
    }

    public static java.nio.ByteBuffer set_unsafe(java.nio.ByteBuffer dest, int destOffset, double vX, double vY, double vZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3OpsKernelsAddress.set_unsafe(_destBase, vX, vY, vZ);
        return dest;
    }

    public static java.nio.ByteBuffer set_api(java.nio.ByteBuffer dest, int destOffset, double vX, double vY, double vZ) {
        dest.putDouble(destOffset, vX);
        dest.putDouble(destOffset + 8, vY);
        dest.putDouble(destOffset + 16, vZ);
        return dest;
    }

    public static java.nio.ByteBuffer set_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer v, int vOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _vBase = UnsafeOpsHolder.U.getLong(v, UnsafeCopy.BB_ADDRESS_OFFSET) + vOffset;
        Double3OpsKernelsAddress.set_unsafe(_destBase, _vBase);
        return dest;
    }

    public static java.nio.ByteBuffer set_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer v, int vOffset) {
        double _vx = v.getDouble(vOffset);
        double _vy = v.getDouble(vOffset + 8);
        double _vz = v.getDouble(vOffset + 16);
        dest.putDouble(destOffset, _vx);
        dest.putDouble(destOffset + 8, _vy);
        dest.putDouble(destOffset + 16, _vz);
        return dest;
    }

    public static java.nio.ByteBuffer set_unsafe(java.nio.ByteBuffer dest, int destOffset, double s) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3OpsKernelsAddress.set_unsafe(_destBase, s);
        return dest;
    }

    public static java.nio.ByteBuffer set_api(java.nio.ByteBuffer dest, int destOffset, double s) {
        dest.putDouble(destOffset, s);
        dest.putDouble(destOffset + 8, s);
        dest.putDouble(destOffset + 16, s);
        return dest;
    }

    public static java.nio.ByteBuffer makeZero_unsafe(java.nio.ByteBuffer dest, int destOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        Double3OpsKernelsAddress.makeZero_unsafe(_destBase);
        return dest;
    }

    public static java.nio.ByteBuffer makeZero_api(java.nio.ByteBuffer dest, int destOffset) {
        dest.putDouble(destOffset, 0.0);
        dest.putDouble(destOffset + 8, 0.0);
        dest.putDouble(destOffset + 16, 0.0);
        return dest;
    }

    public static java.nio.ByteBuffer bezier_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z, double p3X, double p3Y, double p3Z, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.bezier_unsafe(_destBase, _srcBase, p1X, p1Y, p1Z, p2X, p2Y, p2Z, p3X, p3Y, p3Z, t);
        return dest;
    }

    public static java.nio.ByteBuffer bezier_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z, double p3X, double p3Y, double p3Z, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return bezier_api_mulAdd(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p2X, p2Y, p2Z, p3X, p3Y, p3Z, t);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = 1.0 - t;
        double _t3 = t * t * t;
        double _t4 = _t0 * 3.0 * t;
        double _t6 = _t0 * _t0 * _t0;
        dest.putDouble(destOffset, java.lang.Math.fma(java.lang.Math.fma(t, p2X, p1X * _t0), _t4, java.lang.Math.fma(p3X, _t3, _selfx * _t6)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(java.lang.Math.fma(t, p2Y, p1Y * _t0), _t4, java.lang.Math.fma(p3Y, _t3, _selfy * _t6)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(java.lang.Math.fma(t, p2Z, p1Z * _t0), _t4, java.lang.Math.fma(p3Z, _t3, _selfz * _t6)));
        return dest;
    }

    /** {@code bezier_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer bezier_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z, double p3X, double p3Y, double p3Z, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = 1.0 - t;
        double _t3 = t * t * t;
        double _t4 = _t0 * 3.0 * t;
        double _t6 = _t0 * _t0 * _t0;
        dest.putDouble(destOffset, (t * p2X + p1X * _t0) * _t4 + (p3X * _t3 + _selfx * _t6));
        dest.putDouble(destOffset + 8, (t * p2Y + p1Y * _t0) * _t4 + (p3Y * _t3 + _selfy * _t6));
        dest.putDouble(destOffset + 16, (t * p2Z + p1Z * _t0) * _t4 + (p3Z * _t3 + _selfz * _t6));
        return dest;
    }

    public static java.nio.ByteBuffer bezier_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, java.nio.ByteBuffer p3, int p3Offset, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _p1Base = UnsafeOpsHolder.U.getLong(p1, UnsafeCopy.BB_ADDRESS_OFFSET) + p1Offset;
        long _p2Base = UnsafeOpsHolder.U.getLong(p2, UnsafeCopy.BB_ADDRESS_OFFSET) + p2Offset;
        long _p3Base = UnsafeOpsHolder.U.getLong(p3, UnsafeCopy.BB_ADDRESS_OFFSET) + p3Offset;
        Double3OpsKernelsAddress.bezier_unsafe(_destBase, _srcBase, _p1Base, _p2Base, _p3Base, t);
        return dest;
    }

    public static java.nio.ByteBuffer bezier_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, java.nio.ByteBuffer p3, int p3Offset, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return bezier_api_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _p1x = p1.getDouble(p1Offset);
        double _p1y = p1.getDouble(p1Offset + 8);
        double _p1z = p1.getDouble(p1Offset + 16);
        double _p2x = p2.getDouble(p2Offset);
        double _p2y = p2.getDouble(p2Offset + 8);
        double _p2z = p2.getDouble(p2Offset + 16);
        double _p3x = p3.getDouble(p3Offset);
        double _p3y = p3.getDouble(p3Offset + 8);
        double _p3z = p3.getDouble(p3Offset + 16);
        double _t0 = 1.0 - t;
        double _t3 = t * t * t;
        double _t4 = _t0 * 3.0 * t;
        double _t6 = _t0 * _t0 * _t0;
        dest.putDouble(destOffset, java.lang.Math.fma(java.lang.Math.fma(t, _p2x, _p1x * _t0), _t4, java.lang.Math.fma(_p3x, _t3, _selfx * _t6)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(java.lang.Math.fma(t, _p2y, _p1y * _t0), _t4, java.lang.Math.fma(_p3y, _t3, _selfy * _t6)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(java.lang.Math.fma(t, _p2z, _p1z * _t0), _t4, java.lang.Math.fma(_p3z, _t3, _selfz * _t6)));
        return dest;
    }

    /** {@code bezier_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer bezier_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, java.nio.ByteBuffer p3, int p3Offset, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _p1x = p1.getDouble(p1Offset);
        double _p1y = p1.getDouble(p1Offset + 8);
        double _p1z = p1.getDouble(p1Offset + 16);
        double _p2x = p2.getDouble(p2Offset);
        double _p2y = p2.getDouble(p2Offset + 8);
        double _p2z = p2.getDouble(p2Offset + 16);
        double _p3x = p3.getDouble(p3Offset);
        double _p3y = p3.getDouble(p3Offset + 8);
        double _p3z = p3.getDouble(p3Offset + 16);
        double _t0 = 1.0 - t;
        double _t3 = t * t * t;
        double _t4 = _t0 * 3.0 * t;
        double _t6 = _t0 * _t0 * _t0;
        dest.putDouble(destOffset, (t * _p2x + _p1x * _t0) * _t4 + (_p3x * _t3 + _selfx * _t6));
        dest.putDouble(destOffset + 8, (t * _p2y + _p1y * _t0) * _t4 + (_p3y * _t3 + _selfy * _t6));
        dest.putDouble(destOffset + 16, (t * _p2z + _p1z * _t0) * _t4 + (_p3z * _t3 + _selfz * _t6));
        return dest;
    }

    public static java.nio.ByteBuffer bezier2_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.bezier2_unsafe(_destBase, _srcBase, p1X, p1Y, p1Z, p2X, p2Y, p2Z, t);
        return dest;
    }

    public static java.nio.ByteBuffer bezier2_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t0 = t * t;
            double _t1 = 1.0 - t;
            double _t3 = (t + t) * _t1;
            double _t4 = _t1 * _t1;
            dest.putDouble(destOffset, java.lang.Math.fma(p2X, _t0, java.lang.Math.fma(p1X, _t3, _selfx * _t4)));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(p2Y, _t0, java.lang.Math.fma(p1Y, _t3, _selfy * _t4)));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(p2Z, _t0, java.lang.Math.fma(p1Z, _t3, _selfz * _t4)));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t0 = t * t;
            double _t1 = 1.0 - t;
            double _t3 = (t + t) * _t1;
            double _t4 = _t1 * _t1;
            dest.putDouble(destOffset, p2X * _t0 + (p1X * _t3 + _selfx * _t4));
            dest.putDouble(destOffset + 8, p2Y * _t0 + (p1Y * _t3 + _selfy * _t4));
            dest.putDouble(destOffset + 16, p2Z * _t0 + (p1Z * _t3 + _selfz * _t4));
            return dest;
        }
    }

    public static java.nio.ByteBuffer bezier2_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _p1Base = UnsafeOpsHolder.U.getLong(p1, UnsafeCopy.BB_ADDRESS_OFFSET) + p1Offset;
        long _p2Base = UnsafeOpsHolder.U.getLong(p2, UnsafeCopy.BB_ADDRESS_OFFSET) + p2Offset;
        Double3OpsKernelsAddress.bezier2_unsafe(_destBase, _srcBase, _p1Base, _p2Base, t);
        return dest;
    }

    public static java.nio.ByteBuffer bezier2_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return bezier2_api_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, t);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _p1x = p1.getDouble(p1Offset);
        double _p1y = p1.getDouble(p1Offset + 8);
        double _p1z = p1.getDouble(p1Offset + 16);
        double _p2x = p2.getDouble(p2Offset);
        double _p2y = p2.getDouble(p2Offset + 8);
        double _p2z = p2.getDouble(p2Offset + 16);
        double _t0 = t * t;
        double _t1 = 1.0 - t;
        double _t3 = (t + t) * _t1;
        double _t4 = _t1 * _t1;
        dest.putDouble(destOffset, java.lang.Math.fma(_p2x, _t0, java.lang.Math.fma(_p1x, _t3, _selfx * _t4)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_p2y, _t0, java.lang.Math.fma(_p1y, _t3, _selfy * _t4)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_p2z, _t0, java.lang.Math.fma(_p1z, _t3, _selfz * _t4)));
        return dest;
    }

    /** {@code bezier2_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer bezier2_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _p1x = p1.getDouble(p1Offset);
        double _p1y = p1.getDouble(p1Offset + 8);
        double _p1z = p1.getDouble(p1Offset + 16);
        double _p2x = p2.getDouble(p2Offset);
        double _p2y = p2.getDouble(p2Offset + 8);
        double _p2z = p2.getDouble(p2Offset + 16);
        double _t0 = t * t;
        double _t1 = 1.0 - t;
        double _t3 = (t + t) * _t1;
        double _t4 = _t1 * _t1;
        dest.putDouble(destOffset, _p2x * _t0 + (_p1x * _t3 + _selfx * _t4));
        dest.putDouble(destOffset + 8, _p2y * _t0 + (_p1y * _t3 + _selfy * _t4));
        dest.putDouble(destOffset + 16, _p2z * _t0 + (_p1z * _t3 + _selfz * _t4));
        return dest;
    }

    public static java.nio.ByteBuffer bezier2Tangent_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.bezier2Tangent_unsafe(_destBase, _srcBase, p1X, p1Y, p1Z, p2X, p2Y, p2Z, t);
        return dest;
    }

    public static java.nio.ByteBuffer bezier2Tangent_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t0 = t + t;
            double _t1 = java.lang.Math.fma(-2.0, t, 2.0);
            dest.putDouble(destOffset, java.lang.Math.fma(_t1, p1X - _selfx, (p2X - p1X) * _t0));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(_t1, p1Y - _selfy, (p2Y - p1Y) * _t0));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(_t1, p1Z - _selfz, (p2Z - p1Z) * _t0));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t0 = t + t;
            double _t1 = 2.0 * (1 - t);
            dest.putDouble(destOffset, _t1 * (p1X - _selfx) + (p2X - p1X) * _t0);
            dest.putDouble(destOffset + 8, _t1 * (p1Y - _selfy) + (p2Y - p1Y) * _t0);
            dest.putDouble(destOffset + 16, _t1 * (p1Z - _selfz) + (p2Z - p1Z) * _t0);
            return dest;
        }
    }

    public static java.nio.ByteBuffer bezier2Tangent_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _p1Base = UnsafeOpsHolder.U.getLong(p1, UnsafeCopy.BB_ADDRESS_OFFSET) + p1Offset;
        long _p2Base = UnsafeOpsHolder.U.getLong(p2, UnsafeCopy.BB_ADDRESS_OFFSET) + p2Offset;
        Double3OpsKernelsAddress.bezier2Tangent_unsafe(_destBase, _srcBase, _p1Base, _p2Base, t);
        return dest;
    }

    public static java.nio.ByteBuffer bezier2Tangent_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return bezier2Tangent_api_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, t);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _p1x = p1.getDouble(p1Offset);
        double _p1y = p1.getDouble(p1Offset + 8);
        double _p1z = p1.getDouble(p1Offset + 16);
        double _p2x = p2.getDouble(p2Offset);
        double _p2y = p2.getDouble(p2Offset + 8);
        double _p2z = p2.getDouble(p2Offset + 16);
        double _t0 = t + t;
        double _t1 = java.lang.Math.fma(-2.0, t, 2.0);
        dest.putDouble(destOffset, java.lang.Math.fma(_t1, _p1x - _selfx, (_p2x - _p1x) * _t0));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t1, _p1y - _selfy, (_p2y - _p1y) * _t0));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_t1, _p1z - _selfz, (_p2z - _p1z) * _t0));
        return dest;
    }

    /** {@code bezier2Tangent_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer bezier2Tangent_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _p1x = p1.getDouble(p1Offset);
        double _p1y = p1.getDouble(p1Offset + 8);
        double _p1z = p1.getDouble(p1Offset + 16);
        double _p2x = p2.getDouble(p2Offset);
        double _p2y = p2.getDouble(p2Offset + 8);
        double _p2z = p2.getDouble(p2Offset + 16);
        double _t0 = t + t;
        double _t1 = 2.0 * (1 - t);
        dest.putDouble(destOffset, _t1 * (_p1x - _selfx) + (_p2x - _p1x) * _t0);
        dest.putDouble(destOffset + 8, _t1 * (_p1y - _selfy) + (_p2y - _p1y) * _t0);
        dest.putDouble(destOffset + 16, _t1 * (_p1z - _selfz) + (_p2z - _p1z) * _t0);
        return dest;
    }

    public static java.nio.ByteBuffer bezierTangent_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z, double p3X, double p3Y, double p3Z, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.bezierTangent_unsafe(_destBase, _srcBase, p1X, p1Y, p1Z, p2X, p2Y, p2Z, p3X, p3Y, p3Z, t);
        return dest;
    }

    public static java.nio.ByteBuffer bezierTangent_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z, double p3X, double p3Y, double p3Z, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return bezierTangent_api_mulAdd(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p2X, p2Y, p2Z, p3X, p3Y, p3Z, t);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t1 = 1.0 - t;
        double _t2 = 3.0 * t * t;
        double _t5 = 6.0 * t * _t1;
        double _t6 = 3.0 * _t1 * _t1;
        dest.putDouble(destOffset, java.lang.Math.fma(p3X - p2X, _t2, java.lang.Math.fma(p1X - _selfx, _t6, (p2X - p1X) * _t5)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(p3Y - p2Y, _t2, java.lang.Math.fma(p1Y - _selfy, _t6, (p2Y - p1Y) * _t5)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(p3Z - p2Z, _t2, java.lang.Math.fma(p1Z - _selfz, _t6, (p2Z - p1Z) * _t5)));
        return dest;
    }

    /** {@code bezierTangent_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer bezierTangent_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z, double p3X, double p3Y, double p3Z, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t1 = 1.0 - t;
        double _t2 = 3.0 * t * t;
        double _t5 = 6.0 * t * _t1;
        double _t6 = 3.0 * _t1 * _t1;
        dest.putDouble(destOffset, (p3X - p2X) * _t2 + ((p1X - _selfx) * _t6 + (p2X - p1X) * _t5));
        dest.putDouble(destOffset + 8, (p3Y - p2Y) * _t2 + ((p1Y - _selfy) * _t6 + (p2Y - p1Y) * _t5));
        dest.putDouble(destOffset + 16, (p3Z - p2Z) * _t2 + ((p1Z - _selfz) * _t6 + (p2Z - p1Z) * _t5));
        return dest;
    }

    public static java.nio.ByteBuffer bezierTangent_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, java.nio.ByteBuffer p3, int p3Offset, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _p1Base = UnsafeOpsHolder.U.getLong(p1, UnsafeCopy.BB_ADDRESS_OFFSET) + p1Offset;
        long _p2Base = UnsafeOpsHolder.U.getLong(p2, UnsafeCopy.BB_ADDRESS_OFFSET) + p2Offset;
        long _p3Base = UnsafeOpsHolder.U.getLong(p3, UnsafeCopy.BB_ADDRESS_OFFSET) + p3Offset;
        Double3OpsKernelsAddress.bezierTangent_unsafe(_destBase, _srcBase, _p1Base, _p2Base, _p3Base, t);
        return dest;
    }

    public static java.nio.ByteBuffer bezierTangent_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, java.nio.ByteBuffer p3, int p3Offset, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return bezierTangent_api_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _p1x = p1.getDouble(p1Offset);
        double _p1y = p1.getDouble(p1Offset + 8);
        double _p1z = p1.getDouble(p1Offset + 16);
        double _p2x = p2.getDouble(p2Offset);
        double _p2y = p2.getDouble(p2Offset + 8);
        double _p2z = p2.getDouble(p2Offset + 16);
        double _p3x = p3.getDouble(p3Offset);
        double _p3y = p3.getDouble(p3Offset + 8);
        double _p3z = p3.getDouble(p3Offset + 16);
        double _t1 = 1.0 - t;
        double _t2 = 3.0 * t * t;
        double _t5 = 6.0 * t * _t1;
        double _t6 = 3.0 * _t1 * _t1;
        dest.putDouble(destOffset, java.lang.Math.fma(_p3x - _p2x, _t2, java.lang.Math.fma(_p1x - _selfx, _t6, (_p2x - _p1x) * _t5)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_p3y - _p2y, _t2, java.lang.Math.fma(_p1y - _selfy, _t6, (_p2y - _p1y) * _t5)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_p3z - _p2z, _t2, java.lang.Math.fma(_p1z - _selfz, _t6, (_p2z - _p1z) * _t5)));
        return dest;
    }

    /** {@code bezierTangent_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer bezierTangent_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, java.nio.ByteBuffer p3, int p3Offset, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _p1x = p1.getDouble(p1Offset);
        double _p1y = p1.getDouble(p1Offset + 8);
        double _p1z = p1.getDouble(p1Offset + 16);
        double _p2x = p2.getDouble(p2Offset);
        double _p2y = p2.getDouble(p2Offset + 8);
        double _p2z = p2.getDouble(p2Offset + 16);
        double _p3x = p3.getDouble(p3Offset);
        double _p3y = p3.getDouble(p3Offset + 8);
        double _p3z = p3.getDouble(p3Offset + 16);
        double _t1 = 1.0 - t;
        double _t2 = 3.0 * t * t;
        double _t5 = 6.0 * t * _t1;
        double _t6 = 3.0 * _t1 * _t1;
        dest.putDouble(destOffset, (_p3x - _p2x) * _t2 + ((_p1x - _selfx) * _t6 + (_p2x - _p1x) * _t5));
        dest.putDouble(destOffset + 8, (_p3y - _p2y) * _t2 + ((_p1y - _selfy) * _t6 + (_p2y - _p1y) * _t5));
        dest.putDouble(destOffset + 16, (_p3z - _p2z) * _t2 + ((_p1z - _selfz) * _t6 + (_p2z - _p1z) * _t5));
        return dest;
    }

    public static java.nio.ByteBuffer catmullRom_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z, double p3X, double p3Y, double p3Z, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.catmullRom_unsafe(_destBase, _srcBase, p1X, p1Y, p1Z, p2X, p2Y, p2Z, p3X, p3Y, p3Z, t);
        return dest;
    }

    public static java.nio.ByteBuffer catmullRom_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z, double p3X, double p3Y, double p3Z, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return catmullRom_api_mulAdd(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p2X, p2Y, p2Z, p3X, p3Y, p3Z, t);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = 1.0 - t;
        double _t4 = _t0 * 0.5 * t;
        double _t5 = java.lang.Math.fma(java.lang.Math.fma(3.0, t, -1.0), _t4, t);
        double _t6 = java.lang.Math.fma(java.lang.Math.fma(-3.0, t, 2.0), _t4, _t0);
        dest.putDouble(destOffset, java.lang.Math.fma(java.lang.Math.fma(t, p3X, _selfx * _t0), -_t4, java.lang.Math.fma(p1X, _t6, p2X * _t5)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(java.lang.Math.fma(t, p3Y, _selfy * _t0), -_t4, java.lang.Math.fma(p1Y, _t6, p2Y * _t5)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(java.lang.Math.fma(t, p3Z, _selfz * _t0), -_t4, java.lang.Math.fma(p1Z, _t6, p2Z * _t5)));
        return dest;
    }

    /** {@code catmullRom_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer catmullRom_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z, double p3X, double p3Y, double p3Z, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = 1.0 - t;
        double _t4 = _t0 * 0.5 * t;
        double _t5 = (3.0 * t - 1.0) * _t4 + t;
        double _t6 = (2.0 - 3.0 * t) * _t4 + _t0;
        dest.putDouble(destOffset, p1X * _t6 + p2X * _t5 - (t * p3X + _selfx * _t0) * _t4);
        dest.putDouble(destOffset + 8, p1Y * _t6 + p2Y * _t5 - (t * p3Y + _selfy * _t0) * _t4);
        dest.putDouble(destOffset + 16, p1Z * _t6 + p2Z * _t5 - (t * p3Z + _selfz * _t0) * _t4);
        return dest;
    }

    public static java.nio.ByteBuffer catmullRom_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, java.nio.ByteBuffer p3, int p3Offset, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _p1Base = UnsafeOpsHolder.U.getLong(p1, UnsafeCopy.BB_ADDRESS_OFFSET) + p1Offset;
        long _p2Base = UnsafeOpsHolder.U.getLong(p2, UnsafeCopy.BB_ADDRESS_OFFSET) + p2Offset;
        long _p3Base = UnsafeOpsHolder.U.getLong(p3, UnsafeCopy.BB_ADDRESS_OFFSET) + p3Offset;
        Double3OpsKernelsAddress.catmullRom_unsafe(_destBase, _srcBase, _p1Base, _p2Base, _p3Base, t);
        return dest;
    }

    public static java.nio.ByteBuffer catmullRom_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, java.nio.ByteBuffer p3, int p3Offset, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return catmullRom_api_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        return catmullRom_api_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
    }

    /** {@code catmullRom_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer catmullRom_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, java.nio.ByteBuffer p3, int p3Offset, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _p1x = p1.getDouble(p1Offset);
        double _p1y = p1.getDouble(p1Offset + 8);
        double _p1z = p1.getDouble(p1Offset + 16);
        double _p2x = p2.getDouble(p2Offset);
        double _p2y = p2.getDouble(p2Offset + 8);
        double _p2z = p2.getDouble(p2Offset + 16);
        double _p3x = p3.getDouble(p3Offset);
        double _p3y = p3.getDouble(p3Offset + 8);
        double _p3z = p3.getDouble(p3Offset + 16);
        double _t0 = 1.0 - t;
        double _t4 = _t0 * 0.5 * t;
        double _t5 = java.lang.Math.fma(java.lang.Math.fma(3.0, t, -1.0), _t4, t);
        double _t6 = java.lang.Math.fma(java.lang.Math.fma(-3.0, t, 2.0), _t4, _t0);
        dest.putDouble(destOffset, java.lang.Math.fma(java.lang.Math.fma(t, _p3x, _selfx * _t0), -_t4, java.lang.Math.fma(_p1x, _t6, _p2x * _t5)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(java.lang.Math.fma(t, _p3y, _selfy * _t0), -_t4, java.lang.Math.fma(_p1y, _t6, _p2y * _t5)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(java.lang.Math.fma(t, _p3z, _selfz * _t0), -_t4, java.lang.Math.fma(_p1z, _t6, _p2z * _t5)));
        return dest;
    }

    /** {@code catmullRom_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer catmullRom_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, java.nio.ByteBuffer p3, int p3Offset, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _p1x = p1.getDouble(p1Offset);
        double _p1y = p1.getDouble(p1Offset + 8);
        double _p1z = p1.getDouble(p1Offset + 16);
        double _p2x = p2.getDouble(p2Offset);
        double _p2y = p2.getDouble(p2Offset + 8);
        double _p2z = p2.getDouble(p2Offset + 16);
        double _p3x = p3.getDouble(p3Offset);
        double _p3y = p3.getDouble(p3Offset + 8);
        double _p3z = p3.getDouble(p3Offset + 16);
        double _t0 = 1.0 - t;
        double _t4 = _t0 * 0.5 * t;
        double _t5 = (3.0 * t - 1.0) * _t4 + t;
        double _t6 = (2.0 - 3.0 * t) * _t4 + _t0;
        dest.putDouble(destOffset, _p1x * _t6 + _p2x * _t5 - (t * _p3x + _selfx * _t0) * _t4);
        dest.putDouble(destOffset + 8, _p1y * _t6 + _p2y * _t5 - (t * _p3y + _selfy * _t0) * _t4);
        dest.putDouble(destOffset + 16, _p1z * _t6 + _p2z * _t5 - (t * _p3z + _selfz * _t0) * _t4);
        return dest;
    }

    public static java.nio.ByteBuffer catmullRomTangent_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z, double p3X, double p3Y, double p3Z, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.catmullRomTangent_unsafe(_destBase, _srcBase, p1X, p1Y, p1Z, p2X, p2Y, p2Z, p3X, p3Y, p3Z, t);
        return dest;
    }

    public static java.nio.ByteBuffer catmullRomTangent_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z, double p3X, double p3Y, double p3Z, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return catmullRomTangent_api_mulAdd(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p2X, p2Y, p2Z, p3X, p3Y, p3Z, t);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t1 = java.lang.Math.fma(-0.5, t, 0.5);
        double _t2 = t * _t1;
        double _t3 = 12.0 * _t2;
        double _t6 = java.lang.Math.fma(0.5, t, -3.0 * _t2);
        double _t7 = java.lang.Math.fma(-3.0, _t2, _t1);
        dest.putDouble(destOffset, java.lang.Math.fma(p2X - p1X, _t3, java.lang.Math.fma(p2X - _selfx, _t7, (p3X - p1X) * _t6)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(p2Y - p1Y, _t3, java.lang.Math.fma(p2Y - _selfy, _t7, (p3Y - p1Y) * _t6)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(p2Z - p1Z, _t3, java.lang.Math.fma(p2Z - _selfz, _t7, (p3Z - p1Z) * _t6)));
        return dest;
    }

    /** {@code catmullRomTangent_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer catmullRomTangent_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z, double p3X, double p3Y, double p3Z, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t1 = 0.5 * (1 - t);
        double _t2 = t * _t1;
        double _t3 = 12.0 * _t2;
        double _t6 = 0.5 * t - 3.0 * _t2;
        double _t7 = _t1 - 3.0 * _t2;
        dest.putDouble(destOffset, (p2X - p1X) * _t3 + ((p2X - _selfx) * _t7 + (p3X - p1X) * _t6));
        dest.putDouble(destOffset + 8, (p2Y - p1Y) * _t3 + ((p2Y - _selfy) * _t7 + (p3Y - p1Y) * _t6));
        dest.putDouble(destOffset + 16, (p2Z - p1Z) * _t3 + ((p2Z - _selfz) * _t7 + (p3Z - p1Z) * _t6));
        return dest;
    }

    public static java.nio.ByteBuffer catmullRomTangent_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, java.nio.ByteBuffer p3, int p3Offset, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _p1Base = UnsafeOpsHolder.U.getLong(p1, UnsafeCopy.BB_ADDRESS_OFFSET) + p1Offset;
        long _p2Base = UnsafeOpsHolder.U.getLong(p2, UnsafeCopy.BB_ADDRESS_OFFSET) + p2Offset;
        long _p3Base = UnsafeOpsHolder.U.getLong(p3, UnsafeCopy.BB_ADDRESS_OFFSET) + p3Offset;
        Double3OpsKernelsAddress.catmullRomTangent_unsafe(_destBase, _srcBase, _p1Base, _p2Base, _p3Base, t);
        return dest;
    }

    public static java.nio.ByteBuffer catmullRomTangent_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, java.nio.ByteBuffer p3, int p3Offset, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return catmullRomTangent_api_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        return catmullRomTangent_api_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
    }

    /** {@code catmullRomTangent_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer catmullRomTangent_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, java.nio.ByteBuffer p3, int p3Offset, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _p1x = p1.getDouble(p1Offset);
        double _p1y = p1.getDouble(p1Offset + 8);
        double _p1z = p1.getDouble(p1Offset + 16);
        double _p2x = p2.getDouble(p2Offset);
        double _p2y = p2.getDouble(p2Offset + 8);
        double _p2z = p2.getDouble(p2Offset + 16);
        double _p3x = p3.getDouble(p3Offset);
        double _p3y = p3.getDouble(p3Offset + 8);
        double _p3z = p3.getDouble(p3Offset + 16);
        double _t1 = java.lang.Math.fma(-0.5, t, 0.5);
        double _t2 = t * _t1;
        double _t3 = 12.0 * _t2;
        double _t6 = java.lang.Math.fma(0.5, t, -3.0 * _t2);
        double _t7 = java.lang.Math.fma(-3.0, _t2, _t1);
        dest.putDouble(destOffset, java.lang.Math.fma(_p2x - _p1x, _t3, java.lang.Math.fma(_p2x - _selfx, _t7, (_p3x - _p1x) * _t6)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_p2y - _p1y, _t3, java.lang.Math.fma(_p2y - _selfy, _t7, (_p3y - _p1y) * _t6)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_p2z - _p1z, _t3, java.lang.Math.fma(_p2z - _selfz, _t7, (_p3z - _p1z) * _t6)));
        return dest;
    }

    /** {@code catmullRomTangent_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer catmullRomTangent_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset, java.nio.ByteBuffer p3, int p3Offset, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _p1x = p1.getDouble(p1Offset);
        double _p1y = p1.getDouble(p1Offset + 8);
        double _p1z = p1.getDouble(p1Offset + 16);
        double _p2x = p2.getDouble(p2Offset);
        double _p2y = p2.getDouble(p2Offset + 8);
        double _p2z = p2.getDouble(p2Offset + 16);
        double _p3x = p3.getDouble(p3Offset);
        double _p3y = p3.getDouble(p3Offset + 8);
        double _p3z = p3.getDouble(p3Offset + 16);
        double _t1 = 0.5 * (1 - t);
        double _t2 = t * _t1;
        double _t3 = 12.0 * _t2;
        double _t6 = 0.5 * t - 3.0 * _t2;
        double _t7 = _t1 - 3.0 * _t2;
        dest.putDouble(destOffset, (_p2x - _p1x) * _t3 + ((_p2x - _selfx) * _t7 + (_p3x - _p1x) * _t6));
        dest.putDouble(destOffset + 8, (_p2y - _p1y) * _t3 + ((_p2y - _selfy) * _t7 + (_p3y - _p1y) * _t6));
        dest.putDouble(destOffset + 16, (_p2z - _p1z) * _t3 + ((_p2z - _selfz) * _t7 + (_p3z - _p1z) * _t6));
        return dest;
    }

    public static java.nio.ByteBuffer hermite_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double t0X, double t0Y, double t0Z, double v1X, double v1Y, double v1Z, double t1X, double t1Y, double t1Z, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.hermite_unsafe(_destBase, _srcBase, t0X, t0Y, t0Z, v1X, v1Y, v1Z, t1X, t1Y, t1Z, t);
        return dest;
    }

    public static java.nio.ByteBuffer hermite_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double t0X, double t0Y, double t0Z, double v1X, double v1Y, double v1Z, double t1X, double t1Y, double t1Z, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return hermite_api_mulAdd(dest, destOffset, src, srcOffset, t0X, t0Y, t0Z, v1X, v1Y, v1Z, t1X, t1Y, t1Z, t);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        double _t4 = t * java.lang.Math.fma(2.0, _t1, t);
        double _t5 = java.lang.Math.fma(2.0, _t1, _t0) * _t0;
        dest.putDouble(destOffset, java.lang.Math.fma(java.lang.Math.fma(t0X, _t0, -t * t1X), _t1, java.lang.Math.fma(_selfx, _t5, v1X * _t4)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(java.lang.Math.fma(t0Y, _t0, -t * t1Y), _t1, java.lang.Math.fma(_selfy, _t5, v1Y * _t4)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(java.lang.Math.fma(t0Z, _t0, -t * t1Z), _t1, java.lang.Math.fma(_selfz, _t5, v1Z * _t4)));
        return dest;
    }

    /** {@code hermite_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer hermite_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double t0X, double t0Y, double t0Z, double v1X, double v1Y, double v1Z, double t1X, double t1Y, double t1Z, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        double _t4 = t * (2.0 * _t1 + t);
        double _t5 = (2.0 * _t1 + _t0) * _t0;
        dest.putDouble(destOffset, (t0X * _t0 - t * t1X) * _t1 + (_selfx * _t5 + v1X * _t4));
        dest.putDouble(destOffset + 8, (t0Y * _t0 - t * t1Y) * _t1 + (_selfy * _t5 + v1Y * _t4));
        dest.putDouble(destOffset + 16, (t0Z * _t0 - t * t1Z) * _t1 + (_selfz * _t5 + v1Z * _t4));
        return dest;
    }

    public static java.nio.ByteBuffer hermite_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer t0, int t0Offset, java.nio.ByteBuffer v1, int v1Offset, java.nio.ByteBuffer t1, int t1Offset, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _t0Base = UnsafeOpsHolder.U.getLong(t0, UnsafeCopy.BB_ADDRESS_OFFSET) + t0Offset;
        long _v1Base = UnsafeOpsHolder.U.getLong(v1, UnsafeCopy.BB_ADDRESS_OFFSET) + v1Offset;
        long _t1Base = UnsafeOpsHolder.U.getLong(t1, UnsafeCopy.BB_ADDRESS_OFFSET) + t1Offset;
        Double3OpsKernelsAddress.hermite_unsafe(_destBase, _srcBase, _t0Base, _v1Base, _t1Base, t);
        return dest;
    }

    public static java.nio.ByteBuffer hermite_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer t0, int t0Offset, java.nio.ByteBuffer v1, int v1Offset, java.nio.ByteBuffer t1, int t1Offset, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return hermite_api_fma(dest, destOffset, src, srcOffset, t0, t0Offset, v1, v1Offset, t1, t1Offset, t);
        return hermite_api_mulAdd(dest, destOffset, src, srcOffset, t0, t0Offset, v1, v1Offset, t1, t1Offset, t);
    }

    /** {@code hermite_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer hermite_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer t0, int t0Offset, java.nio.ByteBuffer v1, int v1Offset, java.nio.ByteBuffer t1, int t1Offset, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0x = t0.getDouble(t0Offset);
        double _t0y = t0.getDouble(t0Offset + 8);
        double _t0z = t0.getDouble(t0Offset + 16);
        double _v1x = v1.getDouble(v1Offset);
        double _v1y = v1.getDouble(v1Offset + 8);
        double _v1z = v1.getDouble(v1Offset + 16);
        double _t1x = t1.getDouble(t1Offset);
        double _t1y = t1.getDouble(t1Offset + 8);
        double _t1z = t1.getDouble(t1Offset + 16);
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        double _t4 = t * java.lang.Math.fma(2.0, _t1, t);
        double _t5 = java.lang.Math.fma(2.0, _t1, _t0) * _t0;
        dest.putDouble(destOffset, java.lang.Math.fma(java.lang.Math.fma(_t0x, _t0, -t * _t1x), _t1, java.lang.Math.fma(_selfx, _t5, _v1x * _t4)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(java.lang.Math.fma(_t0y, _t0, -t * _t1y), _t1, java.lang.Math.fma(_selfy, _t5, _v1y * _t4)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(java.lang.Math.fma(_t0z, _t0, -t * _t1z), _t1, java.lang.Math.fma(_selfz, _t5, _v1z * _t4)));
        return dest;
    }

    /** {@code hermite_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer hermite_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer t0, int t0Offset, java.nio.ByteBuffer v1, int v1Offset, java.nio.ByteBuffer t1, int t1Offset, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0x = t0.getDouble(t0Offset);
        double _t0y = t0.getDouble(t0Offset + 8);
        double _t0z = t0.getDouble(t0Offset + 16);
        double _v1x = v1.getDouble(v1Offset);
        double _v1y = v1.getDouble(v1Offset + 8);
        double _v1z = v1.getDouble(v1Offset + 16);
        double _t1x = t1.getDouble(t1Offset);
        double _t1y = t1.getDouble(t1Offset + 8);
        double _t1z = t1.getDouble(t1Offset + 16);
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        double _t4 = t * (2.0 * _t1 + t);
        double _t5 = (2.0 * _t1 + _t0) * _t0;
        dest.putDouble(destOffset, (_t0x * _t0 - t * _t1x) * _t1 + (_selfx * _t5 + _v1x * _t4));
        dest.putDouble(destOffset + 8, (_t0y * _t0 - t * _t1y) * _t1 + (_selfy * _t5 + _v1y * _t4));
        dest.putDouble(destOffset + 16, (_t0z * _t0 - t * _t1z) * _t1 + (_selfz * _t5 + _v1z * _t4));
        return dest;
    }

    public static java.nio.ByteBuffer hermiteTangent_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double t0X, double t0Y, double t0Z, double v1X, double v1Y, double v1Z, double t1X, double t1Y, double t1Z, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.hermiteTangent_unsafe(_destBase, _srcBase, t0X, t0Y, t0Z, v1X, v1Y, v1Z, t1X, t1Y, t1Z, t);
        return dest;
    }

    public static java.nio.ByteBuffer hermiteTangent_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double t0X, double t0Y, double t0Z, double v1X, double v1Y, double v1Z, double t1X, double t1Y, double t1Z, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return hermiteTangent_api_mulAdd(dest, destOffset, src, srcOffset, t0X, t0Y, t0Z, v1X, v1Y, v1Z, t1X, t1Y, t1Z, t);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        double _t2 = 6.0 * _t1;
        double _t3 = java.lang.Math.fma(-3.0, _t1, t);
        double _t4 = java.lang.Math.fma(-3.0, _t1, _t0);
        dest.putDouble(destOffset, java.lang.Math.fma(v1X - _selfx, _t2, java.lang.Math.fma(t0X, _t4, t1X * _t3)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(v1Y - _selfy, _t2, java.lang.Math.fma(t0Y, _t4, t1Y * _t3)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(v1Z - _selfz, _t2, java.lang.Math.fma(t0Z, _t4, t1Z * _t3)));
        return dest;
    }

    /** {@code hermiteTangent_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer hermiteTangent_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double t0X, double t0Y, double t0Z, double v1X, double v1Y, double v1Z, double t1X, double t1Y, double t1Z, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        double _t2 = 6.0 * _t1;
        double _t3 = t - 3.0 * _t1;
        double _t4 = _t0 - 3.0 * _t1;
        dest.putDouble(destOffset, (v1X - _selfx) * _t2 + (t0X * _t4 + t1X * _t3));
        dest.putDouble(destOffset + 8, (v1Y - _selfy) * _t2 + (t0Y * _t4 + t1Y * _t3));
        dest.putDouble(destOffset + 16, (v1Z - _selfz) * _t2 + (t0Z * _t4 + t1Z * _t3));
        return dest;
    }

    public static java.nio.ByteBuffer hermiteTangent_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer t0, int t0Offset, java.nio.ByteBuffer v1, int v1Offset, java.nio.ByteBuffer t1, int t1Offset, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _t0Base = UnsafeOpsHolder.U.getLong(t0, UnsafeCopy.BB_ADDRESS_OFFSET) + t0Offset;
        long _v1Base = UnsafeOpsHolder.U.getLong(v1, UnsafeCopy.BB_ADDRESS_OFFSET) + v1Offset;
        long _t1Base = UnsafeOpsHolder.U.getLong(t1, UnsafeCopy.BB_ADDRESS_OFFSET) + t1Offset;
        Double3OpsKernelsAddress.hermiteTangent_unsafe(_destBase, _srcBase, _t0Base, _v1Base, _t1Base, t);
        return dest;
    }

    public static java.nio.ByteBuffer hermiteTangent_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer t0, int t0Offset, java.nio.ByteBuffer v1, int v1Offset, java.nio.ByteBuffer t1, int t1Offset, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return hermiteTangent_api_mulAdd(dest, destOffset, src, srcOffset, t0, t0Offset, v1, v1Offset, t1, t1Offset, t);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0x = t0.getDouble(t0Offset);
        double _t0y = t0.getDouble(t0Offset + 8);
        double _t0z = t0.getDouble(t0Offset + 16);
        double _v1x = v1.getDouble(v1Offset);
        double _v1y = v1.getDouble(v1Offset + 8);
        double _v1z = v1.getDouble(v1Offset + 16);
        double _t1x = t1.getDouble(t1Offset);
        double _t1y = t1.getDouble(t1Offset + 8);
        double _t1z = t1.getDouble(t1Offset + 16);
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        double _t2 = 6.0 * _t1;
        double _t3 = java.lang.Math.fma(-3.0, _t1, t);
        double _t4 = java.lang.Math.fma(-3.0, _t1, _t0);
        dest.putDouble(destOffset, java.lang.Math.fma(_v1x - _selfx, _t2, java.lang.Math.fma(_t0x, _t4, _t1x * _t3)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_v1y - _selfy, _t2, java.lang.Math.fma(_t0y, _t4, _t1y * _t3)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_v1z - _selfz, _t2, java.lang.Math.fma(_t0z, _t4, _t1z * _t3)));
        return dest;
    }

    /** {@code hermiteTangent_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer hermiteTangent_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer t0, int t0Offset, java.nio.ByteBuffer v1, int v1Offset, java.nio.ByteBuffer t1, int t1Offset, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0x = t0.getDouble(t0Offset);
        double _t0y = t0.getDouble(t0Offset + 8);
        double _t0z = t0.getDouble(t0Offset + 16);
        double _v1x = v1.getDouble(v1Offset);
        double _v1y = v1.getDouble(v1Offset + 8);
        double _v1z = v1.getDouble(v1Offset + 16);
        double _t1x = t1.getDouble(t1Offset);
        double _t1y = t1.getDouble(t1Offset + 8);
        double _t1z = t1.getDouble(t1Offset + 16);
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        double _t2 = 6.0 * _t1;
        double _t3 = t - 3.0 * _t1;
        double _t4 = _t0 - 3.0 * _t1;
        dest.putDouble(destOffset, (_v1x - _selfx) * _t2 + (_t0x * _t4 + _t1x * _t3));
        dest.putDouble(destOffset + 8, (_v1y - _selfy) * _t2 + (_t0y * _t4 + _t1y * _t3));
        dest.putDouble(destOffset + 16, (_v1z - _selfz) * _t2 + (_t0z * _t4 + _t1z * _t3));
        return dest;
    }

    public static java.nio.ByteBuffer lerp_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.lerp_unsafe(_destBase, _srcBase, otherX, otherY, otherZ, t);
        return dest;
    }

    public static java.nio.ByteBuffer lerp_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            dest.putDouble(destOffset, java.lang.Math.fma(t, otherX - _selfx, _selfx));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(t, otherY - _selfy, _selfy));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(t, otherZ - _selfz, _selfz));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            dest.putDouble(destOffset, t * (otherX - _selfx) + _selfx);
            dest.putDouble(destOffset + 8, t * (otherY - _selfy) + _selfy);
            dest.putDouble(destOffset + 16, t * (otherZ - _selfz) + _selfz);
            return dest;
        }
    }

    public static java.nio.ByteBuffer lerp_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3OpsKernelsAddress.lerp_unsafe(_destBase, _srcBase, _otherBase, t);
        return dest;
    }

    public static java.nio.ByteBuffer lerp_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _otherx = other.getDouble(otherOffset);
            double _othery = other.getDouble(otherOffset + 8);
            double _otherz = other.getDouble(otherOffset + 16);
            dest.putDouble(destOffset, java.lang.Math.fma(t, _otherx - _selfx, _selfx));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(t, _othery - _selfy, _selfy));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(t, _otherz - _selfz, _selfz));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _otherx = other.getDouble(otherOffset);
            double _othery = other.getDouble(otherOffset + 8);
            double _otherz = other.getDouble(otherOffset + 16);
            dest.putDouble(destOffset, t * (_otherx - _selfx) + _selfx);
            dest.putDouble(destOffset + 8, t * (_othery - _selfy) + _selfy);
            dest.putDouble(destOffset + 16, t * (_otherz - _selfz) + _selfz);
            return dest;
        }
    }

    public static java.nio.ByteBuffer lerp_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double tX, double tY, double tZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.lerp_unsafe(_destBase, _srcBase, otherX, otherY, otherZ, tX, tY, tZ);
        return dest;
    }

    public static java.nio.ByteBuffer lerp_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double tX, double tY, double tZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            dest.putDouble(destOffset, java.lang.Math.fma(tX, otherX - _selfx, _selfx));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(tY, otherY - _selfy, _selfy));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(tZ, otherZ - _selfz, _selfz));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            dest.putDouble(destOffset, tX * (otherX - _selfx) + _selfx);
            dest.putDouble(destOffset + 8, tY * (otherY - _selfy) + _selfy);
            dest.putDouble(destOffset + 16, tZ * (otherZ - _selfz) + _selfz);
            return dest;
        }
    }

    public static java.nio.ByteBuffer lerp_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, java.nio.ByteBuffer t, int tOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        long _tBase = UnsafeOpsHolder.U.getLong(t, UnsafeCopy.BB_ADDRESS_OFFSET) + tOffset;
        Double3OpsKernelsAddress.lerp_unsafe(_destBase, _srcBase, _otherBase, _tBase);
        return dest;
    }

    public static java.nio.ByteBuffer lerp_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, java.nio.ByteBuffer t, int tOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lerp_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t, tOffset);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        double _tx = t.getDouble(tOffset);
        double _ty = t.getDouble(tOffset + 8);
        double _tz = t.getDouble(tOffset + 16);
        dest.putDouble(destOffset, java.lang.Math.fma(_tx, _otherx - _selfx, _selfx));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_ty, _othery - _selfy, _selfy));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_tz, _otherz - _selfz, _selfz));
        return dest;
    }

    /** {@code lerp_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer lerp_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, java.nio.ByteBuffer t, int tOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        double _tx = t.getDouble(tOffset);
        double _ty = t.getDouble(tOffset + 8);
        double _tz = t.getDouble(tOffset + 16);
        dest.putDouble(destOffset, _tx * (_otherx - _selfx) + _selfx);
        dest.putDouble(destOffset + 8, _ty * (_othery - _selfy) + _selfy);
        dest.putDouble(destOffset + 16, _tz * (_otherz - _selfz) + _selfz);
        return dest;
    }

    public static java.nio.ByteBuffer slerp_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.slerp_unsafe(_destBase, _srcBase, otherX, otherY, otherZ, t);
        return dest;
    }

    public static java.nio.ByteBuffer slerp_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_api_fma(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t);
        return slerp_api_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t);
    }

    /** {@code slerp_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer slerp_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t15 = java.lang.Math.fma(otherZ, otherZ, java.lang.Math.fma(otherX, otherX, otherY * otherY));
        if (!(_t15 > 2.0993362836147152E-140 && _t15 < 4.7634102635436893E139)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t);
        double _ct0 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        if (!(_ct0 > 2.0993362836147152E-140 && _ct0 < 4.7634102635436893E139)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t);
        double _t18 = 1.0 / _ct0;
        double _t20 = java.lang.Math.fma(otherZ, _selfz, java.lang.Math.fma(otherX, _selfx, otherY * _selfy)) * _t18;
        double _t23 = java.lang.Math.fma(-_selfz, _t20, otherZ);
        double _t24 = java.lang.Math.fma(-_selfx, _t20, otherX);
        double _t25 = java.lang.Math.fma(-_selfy, _t20, otherY);
        double _t30 = java.lang.Math.fma(_selfz, _t23, java.lang.Math.fma(_selfx, _t24, _selfy * _t25));
        return slerp_api_fma_sd485baa4_1(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, _selfx, _selfy, _selfz, _t15, _t18, _t20, _t23, _t24, _t25, java.lang.Math.fma(t, java.lang.Math.sqrt(_t15 * _t18), 1.0 - t), _t30, _t30 * _t18);
    }

    /** Piece 2 of {@code slerp_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer slerp_api_fma_sd485baa4_1(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t, double _selfx, double _selfy, double _selfz, double _t15, double _t18, double _t20, double _t23, double _t24, double _t25, double _t27, double _t30, double _t31) {
        double _ct1 = java.lang.Math.fma(-_t30, _t31, java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t24, _t24, _t25 * _t25)));
        if (!(_ct1 > 1.0097419586828951E-28 * _t15)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t);
        double _t38 = java.lang.Math.sqrt(_ct1 * _t18);
        double _t40 = t * Math.atan2(_t38, _t20);
        double _sp0 = _t27 * Math.sinWithCos(_t40) / _t38;
        double _t47 = java.lang.Math.fma(_t27, Math.cosWithSin(_t40), -(_t31 * _sp0));
        dest.putDouble(destOffset, java.lang.Math.fma(_selfx, _t47, _t24 * _sp0));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_selfy, _t47, _t25 * _sp0));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_selfz, _t47, _t23 * _sp0));
        return dest;
    }

    /** {@code slerp_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer slerp_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t15 = otherZ * otherZ + (otherX * otherX + otherY * otherY);
        if (!(_t15 > 2.0993362836147152E-140 && _t15 < 4.7634102635436893E139)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t);
        double _ct0 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        if (!(_ct0 > 2.0993362836147152E-140 && _ct0 < 4.7634102635436893E139)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t);
        double _t18 = 1.0 / _ct0;
        double _t20 = (otherZ * _selfz + (otherX * _selfx + otherY * _selfy)) * _t18;
        double _t23 = otherZ - _selfz * _t20;
        double _t24 = otherX - _selfx * _t20;
        double _t25 = otherY - _selfy * _t20;
        double _t30 = _selfz * _t23 + (_selfx * _t24 + _selfy * _t25);
        double _t31 = _t30 * _t18;
        return slerp_api_mulAdd_s8df5cee7_1(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, _selfx, _selfy, _selfz, _t15, _t18, _t20, _t23, _t24, _t25, t * java.lang.Math.sqrt(_t15 * _t18) + (1.0 - t), _t31, _t23 * _t23 + (_t24 * _t24 + _t25 * _t25) - _t30 * _t31);
    }

    /** Piece 2 of {@code slerp_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer slerp_api_mulAdd_s8df5cee7_1(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t, double _selfx, double _selfy, double _selfz, double _t15, double _t18, double _t20, double _t23, double _t24, double _t25, double _t27, double _t31, double _ct1) {
        if (!(_ct1 > 1.0097419586828951E-28 * _t15)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t);
        double _t38 = java.lang.Math.sqrt(_ct1 * _t18);
        double _t40 = t * Math.atan2(_t38, _t20);
        double _sp0 = _t27 * Math.sinWithCos(_t40) / _t38;
        double _t47 = _t27 * Math.cosWithSin(_t40) - _t31 * _sp0;
        dest.putDouble(destOffset, _selfx * _t47 + _t24 * _sp0);
        dest.putDouble(destOffset + 8, _selfy * _t47 + _t25 * _sp0);
        dest.putDouble(destOffset + 16, _selfz * _t47 + _t23 * _sp0);
        return dest;
    }

    public static java.nio.ByteBuffer slerp_degenerate(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3OpsKernelsByteBuffer.slerp_degenerate_unsafe(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_api_fma(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t);
        return slerp_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t);
    }

    public static java.nio.ByteBuffer slerp_degenerate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.slerp_degenerate_unsafe(_destBase, _srcBase, otherX, otherY, otherZ, t);
        return dest;
    }

    public static java.nio.ByteBuffer slerp_degenerate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_api_fma(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t);
        return slerp_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t);
    }

    /** {@code slerp_degenerate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer slerp_degenerate_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t2 = unitScale(otherX, otherY, otherZ);
        double _t3 = unitScale(_selfx, _selfy, _selfz);
        double _t10 = otherZ * _t2;
        double _t11 = otherX * _t2;
        double _t12 = otherY * _t2;
        double _t13 = _selfz * _t3;
        double _t14 = _selfx * _t3;
        double _t15 = _selfy * _t3;
        double _t16 = Math.min(_t3, _t2);
        double _t16_inv = 1.0 / _t16;
        double _t24 = detCold(_t14, _t13, _t11, _t10);
        double _t25 = detCold(_t15, _t13, _t12, _t10);
        double _t26 = detCold(_t14, _t15, _t11, _t12);
        double _t35 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, _t12 * _t12));
        double _t36 = java.lang.Math.fma(_t13, _t13, java.lang.Math.fma(_t14, _t14, _t15 * _t15));
        double _t40 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t41 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t42 = _t41 * _t15;
        double _t43 = _t41 * _t13;
        double _t44 = _t41 * _t14;
        double _t45 = java.lang.Math.abs(_t43);
        double _t46 = java.lang.Math.abs(_t44);
        double _t56 = _t40 / _t36;
        double _t58 = java.lang.Math.fma(java.lang.Math.sqrt(_t36) * (_t16 / _t3), 1.0 - t, t * java.lang.Math.sqrt(_t35) * (_t16 / _t2));
        double _t59 = java.lang.Math.fma(_t10, _t13, java.lang.Math.fma(_t11, _t14, _t12 * _t15)) * _t40 * _t41;
        double _t62 = java.lang.Math.fma(_t14, _t24, _t15 * _t25) * _t56;
        double _t63 = java.lang.Math.fma(_t14, _t26, -_t13 * _t25) * _t56;
        double _t64 = java.lang.Math.fma(-_t13, _t24, -(_t15 * _t26)) * _t56;
        double _t65 = _t45 < _t46 ? -_t44 : _t43;
        double _t68 = unitScale(_t64, _t63, _t62);
        double _t70 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t42, _t42, _t65 * _t65));
        double _t74 = _t62 * _t68;
        double _t77 = _t63 * _t68;
        double _t78 = _t64 * _t68;
        double _t80, _t81;
        if (_t45 < _t46) {
            _t80 = _t70 * _t42;
            _t81 = 0.0;
        } else {
            _t80 = 0.0;
            _t81 = _t70 * -_t42;
        }
        double _t82 = _t70 * _t65;
        double _t86 = java.lang.Math.fma(_t74, _t74, java.lang.Math.fma(_t78, _t78, _t77 * _t77));
        double _t88 = 1.0 / java.lang.Math.sqrt(_t86);
        double _t90 = t * Math.atan2(java.lang.Math.sqrt(_t86), _t59 * _t68);
        double _t96 = _t58 * Math.sinWithCos(_t90);
        double _t97 = _t58 * Math.cosWithSin(_t90);
        double _t98, _t99, _t100;
        if (_t86 > 0.0) {
            _t98 = _t88 * _t74;
            _t99 = _t88 * _t78;
            _t100 = _t88 * _t77;
        } else {
            _t98 = _t81;
            _t99 = _t80;
            _t100 = _t82;
        }
        if (_t35 * _t36 > 0.0) {
            if (_t59 < 0.0) {
                if (java.lang.Math.fma(_t62, _t62, java.lang.Math.fma(_t64, _t64, _t63 * _t63)) <= 5.048709793414476E-29) {
                    dest.putDouble(destOffset, java.lang.Math.fma(_t96, _t80, _t97 * _t44) * _t16_inv);
                    dest.putDouble(destOffset + 8, java.lang.Math.fma(_t96, _t82, _t97 * _t42) * _t16_inv);
                    dest.putDouble(destOffset + 16, java.lang.Math.fma(_t96, _t81, _t97 * _t43) * _t16_inv);
                } else {
                    dest.putDouble(destOffset, java.lang.Math.fma(_t96, _t99, _t97 * _t44) * _t16_inv);
                    dest.putDouble(destOffset + 8, java.lang.Math.fma(_t96, _t100, _t97 * _t42) * _t16_inv);
                    dest.putDouble(destOffset + 16, java.lang.Math.fma(_t96, _t98, _t97 * _t43) * _t16_inv);
                }
            } else {
                dest.putDouble(destOffset, java.lang.Math.fma(_t96, _t99, _t97 * _t44) * _t16_inv);
                dest.putDouble(destOffset + 8, java.lang.Math.fma(_t96, _t100, _t97 * _t42) * _t16_inv);
                dest.putDouble(destOffset + 16, java.lang.Math.fma(_t96, _t98, _t97 * _t43) * _t16_inv);
            }
        } else {
            dest.putDouble(destOffset, java.lang.Math.fma(t, otherX - _selfx, _selfx));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(t, otherY - _selfy, _selfy));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(t, otherZ - _selfz, _selfz));
        }
        return dest;
    }

    /** {@code slerp_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer slerp_degenerate_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t2 = unitScale(otherX, otherY, otherZ);
        double _t3 = unitScale(_selfx, _selfy, _selfz);
        double _t10 = otherZ * _t2;
        double _t11 = otherX * _t2;
        double _t12 = otherY * _t2;
        double _t13 = _selfz * _t3;
        double _t14 = _selfx * _t3;
        double _t15 = _selfy * _t3;
        double _t16 = Math.min(_t3, _t2);
        double _t35 = _t10 * _t10 + (_t11 * _t11 + _t12 * _t12);
        double _t36 = _t13 * _t13 + (_t14 * _t14 + _t15 * _t15);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t41 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t43 = _t41 * _t13;
        double _t44 = _t41 * _t14;
        return slerp_degenerate_api_mulAdd_sf6ca932_1(dest, destOffset, otherX, otherY, otherZ, t, _selfx, _selfy, _selfz, _t10, _t11, _t12, _t13, _t14, _t15, 1.0 / _t16, detCold(_t14, _t13, _t11, _t10), detCold(_t15, _t13, _t12, _t10), detCold(_t14, _t15, _t11, _t12), _t35, _t36, _t40, _t41, _t41 * _t15, _t43, _t44, java.lang.Math.abs(_t43), java.lang.Math.abs(_t44), _t40 / _t36, java.lang.Math.sqrt(_t36) * (_t16 / _t3) * (1.0 - t) + t * java.lang.Math.sqrt(_t35) * (_t16 / _t2));
    }

    /** Piece 2 of {@code slerp_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer slerp_degenerate_api_mulAdd_sf6ca932_1(java.nio.ByteBuffer dest, int destOffset, double otherX, double otherY, double otherZ, double t, double _selfx, double _selfy, double _selfz, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16_inv, double _t24, double _t25, double _t26, double _t35, double _t36, double _t40, double _t41, double _t42, double _t43, double _t44, double _t45, double _t46, double _t56, double _t58) {
        double _t59 = (_t10 * _t13 + (_t11 * _t14 + _t12 * _t15)) * _t40 * _t41;
        double _t62 = (_t14 * _t24 + _t15 * _t25) * _t56;
        double _t63 = (_t14 * _t26 - _t13 * _t25) * _t56;
        double _t64 = (-_t13 * _t24 - _t15 * _t26) * _t56;
        double _t65 = _t45 < _t46 ? -_t44 : _t43;
        double _t68 = unitScale(_t64, _t63, _t62);
        double _t70 = 1.0 / java.lang.Math.sqrt(_t42 * _t42 + _t65 * _t65);
        double _t74 = _t62 * _t68;
        double _t77 = _t63 * _t68;
        double _t78 = _t64 * _t68;
        double _t80, _t81;
        if (_t45 < _t46) {
            _t80 = _t70 * _t42;
            _t81 = 0.0;
        } else {
            _t80 = 0.0;
            _t81 = _t70 * -_t42;
        }
        double _t86 = _t74 * _t74 + (_t78 * _t78 + _t77 * _t77);
        double _t90 = t * Math.atan2(java.lang.Math.sqrt(_t86), _t59 * _t68);
        return slerp_degenerate_api_mulAdd_sf6ca932_2(dest, destOffset, otherX, otherY, otherZ, t, _selfx, _selfy, _selfz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t59, _t62, _t63, _t64, _t74, _t77, _t78, _t80, _t81, _t70 * _t65, _t86, 1.0 / java.lang.Math.sqrt(_t86), _t58 * Math.sinWithCos(_t90), _t58 * Math.cosWithSin(_t90));
    }

    /** Piece 3 of {@code slerp_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer slerp_degenerate_api_mulAdd_sf6ca932_2(java.nio.ByteBuffer dest, int destOffset, double otherX, double otherY, double otherZ, double t, double _selfx, double _selfy, double _selfz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t59, double _t62, double _t63, double _t64, double _t74, double _t77, double _t78, double _t80, double _t81, double _t82, double _t86, double _t88, double _t96, double _t97) {
        double _t98, _t99, _t100;
        if (_t86 > 0.0) {
            _t98 = _t88 * _t74;
            _t99 = _t88 * _t78;
            _t100 = _t88 * _t77;
        } else {
            _t98 = _t81;
            _t99 = _t80;
            _t100 = _t82;
        }
        return slerp_degenerate_api_mulAdd_sf6ca932_3(dest, destOffset, otherX, otherY, otherZ, t, _selfx, _selfy, _selfz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t59, _t62, _t63, _t64, _t80, _t81, _t82, _t96, _t97, _t98, _t99, _t100);
    }

    /** Piece 4 of {@code slerp_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer slerp_degenerate_api_mulAdd_sf6ca932_3(java.nio.ByteBuffer dest, int destOffset, double otherX, double otherY, double otherZ, double t, double _selfx, double _selfy, double _selfz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t59, double _t62, double _t63, double _t64, double _t80, double _t81, double _t82, double _t96, double _t97, double _t98, double _t99, double _t100) {
        if (_t35 * _t36 > 0.0) {
            if (_t59 < 0.0) {
                if (_t62 * _t62 + (_t64 * _t64 + _t63 * _t63) <= 5.048709793414476E-29) {
                    dest.putDouble(destOffset, (_t96 * _t80 + _t97 * _t44) * _t16_inv);
                    dest.putDouble(destOffset + 8, (_t96 * _t82 + _t97 * _t42) * _t16_inv);
                    dest.putDouble(destOffset + 16, (_t96 * _t81 + _t97 * _t43) * _t16_inv);
                } else {
                    dest.putDouble(destOffset, (_t96 * _t99 + _t97 * _t44) * _t16_inv);
                    dest.putDouble(destOffset + 8, (_t96 * _t100 + _t97 * _t42) * _t16_inv);
                    dest.putDouble(destOffset + 16, (_t96 * _t98 + _t97 * _t43) * _t16_inv);
                }
            } else {
                dest.putDouble(destOffset, (_t96 * _t99 + _t97 * _t44) * _t16_inv);
                dest.putDouble(destOffset + 8, (_t96 * _t100 + _t97 * _t42) * _t16_inv);
                dest.putDouble(destOffset + 16, (_t96 * _t98 + _t97 * _t43) * _t16_inv);
            }
        } else {
            dest.putDouble(destOffset, t * (otherX - _selfx) + _selfx);
            dest.putDouble(destOffset + 8, t * (otherY - _selfy) + _selfy);
            dest.putDouble(destOffset + 16, t * (otherZ - _selfz) + _selfz);
        }
        return dest;
    }

    public static java.nio.ByteBuffer slerp_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3OpsKernelsAddress.slerp_unsafe(_destBase, _srcBase, _otherBase, t);
        return dest;
    }

    public static java.nio.ByteBuffer slerp_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_api_fma(dest, destOffset, src, srcOffset, other, otherOffset, t);
        return slerp_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t);
    }

    /** {@code slerp_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer slerp_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        double _t15 = java.lang.Math.fma(_otherz, _otherz, java.lang.Math.fma(_otherx, _otherx, _othery * _othery));
        if (!(_t15 > 2.0993362836147152E-140 && _t15 < 4.7634102635436893E139)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t);
        double _ct0 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        if (!(_ct0 > 2.0993362836147152E-140 && _ct0 < 4.7634102635436893E139)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t);
        double _t18 = 1.0 / _ct0;
        double _t20 = java.lang.Math.fma(_otherz, _selfz, java.lang.Math.fma(_otherx, _selfx, _othery * _selfy)) * _t18;
        double _t23 = java.lang.Math.fma(-_selfz, _t20, _otherz);
        double _t24 = java.lang.Math.fma(-_selfx, _t20, _otherx);
        double _t25 = java.lang.Math.fma(-_selfy, _t20, _othery);
        return slerp_api_fma_s163f95fe_1(dest, destOffset, src, srcOffset, other, otherOffset, t, _selfx, _selfy, _selfz, _t15, _t18, _t20, _t23, _t24, _t25, java.lang.Math.fma(t, java.lang.Math.sqrt(_t15 * _t18), 1.0 - t), java.lang.Math.fma(_selfz, _t23, java.lang.Math.fma(_selfx, _t24, _selfy * _t25)));
    }

    /** Piece 2 of {@code slerp_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer slerp_api_fma_s163f95fe_1(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t, double _selfx, double _selfy, double _selfz, double _t15, double _t18, double _t20, double _t23, double _t24, double _t25, double _t27, double _t30) {
        double _t31 = _t30 * _t18;
        double _ct1 = java.lang.Math.fma(-_t30, _t31, java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t24, _t24, _t25 * _t25)));
        if (!(_ct1 > 1.0097419586828951E-28 * _t15)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t);
        double _t38 = java.lang.Math.sqrt(_ct1 * _t18);
        double _t40 = t * Math.atan2(_t38, _t20);
        double _sp0 = _t27 * Math.sinWithCos(_t40) / _t38;
        double _t47 = java.lang.Math.fma(_t27, Math.cosWithSin(_t40), -(_t31 * _sp0));
        dest.putDouble(destOffset, java.lang.Math.fma(_selfx, _t47, _t24 * _sp0));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_selfy, _t47, _t25 * _sp0));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_selfz, _t47, _t23 * _sp0));
        return dest;
    }

    /** {@code slerp_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer slerp_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        double _t15 = _otherz * _otherz + (_otherx * _otherx + _othery * _othery);
        if (!(_t15 > 2.0993362836147152E-140 && _t15 < 4.7634102635436893E139)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t);
        double _ct0 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        if (!(_ct0 > 2.0993362836147152E-140 && _ct0 < 4.7634102635436893E139)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t);
        double _t18 = 1.0 / _ct0;
        double _t20 = (_otherz * _selfz + (_otherx * _selfx + _othery * _selfy)) * _t18;
        double _t23 = _otherz - _selfz * _t20;
        double _t24 = _otherx - _selfx * _t20;
        double _t25 = _othery - _selfy * _t20;
        double _t30 = _selfz * _t23 + (_selfx * _t24 + _selfy * _t25);
        return slerp_api_mulAdd_s6820a913_1(dest, destOffset, src, srcOffset, other, otherOffset, t, _selfx, _selfy, _selfz, _t15, _t18, _t20, _t23, _t24, _t25, t * java.lang.Math.sqrt(_t15 * _t18) + (1.0 - t), _t30, _t30 * _t18);
    }

    /** Piece 2 of {@code slerp_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer slerp_api_mulAdd_s6820a913_1(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t, double _selfx, double _selfy, double _selfz, double _t15, double _t18, double _t20, double _t23, double _t24, double _t25, double _t27, double _t30, double _t31) {
        double _ct1 = _t23 * _t23 + (_t24 * _t24 + _t25 * _t25) - _t30 * _t31;
        if (!(_ct1 > 1.0097419586828951E-28 * _t15)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t);
        double _t38 = java.lang.Math.sqrt(_ct1 * _t18);
        double _t40 = t * Math.atan2(_t38, _t20);
        double _sp0 = _t27 * Math.sinWithCos(_t40) / _t38;
        double _t47 = _t27 * Math.cosWithSin(_t40) - _t31 * _sp0;
        dest.putDouble(destOffset, _selfx * _t47 + _t24 * _sp0);
        dest.putDouble(destOffset + 8, _selfy * _t47 + _t25 * _sp0);
        dest.putDouble(destOffset + 16, _selfz * _t47 + _t23 * _sp0);
        return dest;
    }

    public static java.nio.ByteBuffer slerp_degenerate(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Double3OpsKernelsByteBuffer.slerp_degenerate_unsafe(dest, destOffset, src, srcOffset, other, otherOffset, t);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_api_fma(dest, destOffset, src, srcOffset, other, otherOffset, t);
        return slerp_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t);
    }

    public static java.nio.ByteBuffer slerp_degenerate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3OpsKernelsAddress.slerp_degenerate_unsafe(_destBase, _srcBase, _otherBase, t);
        return dest;
    }

    public static java.nio.ByteBuffer slerp_degenerate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_api_fma(dest, destOffset, src, srcOffset, other, otherOffset, t);
        return slerp_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t);
    }

    /** {@code slerp_degenerate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer slerp_degenerate_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        double _t2 = unitScale(_otherx, _othery, _otherz);
        double _t3 = unitScale(_selfx, _selfy, _selfz);
        double _t10 = _otherz * _t2;
        double _t11 = _otherx * _t2;
        double _t12 = _othery * _t2;
        double _t13 = _selfz * _t3;
        double _t14 = _selfx * _t3;
        double _t15 = _selfy * _t3;
        double _t16 = Math.min(_t3, _t2);
        double _t16_inv = 1.0 / _t16;
        double _t24 = detCold(_t14, _t13, _t11, _t10);
        double _t25 = detCold(_t15, _t13, _t12, _t10);
        double _t26 = detCold(_t14, _t15, _t11, _t12);
        double _t35 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, _t12 * _t12));
        double _t36 = java.lang.Math.fma(_t13, _t13, java.lang.Math.fma(_t14, _t14, _t15 * _t15));
        double _t40 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t41 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t42 = _t41 * _t15;
        double _t43 = _t41 * _t13;
        double _t44 = _t41 * _t14;
        double _t45 = java.lang.Math.abs(_t43);
        double _t46 = java.lang.Math.abs(_t44);
        double _t56 = _t40 / _t36;
        double _t58 = java.lang.Math.fma(java.lang.Math.sqrt(_t36) * (_t16 / _t3), 1.0 - t, t * java.lang.Math.sqrt(_t35) * (_t16 / _t2));
        double _t59 = java.lang.Math.fma(_t10, _t13, java.lang.Math.fma(_t11, _t14, _t12 * _t15)) * _t40 * _t41;
        double _t62 = java.lang.Math.fma(_t14, _t24, _t15 * _t25) * _t56;
        double _t63 = java.lang.Math.fma(_t14, _t26, -_t13 * _t25) * _t56;
        double _t64 = java.lang.Math.fma(-_t13, _t24, -(_t15 * _t26)) * _t56;
        double _t65 = _t45 < _t46 ? -_t44 : _t43;
        double _t68 = unitScale(_t64, _t63, _t62);
        double _t70 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t42, _t42, _t65 * _t65));
        double _t74 = _t62 * _t68;
        double _t77 = _t63 * _t68;
        double _t78 = _t64 * _t68;
        double _t80, _t81;
        if (_t45 < _t46) {
            _t80 = _t70 * _t42;
            _t81 = 0.0;
        } else {
            _t80 = 0.0;
            _t81 = _t70 * -_t42;
        }
        double _t82 = _t70 * _t65;
        double _t86 = java.lang.Math.fma(_t74, _t74, java.lang.Math.fma(_t78, _t78, _t77 * _t77));
        double _t88 = 1.0 / java.lang.Math.sqrt(_t86);
        double _t90 = t * Math.atan2(java.lang.Math.sqrt(_t86), _t59 * _t68);
        double _t96 = _t58 * Math.sinWithCos(_t90);
        double _t97 = _t58 * Math.cosWithSin(_t90);
        double _t98, _t99, _t100;
        if (_t86 > 0.0) {
            _t98 = _t88 * _t74;
            _t99 = _t88 * _t78;
            _t100 = _t88 * _t77;
        } else {
            _t98 = _t81;
            _t99 = _t80;
            _t100 = _t82;
        }
        if (_t35 * _t36 > 0.0) {
            if (_t59 < 0.0) {
                if (java.lang.Math.fma(_t62, _t62, java.lang.Math.fma(_t64, _t64, _t63 * _t63)) <= 5.048709793414476E-29) {
                    dest.putDouble(destOffset, java.lang.Math.fma(_t96, _t80, _t97 * _t44) * _t16_inv);
                    dest.putDouble(destOffset + 8, java.lang.Math.fma(_t96, _t82, _t97 * _t42) * _t16_inv);
                    dest.putDouble(destOffset + 16, java.lang.Math.fma(_t96, _t81, _t97 * _t43) * _t16_inv);
                } else {
                    dest.putDouble(destOffset, java.lang.Math.fma(_t96, _t99, _t97 * _t44) * _t16_inv);
                    dest.putDouble(destOffset + 8, java.lang.Math.fma(_t96, _t100, _t97 * _t42) * _t16_inv);
                    dest.putDouble(destOffset + 16, java.lang.Math.fma(_t96, _t98, _t97 * _t43) * _t16_inv);
                }
            } else {
                dest.putDouble(destOffset, java.lang.Math.fma(_t96, _t99, _t97 * _t44) * _t16_inv);
                dest.putDouble(destOffset + 8, java.lang.Math.fma(_t96, _t100, _t97 * _t42) * _t16_inv);
                dest.putDouble(destOffset + 16, java.lang.Math.fma(_t96, _t98, _t97 * _t43) * _t16_inv);
            }
        } else {
            dest.putDouble(destOffset, java.lang.Math.fma(t, _otherx - _selfx, _selfx));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(t, _othery - _selfy, _selfy));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(t, _otherz - _selfz, _selfz));
        }
        return dest;
    }

    /** {@code slerp_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer slerp_degenerate_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        double _t2 = unitScale(_otherx, _othery, _otherz);
        double _t3 = unitScale(_selfx, _selfy, _selfz);
        double _t10 = _otherz * _t2;
        double _t11 = _otherx * _t2;
        double _t12 = _othery * _t2;
        double _t13 = _selfz * _t3;
        double _t14 = _selfx * _t3;
        double _t15 = _selfy * _t3;
        double _t16 = Math.min(_t3, _t2);
        double _t35 = _t10 * _t10 + (_t11 * _t11 + _t12 * _t12);
        double _t36 = _t13 * _t13 + (_t14 * _t14 + _t15 * _t15);
        double _t41 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t43 = _t41 * _t13;
        double _t44 = _t41 * _t14;
        return slerp_degenerate_api_mulAdd_sadcdb564_1(dest, destOffset, t, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t2, _t3, _t10, _t11, _t12, _t13, _t14, _t15, _t16, 1.0 / _t16, detCold(_t14, _t13, _t11, _t10), detCold(_t15, _t13, _t12, _t10), detCold(_t14, _t15, _t11, _t12), _t35, _t36, 1.0 / java.lang.Math.sqrt(_t35), _t41, _t41 * _t15, _t43, _t44, java.lang.Math.abs(_t43), java.lang.Math.abs(_t44));
    }

    /** Piece 2 of {@code slerp_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer slerp_degenerate_api_mulAdd_sadcdb564_1(java.nio.ByteBuffer dest, int destOffset, double t, double _selfx, double _selfy, double _selfz, double _otherx, double _othery, double _otherz, double _t2, double _t3, double _t10, double _t11, double _t12, double _t13, double _t14, double _t15, double _t16, double _t16_inv, double _t24, double _t25, double _t26, double _t35, double _t36, double _t40, double _t41, double _t42, double _t43, double _t44, double _t45, double _t46) {
        double _t56 = _t40 / _t36;
        double _t59 = (_t10 * _t13 + (_t11 * _t14 + _t12 * _t15)) * _t40 * _t41;
        double _t62 = (_t14 * _t24 + _t15 * _t25) * _t56;
        double _t63 = (_t14 * _t26 - _t13 * _t25) * _t56;
        double _t64 = (-_t13 * _t24 - _t15 * _t26) * _t56;
        double _t65 = _t45 < _t46 ? -_t44 : _t43;
        double _t68 = unitScale(_t64, _t63, _t62);
        double _t70 = 1.0 / java.lang.Math.sqrt(_t42 * _t42 + _t65 * _t65);
        double _t74 = _t62 * _t68;
        double _t77 = _t63 * _t68;
        double _t78 = _t64 * _t68;
        double _t80, _t81;
        if (_t45 < _t46) {
            _t80 = _t70 * _t42;
            _t81 = 0.0;
        } else {
            _t80 = 0.0;
            _t81 = _t70 * -_t42;
        }
        double _t86 = _t74 * _t74 + (_t78 * _t78 + _t77 * _t77);
        return slerp_degenerate_api_mulAdd_sadcdb564_2(dest, destOffset, t, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t16_inv, _t35, _t36, _t42, _t43, _t44, java.lang.Math.sqrt(_t36) * (_t16 / _t3) * (1.0 - t) + t * java.lang.Math.sqrt(_t35) * (_t16 / _t2), _t59, _t62, _t63, _t64, _t74, _t77, _t78, _t80, _t81, _t70 * _t65, _t86, 1.0 / java.lang.Math.sqrt(_t86), t * Math.atan2(java.lang.Math.sqrt(_t86), _t59 * _t68));
    }

    /** Piece 3 of {@code slerp_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer slerp_degenerate_api_mulAdd_sadcdb564_2(java.nio.ByteBuffer dest, int destOffset, double t, double _selfx, double _selfy, double _selfz, double _otherx, double _othery, double _otherz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t58, double _t59, double _t62, double _t63, double _t64, double _t74, double _t77, double _t78, double _t80, double _t81, double _t82, double _t86, double _t88, double _t90) {
        double _t98, _t99, _t100;
        if (_t86 > 0.0) {
            _t98 = _t88 * _t74;
            _t99 = _t88 * _t78;
            _t100 = _t88 * _t77;
        } else {
            _t98 = _t81;
            _t99 = _t80;
            _t100 = _t82;
        }
        return slerp_degenerate_api_mulAdd_sadcdb564_3(dest, destOffset, t, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _t16_inv, _t35, _t36, _t42, _t43, _t44, _t59, _t62, _t63, _t64, _t80, _t81, _t82, _t58 * Math.sinWithCos(_t90), _t58 * Math.cosWithSin(_t90), _t98, _t99, _t100);
    }

    /** Piece 4 of {@code slerp_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer slerp_degenerate_api_mulAdd_sadcdb564_3(java.nio.ByteBuffer dest, int destOffset, double t, double _selfx, double _selfy, double _selfz, double _otherx, double _othery, double _otherz, double _t16_inv, double _t35, double _t36, double _t42, double _t43, double _t44, double _t59, double _t62, double _t63, double _t64, double _t80, double _t81, double _t82, double _t96, double _t97, double _t98, double _t99, double _t100) {
        if (_t35 * _t36 > 0.0) {
            if (_t59 < 0.0) {
                if (_t62 * _t62 + (_t64 * _t64 + _t63 * _t63) <= 5.048709793414476E-29) {
                    dest.putDouble(destOffset, (_t96 * _t80 + _t97 * _t44) * _t16_inv);
                    dest.putDouble(destOffset + 8, (_t96 * _t82 + _t97 * _t42) * _t16_inv);
                    dest.putDouble(destOffset + 16, (_t96 * _t81 + _t97 * _t43) * _t16_inv);
                } else {
                    dest.putDouble(destOffset, (_t96 * _t99 + _t97 * _t44) * _t16_inv);
                    dest.putDouble(destOffset + 8, (_t96 * _t100 + _t97 * _t42) * _t16_inv);
                    dest.putDouble(destOffset + 16, (_t96 * _t98 + _t97 * _t43) * _t16_inv);
                }
            } else {
                dest.putDouble(destOffset, (_t96 * _t99 + _t97 * _t44) * _t16_inv);
                dest.putDouble(destOffset + 8, (_t96 * _t100 + _t97 * _t42) * _t16_inv);
                dest.putDouble(destOffset + 16, (_t96 * _t98 + _t97 * _t43) * _t16_inv);
            }
        } else {
            dest.putDouble(destOffset, t * (_otherx - _selfx) + _selfx);
            dest.putDouble(destOffset + 8, t * (_othery - _selfy) + _selfy);
            dest.putDouble(destOffset + 16, t * (_otherz - _selfz) + _selfz);
        }
        return dest;
    }

    public static java.nio.ByteBuffer slerp_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.slerp_unsafe(_destBase, _srcBase, otherX, otherY, otherZ, t, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer slerp_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_api_fma(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, epsilon);
        return slerp_api_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, epsilon);
    }

    /** {@code slerp_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer slerp_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t, double epsilon) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t15 = java.lang.Math.fma(otherZ, otherZ, java.lang.Math.fma(otherX, otherX, otherY * otherY));
        if (!(_t15 > 2.0993362836147152E-140 && _t15 < 4.7634102635436893E139)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, epsilon);
        double _ct0 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        if (!(_ct0 > 2.0993362836147152E-140 && _ct0 < 4.7634102635436893E139)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, epsilon);
        double _t18 = 1.0 / _ct0;
        double _t20 = java.lang.Math.fma(otherZ, _selfz, java.lang.Math.fma(otherX, _selfx, otherY * _selfy)) * _t18;
        double _t23 = java.lang.Math.fma(-_selfz, _t20, otherZ);
        double _t24 = java.lang.Math.fma(-_selfx, _t20, otherX);
        double _t25 = java.lang.Math.fma(-_selfy, _t20, otherY);
        double _t30 = java.lang.Math.fma(_selfz, _t23, java.lang.Math.fma(_selfx, _t24, _selfy * _t25));
        return slerp_api_fma_sef59cd27_1(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, epsilon, _selfx, _selfy, _selfz, _t15, _t18, _t20, _t23, _t24, _t25, java.lang.Math.fma(t, java.lang.Math.sqrt(_t15 * _t18), 1.0 - t), _t30, _t30 * _t18);
    }

    /** Piece 2 of {@code slerp_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer slerp_api_fma_sef59cd27_1(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t, double epsilon, double _selfx, double _selfy, double _selfz, double _t15, double _t18, double _t20, double _t23, double _t24, double _t25, double _t27, double _t30, double _t31) {
        double _ct1 = java.lang.Math.fma(-_t30, _t31, java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t24, _t24, _t25 * _t25)));
        if (!(_ct1 > (epsilon + 5.048709793414476E-29) * _t15)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, epsilon);
        double _t38 = java.lang.Math.sqrt(_ct1 * _t18);
        double _t40 = t * Math.atan2(_t38, _t20);
        double _sp0 = _t27 * Math.sinWithCos(_t40) / _t38;
        double _t47 = java.lang.Math.fma(_t27, Math.cosWithSin(_t40), -(_t31 * _sp0));
        dest.putDouble(destOffset, java.lang.Math.fma(_selfx, _t47, _t24 * _sp0));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_selfy, _t47, _t25 * _sp0));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_selfz, _t47, _t23 * _sp0));
        return dest;
    }

    /** {@code slerp_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer slerp_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t, double epsilon) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t15 = otherZ * otherZ + (otherX * otherX + otherY * otherY);
        if (!(_t15 > 2.0993362836147152E-140 && _t15 < 4.7634102635436893E139)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, epsilon);
        double _ct0 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        if (!(_ct0 > 2.0993362836147152E-140 && _ct0 < 4.7634102635436893E139)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, epsilon);
        double _t18 = 1.0 / _ct0;
        double _t20 = (otherZ * _selfz + (otherX * _selfx + otherY * _selfy)) * _t18;
        double _t23 = otherZ - _selfz * _t20;
        double _t24 = otherX - _selfx * _t20;
        double _t25 = otherY - _selfy * _t20;
        double _t30 = _selfz * _t23 + (_selfx * _t24 + _selfy * _t25);
        double _t31 = _t30 * _t18;
        return slerp_api_mulAdd_s22fdc334_1(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, epsilon, _selfx, _selfy, _selfz, _t15, _t18, _t20, _t23, _t24, _t25, t * java.lang.Math.sqrt(_t15 * _t18) + (1.0 - t), _t31, _t23 * _t23 + (_t24 * _t24 + _t25 * _t25) - _t30 * _t31);
    }

    /** Piece 2 of {@code slerp_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer slerp_api_mulAdd_s22fdc334_1(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t, double epsilon, double _selfx, double _selfy, double _selfz, double _t15, double _t18, double _t20, double _t23, double _t24, double _t25, double _t27, double _t31, double _ct1) {
        if (!(_ct1 > (epsilon + 5.048709793414476E-29) * _t15)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, epsilon);
        double _t38 = java.lang.Math.sqrt(_ct1 * _t18);
        double _t40 = t * Math.atan2(_t38, _t20);
        double _sp0 = _t27 * Math.sinWithCos(_t40) / _t38;
        double _t47 = _t27 * Math.cosWithSin(_t40) - _t31 * _sp0;
        dest.putDouble(destOffset, _selfx * _t47 + _t24 * _sp0);
        dest.putDouble(destOffset + 8, _selfy * _t47 + _t25 * _sp0);
        dest.putDouble(destOffset + 16, _selfz * _t47 + _t23 * _sp0);
        return dest;
    }

    public static java.nio.ByteBuffer slerp_degenerate(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3OpsKernelsByteBuffer.slerp_degenerate_unsafe(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_api_fma(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, epsilon);
        return slerp_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, epsilon);
    }

    public static java.nio.ByteBuffer slerp_degenerate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.slerp_degenerate_unsafe(_destBase, _srcBase, otherX, otherY, otherZ, t, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer slerp_degenerate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_api_fma(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, epsilon);
        return slerp_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, t, epsilon);
    }

    /** {@code slerp_degenerate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer slerp_degenerate_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t, double epsilon) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t2 = unitScale(otherX, otherY, otherZ);
        double _t3 = unitScale(_selfx, _selfy, _selfz);
        double _t10 = otherZ * _t2;
        double _t11 = otherX * _t2;
        double _t12 = otherY * _t2;
        double _t13 = _selfz * _t3;
        double _t14 = _selfx * _t3;
        double _t15 = _selfy * _t3;
        double _t16 = Math.min(_t3, _t2);
        double _t16_inv = 1.0 / _t16;
        double _t24 = detCold(_t14, _t13, _t11, _t10);
        double _t25 = detCold(_t15, _t13, _t12, _t10);
        double _t26 = detCold(_t14, _t15, _t11, _t12);
        double _t35 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, _t12 * _t12));
        double _t36 = java.lang.Math.fma(_t13, _t13, java.lang.Math.fma(_t14, _t14, _t15 * _t15));
        double _t40 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t41 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t42 = _t41 * _t15;
        double _t43 = _t41 * _t13;
        double _t44 = _t41 * _t14;
        double _t45 = java.lang.Math.abs(_t43);
        double _t46 = java.lang.Math.abs(_t44);
        double _t56 = _t40 / _t36;
        double _t58 = java.lang.Math.fma(java.lang.Math.sqrt(_t36) * (_t16 / _t3), 1.0 - t, t * java.lang.Math.sqrt(_t35) * (_t16 / _t2));
        double _t59 = java.lang.Math.fma(_t10, _t13, java.lang.Math.fma(_t11, _t14, _t12 * _t15)) * _t40 * _t41;
        double _t62 = java.lang.Math.fma(_t14, _t24, _t15 * _t25) * _t56;
        double _t63 = java.lang.Math.fma(_t14, _t26, -_t13 * _t25) * _t56;
        double _t64 = java.lang.Math.fma(-_t13, _t24, -(_t15 * _t26)) * _t56;
        double _t65 = _t45 < _t46 ? -_t44 : _t43;
        double _t68 = unitScale(_t64, _t63, _t62);
        double _t70 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t42, _t42, _t65 * _t65));
        double _t74 = _t62 * _t68;
        double _t77 = _t63 * _t68;
        double _t78 = _t64 * _t68;
        double _t80, _t81;
        if (_t45 < _t46) {
            _t80 = _t70 * _t42;
            _t81 = 0.0;
        } else {
            _t80 = 0.0;
            _t81 = _t70 * -_t42;
        }
        double _t82 = _t70 * _t65;
        double _t86 = java.lang.Math.fma(_t74, _t74, java.lang.Math.fma(_t78, _t78, _t77 * _t77));
        double _t88 = 1.0 / java.lang.Math.sqrt(_t86);
        double _t90 = t * Math.atan2(java.lang.Math.sqrt(_t86), _t59 * _t68);
        double _t96 = _t58 * Math.sinWithCos(_t90);
        double _t97 = _t58 * Math.cosWithSin(_t90);
        double _t99, _t100, _t101;
        if (_t86 > 0.0) {
            _t99 = _t88 * _t74;
            _t100 = _t88 * _t78;
            _t101 = _t88 * _t77;
        } else {
            _t99 = _t81;
            _t100 = _t80;
            _t101 = _t82;
        }
        if (_t35 * _t36 > 0.0) {
            if (_t59 < 0.0) {
                if ((epsilon == 0.0 ? _t86 : java.lang.Math.fma(_t62, _t62, java.lang.Math.fma(_t64, _t64, _t63 * _t63))) <= epsilon) {
                    dest.putDouble(destOffset, java.lang.Math.fma(_t96, _t80, _t97 * _t44) * _t16_inv);
                    dest.putDouble(destOffset + 8, java.lang.Math.fma(_t96, _t82, _t97 * _t42) * _t16_inv);
                    dest.putDouble(destOffset + 16, java.lang.Math.fma(_t96, _t81, _t97 * _t43) * _t16_inv);
                } else {
                    dest.putDouble(destOffset, java.lang.Math.fma(_t96, _t100, _t97 * _t44) * _t16_inv);
                    dest.putDouble(destOffset + 8, java.lang.Math.fma(_t96, _t101, _t97 * _t42) * _t16_inv);
                    dest.putDouble(destOffset + 16, java.lang.Math.fma(_t96, _t99, _t97 * _t43) * _t16_inv);
                }
            } else {
                dest.putDouble(destOffset, java.lang.Math.fma(_t96, _t100, _t97 * _t44) * _t16_inv);
                dest.putDouble(destOffset + 8, java.lang.Math.fma(_t96, _t101, _t97 * _t42) * _t16_inv);
                dest.putDouble(destOffset + 16, java.lang.Math.fma(_t96, _t99, _t97 * _t43) * _t16_inv);
            }
        } else {
            dest.putDouble(destOffset, java.lang.Math.fma(t, otherX - _selfx, _selfx));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(t, otherY - _selfy, _selfy));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(t, otherZ - _selfz, _selfz));
        }
        return dest;
    }

    /** {@code slerp_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer slerp_degenerate_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double t, double epsilon) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t2 = unitScale(otherX, otherY, otherZ);
        double _t3 = unitScale(_selfx, _selfy, _selfz);
        double _t10 = otherZ * _t2;
        double _t11 = otherX * _t2;
        double _t12 = otherY * _t2;
        double _t13 = _selfz * _t3;
        double _t14 = _selfx * _t3;
        double _t15 = _selfy * _t3;
        double _t16 = Math.min(_t3, _t2);
        double _t16_inv = 1.0 / _t16;
        double _t24 = detCold(_t14, _t13, _t11, _t10);
        double _t25 = detCold(_t15, _t13, _t12, _t10);
        double _t26 = detCold(_t14, _t15, _t11, _t12);
        double _t35 = _t10 * _t10 + (_t11 * _t11 + _t12 * _t12);
        double _t36 = _t13 * _t13 + (_t14 * _t14 + _t15 * _t15);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t41 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t42 = _t41 * _t15;
        double _t43 = _t41 * _t13;
        double _t44 = _t41 * _t14;
        double _t45 = java.lang.Math.abs(_t43);
        double _t46 = java.lang.Math.abs(_t44);
        double _t56 = _t40 / _t36;
        double _t58 = java.lang.Math.sqrt(_t36) * (_t16 / _t3) * (1.0 - t) + t * java.lang.Math.sqrt(_t35) * (_t16 / _t2);
        double _t59 = (_t10 * _t13 + (_t11 * _t14 + _t12 * _t15)) * _t40 * _t41;
        double _t62 = (_t14 * _t24 + _t15 * _t25) * _t56;
        double _t63 = (_t14 * _t26 - _t13 * _t25) * _t56;
        double _t64 = (-_t13 * _t24 - _t15 * _t26) * _t56;
        double _t65 = _t45 < _t46 ? -_t44 : _t43;
        double _t68 = unitScale(_t64, _t63, _t62);
        double _t70 = 1.0 / java.lang.Math.sqrt(_t42 * _t42 + _t65 * _t65);
        double _t74 = _t62 * _t68;
        double _t77 = _t63 * _t68;
        double _t78 = _t64 * _t68;
        double _t80, _t81;
        if (_t45 < _t46) {
            _t80 = _t70 * _t42;
            _t81 = 0.0;
        } else {
            _t80 = 0.0;
            _t81 = _t70 * -_t42;
        }
        double _t82 = _t70 * _t65;
        double _t86 = _t74 * _t74 + (_t78 * _t78 + _t77 * _t77);
        double _t88 = 1.0 / java.lang.Math.sqrt(_t86);
        double _t90 = t * Math.atan2(java.lang.Math.sqrt(_t86), _t59 * _t68);
        double _t96 = _t58 * Math.sinWithCos(_t90);
        double _t97 = _t58 * Math.cosWithSin(_t90);
        double _t99, _t100, _t101;
        if (_t86 > 0.0) {
            _t99 = _t88 * _t74;
            _t100 = _t88 * _t78;
            _t101 = _t88 * _t77;
        } else {
            _t99 = _t81;
            _t100 = _t80;
            _t101 = _t82;
        }
        if (_t35 * _t36 > 0.0) {
            if (_t59 < 0.0) {
                if ((epsilon == 0.0 ? _t86 : _t62 * _t62 + (_t64 * _t64 + _t63 * _t63)) <= epsilon) {
                    dest.putDouble(destOffset, (_t96 * _t80 + _t97 * _t44) * _t16_inv);
                    dest.putDouble(destOffset + 8, (_t96 * _t82 + _t97 * _t42) * _t16_inv);
                    dest.putDouble(destOffset + 16, (_t96 * _t81 + _t97 * _t43) * _t16_inv);
                } else {
                    dest.putDouble(destOffset, (_t96 * _t100 + _t97 * _t44) * _t16_inv);
                    dest.putDouble(destOffset + 8, (_t96 * _t101 + _t97 * _t42) * _t16_inv);
                    dest.putDouble(destOffset + 16, (_t96 * _t99 + _t97 * _t43) * _t16_inv);
                }
            } else {
                dest.putDouble(destOffset, (_t96 * _t100 + _t97 * _t44) * _t16_inv);
                dest.putDouble(destOffset + 8, (_t96 * _t101 + _t97 * _t42) * _t16_inv);
                dest.putDouble(destOffset + 16, (_t96 * _t99 + _t97 * _t43) * _t16_inv);
            }
        } else {
            dest.putDouble(destOffset, t * (otherX - _selfx) + _selfx);
            dest.putDouble(destOffset + 8, t * (otherY - _selfy) + _selfy);
            dest.putDouble(destOffset + 16, t * (otherZ - _selfz) + _selfz);
        }
        return dest;
    }

    public static java.nio.ByteBuffer slerp_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3OpsKernelsAddress.slerp_unsafe(_destBase, _srcBase, _otherBase, t, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer slerp_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_api_fma(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        return slerp_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
    }

    /** {@code slerp_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer slerp_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t, double epsilon) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        double _t15 = java.lang.Math.fma(_otherz, _otherz, java.lang.Math.fma(_otherx, _otherx, _othery * _othery));
        if (!(_t15 > 2.0993362836147152E-140 && _t15 < 4.7634102635436893E139)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        double _ct0 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        if (!(_ct0 > 2.0993362836147152E-140 && _ct0 < 4.7634102635436893E139)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        double _t18 = 1.0 / _ct0;
        double _t20 = java.lang.Math.fma(_otherz, _selfz, java.lang.Math.fma(_otherx, _selfx, _othery * _selfy)) * _t18;
        double _t23 = java.lang.Math.fma(-_selfz, _t20, _otherz);
        double _t24 = java.lang.Math.fma(-_selfx, _t20, _otherx);
        double _t25 = java.lang.Math.fma(-_selfy, _t20, _othery);
        return slerp_api_fma_sf924b385_1(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon, _selfx, _selfy, _selfz, _t15, _t18, _t20, _t23, _t24, _t25, java.lang.Math.fma(t, java.lang.Math.sqrt(_t15 * _t18), 1.0 - t), java.lang.Math.fma(_selfz, _t23, java.lang.Math.fma(_selfx, _t24, _selfy * _t25)));
    }

    /** Piece 2 of {@code slerp_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer slerp_api_fma_sf924b385_1(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t, double epsilon, double _selfx, double _selfy, double _selfz, double _t15, double _t18, double _t20, double _t23, double _t24, double _t25, double _t27, double _t30) {
        double _t31 = _t30 * _t18;
        double _ct1 = java.lang.Math.fma(-_t30, _t31, java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t24, _t24, _t25 * _t25)));
        if (!(_ct1 > (epsilon + 5.048709793414476E-29) * _t15)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        double _t38 = java.lang.Math.sqrt(_ct1 * _t18);
        double _t40 = t * Math.atan2(_t38, _t20);
        double _sp0 = _t27 * Math.sinWithCos(_t40) / _t38;
        double _t47 = java.lang.Math.fma(_t27, Math.cosWithSin(_t40), -(_t31 * _sp0));
        dest.putDouble(destOffset, java.lang.Math.fma(_selfx, _t47, _t24 * _sp0));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_selfy, _t47, _t25 * _sp0));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_selfz, _t47, _t23 * _sp0));
        return dest;
    }

    /** {@code slerp_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer slerp_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t, double epsilon) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        double _t15 = _otherz * _otherz + (_otherx * _otherx + _othery * _othery);
        if (!(_t15 > 2.0993362836147152E-140 && _t15 < 4.7634102635436893E139)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        double _ct0 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        if (!(_ct0 > 2.0993362836147152E-140 && _ct0 < 4.7634102635436893E139)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        double _t18 = 1.0 / _ct0;
        double _t20 = (_otherz * _selfz + (_otherx * _selfx + _othery * _selfy)) * _t18;
        double _t23 = _otherz - _selfz * _t20;
        double _t24 = _otherx - _selfx * _t20;
        double _t25 = _othery - _selfy * _t20;
        double _t30 = _selfz * _t23 + (_selfx * _t24 + _selfy * _t25);
        return slerp_api_mulAdd_s5e8d1080_1(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon, _selfx, _selfy, _selfz, _t15, _t18, _t20, _t23, _t24, _t25, t * java.lang.Math.sqrt(_t15 * _t18) + (1.0 - t), _t30, _t30 * _t18);
    }

    /** Piece 2 of {@code slerp_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer slerp_api_mulAdd_s5e8d1080_1(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t, double epsilon, double _selfx, double _selfy, double _selfz, double _t15, double _t18, double _t20, double _t23, double _t24, double _t25, double _t27, double _t30, double _t31) {
        double _ct1 = _t23 * _t23 + (_t24 * _t24 + _t25 * _t25) - _t30 * _t31;
        if (!(_ct1 > (epsilon + 5.048709793414476E-29) * _t15)) return Double3OpsKernelsByteBuffer.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        double _t38 = java.lang.Math.sqrt(_ct1 * _t18);
        double _t40 = t * Math.atan2(_t38, _t20);
        double _sp0 = _t27 * Math.sinWithCos(_t40) / _t38;
        double _t47 = _t27 * Math.cosWithSin(_t40) - _t31 * _sp0;
        dest.putDouble(destOffset, _selfx * _t47 + _t24 * _sp0);
        dest.putDouble(destOffset + 8, _selfy * _t47 + _t25 * _sp0);
        dest.putDouble(destOffset + 16, _selfz * _t47 + _t23 * _sp0);
        return dest;
    }

    public static java.nio.ByteBuffer slerp_degenerate(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Double3OpsKernelsByteBuffer.slerp_degenerate_unsafe(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_api_fma(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        return slerp_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
    }

    public static java.nio.ByteBuffer slerp_degenerate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t, double epsilon) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3OpsKernelsAddress.slerp_degenerate_unsafe(_destBase, _srcBase, _otherBase, t, epsilon);
        return dest;
    }

    public static java.nio.ByteBuffer slerp_degenerate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_api_fma(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        return slerp_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
    }

    /** {@code slerp_degenerate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer slerp_degenerate_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t, double epsilon) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        double _t2 = unitScale(_otherx, _othery, _otherz);
        double _t3 = unitScale(_selfx, _selfy, _selfz);
        double _t10 = _otherz * _t2;
        double _t11 = _otherx * _t2;
        double _t12 = _othery * _t2;
        double _t13 = _selfz * _t3;
        double _t14 = _selfx * _t3;
        double _t15 = _selfy * _t3;
        double _t16 = Math.min(_t3, _t2);
        double _t16_inv = 1.0 / _t16;
        double _t24 = detCold(_t14, _t13, _t11, _t10);
        double _t25 = detCold(_t15, _t13, _t12, _t10);
        double _t26 = detCold(_t14, _t15, _t11, _t12);
        double _t35 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, _t12 * _t12));
        double _t36 = java.lang.Math.fma(_t13, _t13, java.lang.Math.fma(_t14, _t14, _t15 * _t15));
        double _t40 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t41 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t42 = _t41 * _t15;
        double _t43 = _t41 * _t13;
        double _t44 = _t41 * _t14;
        double _t45 = java.lang.Math.abs(_t43);
        double _t46 = java.lang.Math.abs(_t44);
        double _t56 = _t40 / _t36;
        double _t58 = java.lang.Math.fma(java.lang.Math.sqrt(_t36) * (_t16 / _t3), 1.0 - t, t * java.lang.Math.sqrt(_t35) * (_t16 / _t2));
        double _t59 = java.lang.Math.fma(_t10, _t13, java.lang.Math.fma(_t11, _t14, _t12 * _t15)) * _t40 * _t41;
        double _t62 = java.lang.Math.fma(_t14, _t24, _t15 * _t25) * _t56;
        double _t63 = java.lang.Math.fma(_t14, _t26, -_t13 * _t25) * _t56;
        double _t64 = java.lang.Math.fma(-_t13, _t24, -(_t15 * _t26)) * _t56;
        double _t65 = _t45 < _t46 ? -_t44 : _t43;
        double _t68 = unitScale(_t64, _t63, _t62);
        double _t70 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t42, _t42, _t65 * _t65));
        double _t74 = _t62 * _t68;
        double _t77 = _t63 * _t68;
        double _t78 = _t64 * _t68;
        double _t80, _t81;
        if (_t45 < _t46) {
            _t80 = _t70 * _t42;
            _t81 = 0.0;
        } else {
            _t80 = 0.0;
            _t81 = _t70 * -_t42;
        }
        double _t82 = _t70 * _t65;
        double _t86 = java.lang.Math.fma(_t74, _t74, java.lang.Math.fma(_t78, _t78, _t77 * _t77));
        double _t88 = 1.0 / java.lang.Math.sqrt(_t86);
        double _t90 = t * Math.atan2(java.lang.Math.sqrt(_t86), _t59 * _t68);
        double _t96 = _t58 * Math.sinWithCos(_t90);
        double _t97 = _t58 * Math.cosWithSin(_t90);
        double _t99, _t100, _t101;
        if (_t86 > 0.0) {
            _t99 = _t88 * _t74;
            _t100 = _t88 * _t78;
            _t101 = _t88 * _t77;
        } else {
            _t99 = _t81;
            _t100 = _t80;
            _t101 = _t82;
        }
        if (_t35 * _t36 > 0.0) {
            if (_t59 < 0.0) {
                if ((epsilon == 0.0 ? _t86 : java.lang.Math.fma(_t62, _t62, java.lang.Math.fma(_t64, _t64, _t63 * _t63))) <= epsilon) {
                    dest.putDouble(destOffset, java.lang.Math.fma(_t96, _t80, _t97 * _t44) * _t16_inv);
                    dest.putDouble(destOffset + 8, java.lang.Math.fma(_t96, _t82, _t97 * _t42) * _t16_inv);
                    dest.putDouble(destOffset + 16, java.lang.Math.fma(_t96, _t81, _t97 * _t43) * _t16_inv);
                } else {
                    dest.putDouble(destOffset, java.lang.Math.fma(_t96, _t100, _t97 * _t44) * _t16_inv);
                    dest.putDouble(destOffset + 8, java.lang.Math.fma(_t96, _t101, _t97 * _t42) * _t16_inv);
                    dest.putDouble(destOffset + 16, java.lang.Math.fma(_t96, _t99, _t97 * _t43) * _t16_inv);
                }
            } else {
                dest.putDouble(destOffset, java.lang.Math.fma(_t96, _t100, _t97 * _t44) * _t16_inv);
                dest.putDouble(destOffset + 8, java.lang.Math.fma(_t96, _t101, _t97 * _t42) * _t16_inv);
                dest.putDouble(destOffset + 16, java.lang.Math.fma(_t96, _t99, _t97 * _t43) * _t16_inv);
            }
        } else {
            dest.putDouble(destOffset, java.lang.Math.fma(t, _otherx - _selfx, _selfx));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(t, _othery - _selfy, _selfy));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(t, _otherz - _selfz, _selfz));
        }
        return dest;
    }

    /** {@code slerp_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer slerp_degenerate_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, double t, double epsilon) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        double _t2 = unitScale(_otherx, _othery, _otherz);
        double _t3 = unitScale(_selfx, _selfy, _selfz);
        double _t10 = _otherz * _t2;
        double _t11 = _otherx * _t2;
        double _t12 = _othery * _t2;
        double _t13 = _selfz * _t3;
        double _t14 = _selfx * _t3;
        double _t15 = _selfy * _t3;
        double _t16 = Math.min(_t3, _t2);
        double _t16_inv = 1.0 / _t16;
        double _t24 = detCold(_t14, _t13, _t11, _t10);
        double _t25 = detCold(_t15, _t13, _t12, _t10);
        double _t26 = detCold(_t14, _t15, _t11, _t12);
        double _t35 = _t10 * _t10 + (_t11 * _t11 + _t12 * _t12);
        double _t36 = _t13 * _t13 + (_t14 * _t14 + _t15 * _t15);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t41 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t42 = _t41 * _t15;
        double _t43 = _t41 * _t13;
        double _t44 = _t41 * _t14;
        double _t45 = java.lang.Math.abs(_t43);
        double _t46 = java.lang.Math.abs(_t44);
        double _t56 = _t40 / _t36;
        double _t58 = java.lang.Math.sqrt(_t36) * (_t16 / _t3) * (1.0 - t) + t * java.lang.Math.sqrt(_t35) * (_t16 / _t2);
        double _t59 = (_t10 * _t13 + (_t11 * _t14 + _t12 * _t15)) * _t40 * _t41;
        double _t62 = (_t14 * _t24 + _t15 * _t25) * _t56;
        double _t63 = (_t14 * _t26 - _t13 * _t25) * _t56;
        double _t64 = (-_t13 * _t24 - _t15 * _t26) * _t56;
        double _t65 = _t45 < _t46 ? -_t44 : _t43;
        double _t68 = unitScale(_t64, _t63, _t62);
        double _t70 = 1.0 / java.lang.Math.sqrt(_t42 * _t42 + _t65 * _t65);
        double _t74 = _t62 * _t68;
        double _t77 = _t63 * _t68;
        double _t78 = _t64 * _t68;
        double _t80, _t81;
        if (_t45 < _t46) {
            _t80 = _t70 * _t42;
            _t81 = 0.0;
        } else {
            _t80 = 0.0;
            _t81 = _t70 * -_t42;
        }
        double _t82 = _t70 * _t65;
        double _t86 = _t74 * _t74 + (_t78 * _t78 + _t77 * _t77);
        double _t88 = 1.0 / java.lang.Math.sqrt(_t86);
        double _t90 = t * Math.atan2(java.lang.Math.sqrt(_t86), _t59 * _t68);
        double _t96 = _t58 * Math.sinWithCos(_t90);
        double _t97 = _t58 * Math.cosWithSin(_t90);
        double _t99, _t100, _t101;
        if (_t86 > 0.0) {
            _t99 = _t88 * _t74;
            _t100 = _t88 * _t78;
            _t101 = _t88 * _t77;
        } else {
            _t99 = _t81;
            _t100 = _t80;
            _t101 = _t82;
        }
        if (_t35 * _t36 > 0.0) {
            if (_t59 < 0.0) {
                if ((epsilon == 0.0 ? _t86 : _t62 * _t62 + (_t64 * _t64 + _t63 * _t63)) <= epsilon) {
                    dest.putDouble(destOffset, (_t96 * _t80 + _t97 * _t44) * _t16_inv);
                    dest.putDouble(destOffset + 8, (_t96 * _t82 + _t97 * _t42) * _t16_inv);
                    dest.putDouble(destOffset + 16, (_t96 * _t81 + _t97 * _t43) * _t16_inv);
                } else {
                    dest.putDouble(destOffset, (_t96 * _t100 + _t97 * _t44) * _t16_inv);
                    dest.putDouble(destOffset + 8, (_t96 * _t101 + _t97 * _t42) * _t16_inv);
                    dest.putDouble(destOffset + 16, (_t96 * _t99 + _t97 * _t43) * _t16_inv);
                }
            } else {
                dest.putDouble(destOffset, (_t96 * _t100 + _t97 * _t44) * _t16_inv);
                dest.putDouble(destOffset + 8, (_t96 * _t101 + _t97 * _t42) * _t16_inv);
                dest.putDouble(destOffset + 16, (_t96 * _t99 + _t97 * _t43) * _t16_inv);
            }
        } else {
            dest.putDouble(destOffset, t * (_otherx - _selfx) + _selfx);
            dest.putDouble(destOffset + 8, t * (_othery - _selfy) + _selfy);
            dest.putDouble(destOffset + 16, t * (_otherz - _selfz) + _selfz);
        }
        return dest;
    }

    public static java.nio.ByteBuffer absolute_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.absolute_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer absolute_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, java.lang.Math.abs(_selfx));
        dest.putDouble(destOffset + 8, java.lang.Math.abs(_selfy));
        dest.putDouble(destOffset + 16, java.lang.Math.abs(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer acos_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.acos_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer acos_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.acos(_selfx));
        dest.putDouble(destOffset + 8, Math.acos(_selfy));
        dest.putDouble(destOffset + 16, Math.acos(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer addScaled_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double bX, double bY, double bZ, double scalar) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.addScaled_unsafe(_destBase, _srcBase, bX, bY, bZ, scalar);
        return dest;
    }

    public static java.nio.ByteBuffer addScaled_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double bX, double bY, double bZ, double scalar) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            dest.putDouble(destOffset, java.lang.Math.fma(scalar, bX, _selfx));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(scalar, bY, _selfy));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(scalar, bZ, _selfz));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            dest.putDouble(destOffset, scalar * bX + _selfx);
            dest.putDouble(destOffset + 8, scalar * bY + _selfy);
            dest.putDouble(destOffset + 16, scalar * bZ + _selfz);
            return dest;
        }
    }

    public static java.nio.ByteBuffer addScaled_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer b, int bOffset, double scalar) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _bBase = UnsafeOpsHolder.U.getLong(b, UnsafeCopy.BB_ADDRESS_OFFSET) + bOffset;
        Double3OpsKernelsAddress.addScaled_unsafe(_destBase, _srcBase, _bBase, scalar);
        return dest;
    }

    public static java.nio.ByteBuffer addScaled_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer b, int bOffset, double scalar) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _bx = b.getDouble(bOffset);
            double _by = b.getDouble(bOffset + 8);
            double _bz = b.getDouble(bOffset + 16);
            dest.putDouble(destOffset, java.lang.Math.fma(scalar, _bx, _selfx));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(scalar, _by, _selfy));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(scalar, _bz, _selfz));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _bx = b.getDouble(bOffset);
            double _by = b.getDouble(bOffset + 8);
            double _bz = b.getDouble(bOffset + 16);
            dest.putDouble(destOffset, scalar * _bx + _selfx);
            dest.putDouble(destOffset + 8, scalar * _by + _selfy);
            dest.putDouble(destOffset + 16, scalar * _bz + _selfz);
            return dest;
        }
    }

    public static java.nio.ByteBuffer addScaled_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double bX, double bY, double bZ, double cX, double cY, double cZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.addScaled_unsafe(_destBase, _srcBase, bX, bY, bZ, cX, cY, cZ);
        return dest;
    }

    public static java.nio.ByteBuffer addScaled_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double bX, double bY, double bZ, double cX, double cY, double cZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            dest.putDouble(destOffset, java.lang.Math.fma(bX, cX, _selfx));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(bY, cY, _selfy));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(bZ, cZ, _selfz));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            dest.putDouble(destOffset, bX * cX + _selfx);
            dest.putDouble(destOffset + 8, bY * cY + _selfy);
            dest.putDouble(destOffset + 16, bZ * cZ + _selfz);
            return dest;
        }
    }

    public static java.nio.ByteBuffer addScaled_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer b, int bOffset, java.nio.ByteBuffer c, int cOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _bBase = UnsafeOpsHolder.U.getLong(b, UnsafeCopy.BB_ADDRESS_OFFSET) + bOffset;
        long _cBase = UnsafeOpsHolder.U.getLong(c, UnsafeCopy.BB_ADDRESS_OFFSET) + cOffset;
        Double3OpsKernelsAddress.addScaled_unsafe(_destBase, _srcBase, _bBase, _cBase);
        return dest;
    }

    public static java.nio.ByteBuffer addScaled_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer b, int bOffset, java.nio.ByteBuffer c, int cOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _bx = b.getDouble(bOffset);
            double _by = b.getDouble(bOffset + 8);
            double _bz = b.getDouble(bOffset + 16);
            double _cx = c.getDouble(cOffset);
            double _cy = c.getDouble(cOffset + 8);
            double _cz = c.getDouble(cOffset + 16);
            dest.putDouble(destOffset, java.lang.Math.fma(_bx, _cx, _selfx));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(_by, _cy, _selfy));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(_bz, _cz, _selfz));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _bx = b.getDouble(bOffset);
            double _by = b.getDouble(bOffset + 8);
            double _bz = b.getDouble(bOffset + 16);
            double _cx = c.getDouble(cOffset);
            double _cy = c.getDouble(cOffset + 8);
            double _cz = c.getDouble(cOffset + 16);
            dest.putDouble(destOffset, _bx * _cx + _selfx);
            dest.putDouble(destOffset + 8, _by * _cy + _selfy);
            dest.putDouble(destOffset + 16, _bz * _cz + _selfz);
            return dest;
        }
    }

    public static double angleBetween_unsafe(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        return Double3OpsKernelsAddress.angleBetween_unsafe(_srcBase, otherX, otherY, otherZ);
    }

    public static double angleBetween_api(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleBetween_api_mulAdd(src, srcOffset, otherX, otherY, otherZ);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t3 = otherY * -_selfz;
        double _t4 = -(otherX * _selfy);
        double _t5 = otherX * -_selfz;
        double _t12 = java.lang.Math.fma(otherZ, _selfy, _t3) - java.lang.Math.fma(otherY, _selfz, _t3);
        double _t13 = java.lang.Math.fma(otherY, _selfx, _t4) - java.lang.Math.fma(otherX, _selfy, _t4);
        double _t14 = java.lang.Math.fma(otherZ, _selfx, _t5) - java.lang.Math.fma(otherX, _selfz, _t5);
        double _ct0 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3OpsKernelsByteBuffer.angleBetween_degenerate_unsafe(src, srcOffset, otherX, otherY, otherZ);
            return Double3OpsKernelsByteBuffer.angleBetween_degenerate_api(src, srcOffset, otherX, otherY, otherZ);
        }
        return Math.atan2(java.lang.Math.sqrt(_ct0), java.lang.Math.fma(otherZ, _selfz, java.lang.Math.fma(otherX, _selfx, otherY * _selfy)));
    }

    /** {@code angleBetween_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double angleBetween_api_mulAdd(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t12 = otherZ * _selfy - otherY * _selfz;
        double _t13 = otherY * _selfx - otherX * _selfy;
        double _t14 = otherZ * _selfx - otherX * _selfz;
        double _ct0 = _t12 * _t12 + (_t13 * _t13 + _t14 * _t14);
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3OpsKernelsByteBuffer.angleBetween_degenerate_unsafe(src, srcOffset, otherX, otherY, otherZ);
            return Double3OpsKernelsByteBuffer.angleBetween_degenerate_api(src, srcOffset, otherX, otherY, otherZ);
        }
        return Math.atan2(java.lang.Math.sqrt(_ct0), otherZ * _selfz + (otherX * _selfx + otherY * _selfy));
    }

    public static double angleBetween_degenerate(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3OpsKernelsByteBuffer.angleBetween_degenerate_unsafe(src, srcOffset, otherX, otherY, otherZ);
        return Double3OpsKernelsByteBuffer.angleBetween_degenerate_api(src, srcOffset, otherX, otherY, otherZ);
    }

    public static double angleBetween_degenerate_unsafe(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        return Double3OpsKernelsAddress.angleBetween_degenerate_unsafe(_srcBase, otherX, otherY, otherZ);
    }

    public static double angleBetween_degenerate_api(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleBetween_degenerate_api_mulAdd(src, srcOffset, otherX, otherY, otherZ);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = unitScale(otherX, otherY, otherZ);
        double _t1 = unitScale(_selfx, _selfy, _selfz);
        double _t8 = otherY * _t0;
        double _t9 = _selfx * _t1;
        double _t10 = otherX * _t0;
        double _t11 = _selfy * _t1;
        double _t12 = otherZ * _t0;
        double _t13 = _selfz * _t1;
        double _t17 = -(_t10 * _t11);
        double _t18 = -(_t8 * _t13);
        double _t19 = -(_t12 * _t9);
        double _t26 = java.lang.Math.fma(_t8, _t9, _t17) - java.lang.Math.fma(_t10, _t11, _t17);
        double _t27 = java.lang.Math.fma(_t12, _t11, _t18) - java.lang.Math.fma(_t8, _t13, _t18);
        double _t28 = java.lang.Math.fma(_t10, _t13, _t19) - java.lang.Math.fma(_t12, _t9, _t19);
        double _t29 = unitScale(_t27, _t28, _t26);
        double _t33 = _t26 * _t29;
        double _t34 = _t28 * _t29;
        double _t35 = _t27 * _t29;
        return Math.atan2(java.lang.Math.sqrt(java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35))), java.lang.Math.fma(_t12, _t13, java.lang.Math.fma(_t10, _t9, _t8 * _t11)) * _t29);
    }

    /** {@code angleBetween_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double angleBetween_degenerate_api_mulAdd(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = unitScale(otherX, otherY, otherZ);
        double _t1 = unitScale(_selfx, _selfy, _selfz);
        double _t8 = otherY * _t0;
        double _t9 = _selfx * _t1;
        double _t10 = otherX * _t0;
        double _t11 = _selfy * _t1;
        double _t12 = otherZ * _t0;
        double _t13 = _selfz * _t1;
        double _t26 = _t8 * _t9 - _t10 * _t11;
        double _t27 = _t12 * _t11 - _t8 * _t13;
        double _t28 = _t10 * _t13 - _t12 * _t9;
        double _t29 = unitScale(_t27, _t28, _t26);
        double _t33 = _t26 * _t29;
        double _t34 = _t28 * _t29;
        double _t35 = _t27 * _t29;
        return Math.atan2(java.lang.Math.sqrt(_t33 * _t33 + (_t34 * _t34 + _t35 * _t35)), (_t12 * _t13 + (_t10 * _t9 + _t8 * _t11)) * _t29);
    }

    public static double angleBetween_unsafe(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        return Double3OpsKernelsAddress.angleBetween_unsafe(_srcBase, _otherBase);
    }

    public static double angleBetween_api(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleBetween_api_mulAdd(src, srcOffset, other, otherOffset);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        double _t3 = _othery * -_selfz;
        double _t4 = -(_otherx * _selfy);
        double _t5 = _otherx * -_selfz;
        double _t12 = java.lang.Math.fma(_otherz, _selfy, _t3) - java.lang.Math.fma(_othery, _selfz, _t3);
        double _t13 = java.lang.Math.fma(_othery, _selfx, _t4) - java.lang.Math.fma(_otherx, _selfy, _t4);
        double _t14 = java.lang.Math.fma(_otherz, _selfx, _t5) - java.lang.Math.fma(_otherx, _selfz, _t5);
        double _ct0 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Double3OpsKernelsByteBuffer.angleBetween_degenerate_unsafe(src, srcOffset, other, otherOffset);
            return Double3OpsKernelsByteBuffer.angleBetween_degenerate_api(src, srcOffset, other, otherOffset);
        }
        return Math.atan2(java.lang.Math.sqrt(_ct0), java.lang.Math.fma(_otherz, _selfz, java.lang.Math.fma(_otherx, _selfx, _othery * _selfy)));
    }

    /** {@code angleBetween_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double angleBetween_api_mulAdd(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        double _t12 = _otherz * _selfy - _othery * _selfz;
        double _t13 = _othery * _selfx - _otherx * _selfy;
        double _t14 = _otherz * _selfx - _otherx * _selfz;
        double _ct0 = _t12 * _t12 + (_t13 * _t13 + _t14 * _t14);
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Double3OpsKernelsByteBuffer.angleBetween_degenerate_unsafe(src, srcOffset, other, otherOffset);
            return Double3OpsKernelsByteBuffer.angleBetween_degenerate_api(src, srcOffset, other, otherOffset);
        }
        return Math.atan2(java.lang.Math.sqrt(_ct0), _otherz * _selfz + (_otherx * _selfx + _othery * _selfy));
    }

    public static double angleBetween_degenerate(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Double3OpsKernelsByteBuffer.angleBetween_degenerate_unsafe(src, srcOffset, other, otherOffset);
        return Double3OpsKernelsByteBuffer.angleBetween_degenerate_api(src, srcOffset, other, otherOffset);
    }

    public static double angleBetween_degenerate_unsafe(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        return Double3OpsKernelsAddress.angleBetween_degenerate_unsafe(_srcBase, _otherBase);
    }

    public static double angleBetween_degenerate_api(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleBetween_degenerate_api_mulAdd(src, srcOffset, other, otherOffset);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        double _t0 = unitScale(_otherx, _othery, _otherz);
        double _t1 = unitScale(_selfx, _selfy, _selfz);
        double _t8 = _othery * _t0;
        double _t9 = _selfx * _t1;
        double _t10 = _otherx * _t0;
        double _t11 = _selfy * _t1;
        double _t12 = _otherz * _t0;
        double _t13 = _selfz * _t1;
        double _t17 = -(_t10 * _t11);
        double _t18 = -(_t8 * _t13);
        double _t19 = -(_t12 * _t9);
        double _t26 = java.lang.Math.fma(_t8, _t9, _t17) - java.lang.Math.fma(_t10, _t11, _t17);
        double _t27 = java.lang.Math.fma(_t12, _t11, _t18) - java.lang.Math.fma(_t8, _t13, _t18);
        double _t28 = java.lang.Math.fma(_t10, _t13, _t19) - java.lang.Math.fma(_t12, _t9, _t19);
        double _t29 = unitScale(_t27, _t28, _t26);
        double _t33 = _t26 * _t29;
        double _t34 = _t28 * _t29;
        double _t35 = _t27 * _t29;
        return Math.atan2(java.lang.Math.sqrt(java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35))), java.lang.Math.fma(_t12, _t13, java.lang.Math.fma(_t10, _t9, _t8 * _t11)) * _t29);
    }

    /** {@code angleBetween_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double angleBetween_degenerate_api_mulAdd(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        double _t0 = unitScale(_otherx, _othery, _otherz);
        double _t1 = unitScale(_selfx, _selfy, _selfz);
        double _t8 = _othery * _t0;
        double _t9 = _selfx * _t1;
        double _t10 = _otherx * _t0;
        double _t11 = _selfy * _t1;
        double _t12 = _otherz * _t0;
        double _t13 = _selfz * _t1;
        double _t26 = _t8 * _t9 - _t10 * _t11;
        double _t27 = _t12 * _t11 - _t8 * _t13;
        double _t28 = _t10 * _t13 - _t12 * _t9;
        double _t29 = unitScale(_t27, _t28, _t26);
        double _t33 = _t26 * _t29;
        double _t34 = _t28 * _t29;
        double _t35 = _t27 * _t29;
        return Math.atan2(java.lang.Math.sqrt(_t33 * _t33 + (_t34 * _t34 + _t35 * _t35)), (_t12 * _t13 + (_t10 * _t9 + _t8 * _t11)) * _t29);
    }

    public static java.nio.ByteBuffer asin_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.asin_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer asin_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.asin(_selfx));
        dest.putDouble(destOffset + 8, Math.asin(_selfy));
        dest.putDouble(destOffset + 16, Math.asin(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer atan_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.atan_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer atan_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.atan(_selfx));
        dest.putDouble(destOffset + 8, Math.atan(_selfy));
        dest.putDouble(destOffset + 16, Math.atan(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer atan2_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double x) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.atan2_unsafe(_destBase, _srcBase, x);
        return dest;
    }

    public static java.nio.ByteBuffer atan2_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double x) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.atan2(_selfx, x));
        dest.putDouble(destOffset + 8, Math.atan2(_selfy, x));
        dest.putDouble(destOffset + 16, Math.atan2(_selfz, x));
        return dest;
    }

    public static java.nio.ByteBuffer atan2_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double xX, double xY, double xZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.atan2_unsafe(_destBase, _srcBase, xX, xY, xZ);
        return dest;
    }

    public static java.nio.ByteBuffer atan2_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double xX, double xY, double xZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.atan2(_selfx, xX));
        dest.putDouble(destOffset + 8, Math.atan2(_selfy, xY));
        dest.putDouble(destOffset + 16, Math.atan2(_selfz, xZ));
        return dest;
    }

    public static java.nio.ByteBuffer atan2_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer x, int xOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _xBase = UnsafeOpsHolder.U.getLong(x, UnsafeCopy.BB_ADDRESS_OFFSET) + xOffset;
        Double3OpsKernelsAddress.atan2_unsafe(_destBase, _srcBase, _xBase);
        return dest;
    }

    public static java.nio.ByteBuffer atan2_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer x, int xOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _xx = x.getDouble(xOffset);
        double _xy = x.getDouble(xOffset + 8);
        double _xz = x.getDouble(xOffset + 16);
        dest.putDouble(destOffset, Math.atan2(_selfx, _xx));
        dest.putDouble(destOffset + 8, Math.atan2(_selfy, _xy));
        dest.putDouble(destOffset + 16, Math.atan2(_selfz, _xz));
        return dest;
    }

    public static java.nio.ByteBuffer cbrt_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.cbrt_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer cbrt_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.cbrt(_selfx));
        dest.putDouble(destOffset + 8, Math.cbrt(_selfy));
        dest.putDouble(destOffset + 16, Math.cbrt(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer ceil_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.ceil_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer ceil_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.ceil(_selfx));
        dest.putDouble(destOffset + 8, Math.ceil(_selfy));
        dest.putDouble(destOffset + 16, Math.ceil(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer clamp_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double min, double max) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.clamp_unsafe(_destBase, _srcBase, min, max);
        return dest;
    }

    public static java.nio.ByteBuffer clamp_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double min, double max) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.min(Math.max(_selfx, min), max));
        dest.putDouble(destOffset + 8, Math.min(Math.max(_selfy, min), max));
        dest.putDouble(destOffset + 16, Math.min(Math.max(_selfz, min), max));
        return dest;
    }

    public static java.nio.ByteBuffer clamp_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.clamp_unsafe(_destBase, _srcBase, minX, minY, minZ, maxX, maxY, maxZ);
        return dest;
    }

    public static java.nio.ByteBuffer clamp_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.min(Math.max(_selfx, minX), maxX));
        dest.putDouble(destOffset + 8, Math.min(Math.max(_selfy, minY), maxY));
        dest.putDouble(destOffset + 16, Math.min(Math.max(_selfz, minZ), maxZ));
        return dest;
    }

    public static java.nio.ByteBuffer clamp_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer min, int minOffset, java.nio.ByteBuffer max, int maxOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _minBase = UnsafeOpsHolder.U.getLong(min, UnsafeCopy.BB_ADDRESS_OFFSET) + minOffset;
        long _maxBase = UnsafeOpsHolder.U.getLong(max, UnsafeCopy.BB_ADDRESS_OFFSET) + maxOffset;
        Double3OpsKernelsAddress.clamp_unsafe(_destBase, _srcBase, _minBase, _maxBase);
        return dest;
    }

    public static java.nio.ByteBuffer clamp_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer min, int minOffset, java.nio.ByteBuffer max, int maxOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _minx = min.getDouble(minOffset);
        double _miny = min.getDouble(minOffset + 8);
        double _minz = min.getDouble(minOffset + 16);
        double _maxx = max.getDouble(maxOffset);
        double _maxy = max.getDouble(maxOffset + 8);
        double _maxz = max.getDouble(maxOffset + 16);
        dest.putDouble(destOffset, Math.min(Math.max(_selfx, _minx), _maxx));
        dest.putDouble(destOffset + 8, Math.min(Math.max(_selfy, _miny), _maxy));
        dest.putDouble(destOffset + 16, Math.min(Math.max(_selfz, _minz), _maxz));
        return dest;
    }

    public static java.nio.ByteBuffer closestPointOnLine_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double lineStartX, double lineStartY, double lineStartZ, double lineEndX, double lineEndY, double lineEndZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.closestPointOnLine_unsafe(_destBase, _srcBase, lineStartX, lineStartY, lineStartZ, lineEndX, lineEndY, lineEndZ);
        return dest;
    }

    public static java.nio.ByteBuffer closestPointOnLine_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double lineStartX, double lineStartY, double lineStartZ, double lineEndX, double lineEndY, double lineEndZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return closestPointOnLine_api_mulAdd(dest, destOffset, src, srcOffset, lineStartX, lineStartY, lineStartZ, lineEndX, lineEndY, lineEndZ);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = lineEndX - lineStartX;
        double _t1 = lineEndZ - lineStartZ;
        double _t4 = lineEndY - lineStartY;
        double _t15 = java.lang.Math.fma(_t1, _selfz - lineStartZ, java.lang.Math.fma(_t0, _selfx - lineStartX, _t4 * (_selfy - lineStartY)));
        double _t16 = java.lang.Math.fma(_t1, _selfz - lineEndZ, java.lang.Math.fma(_t0, _selfx - lineEndX, _t4 * (_selfy - lineEndY)));
        double _t23 = (_t15 <= -_t16 ? Math.max(0.0, _t15) : Math.min(0.0, _t16)) / Math.max(java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t0, _t0, _t4 * _t4)), 4.9E-324);
        if (_t15 <= -_t16) {
            dest.putDouble(destOffset, _t0 * _t23 + lineStartX);
            dest.putDouble(destOffset + 8, _t4 * _t23 + lineStartY);
            dest.putDouble(destOffset + 16, _t1 * _t23 + lineStartZ);
        } else {
            dest.putDouble(destOffset, _t0 * _t23 + lineEndX);
            dest.putDouble(destOffset + 8, _t4 * _t23 + lineEndY);
            dest.putDouble(destOffset + 16, _t1 * _t23 + lineEndZ);
        }
        return dest;
    }

    /** {@code closestPointOnLine_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer closestPointOnLine_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double lineStartX, double lineStartY, double lineStartZ, double lineEndX, double lineEndY, double lineEndZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = lineEndX - lineStartX;
        double _t1 = lineEndZ - lineStartZ;
        double _t4 = lineEndY - lineStartY;
        double _t15 = _t1 * (_selfz - lineStartZ) + (_t0 * (_selfx - lineStartX) + _t4 * (_selfy - lineStartY));
        double _t16 = _t1 * (_selfz - lineEndZ) + (_t0 * (_selfx - lineEndX) + _t4 * (_selfy - lineEndY));
        double _t23 = (_t15 <= -_t16 ? Math.max(0.0, _t15) : Math.min(0.0, _t16)) / Math.max(_t1 * _t1 + (_t0 * _t0 + _t4 * _t4), 4.9E-324);
        if (_t15 <= -_t16) {
            dest.putDouble(destOffset, _t0 * _t23 + lineStartX);
            dest.putDouble(destOffset + 8, _t4 * _t23 + lineStartY);
            dest.putDouble(destOffset + 16, _t1 * _t23 + lineStartZ);
        } else {
            dest.putDouble(destOffset, _t0 * _t23 + lineEndX);
            dest.putDouble(destOffset + 8, _t4 * _t23 + lineEndY);
            dest.putDouble(destOffset + 16, _t1 * _t23 + lineEndZ);
        }
        return dest;
    }

    public static java.nio.ByteBuffer closestPointOnLine_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer lineStart, int lineStartOffset, java.nio.ByteBuffer lineEnd, int lineEndOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _lineStartBase = UnsafeOpsHolder.U.getLong(lineStart, UnsafeCopy.BB_ADDRESS_OFFSET) + lineStartOffset;
        long _lineEndBase = UnsafeOpsHolder.U.getLong(lineEnd, UnsafeCopy.BB_ADDRESS_OFFSET) + lineEndOffset;
        Double3OpsKernelsAddress.closestPointOnLine_unsafe(_destBase, _srcBase, _lineStartBase, _lineEndBase);
        return dest;
    }

    public static java.nio.ByteBuffer closestPointOnLine_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer lineStart, int lineStartOffset, java.nio.ByteBuffer lineEnd, int lineEndOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return closestPointOnLine_api_fma(dest, destOffset, src, srcOffset, lineStart, lineStartOffset, lineEnd, lineEndOffset);
        return closestPointOnLine_api_mulAdd(dest, destOffset, src, srcOffset, lineStart, lineStartOffset, lineEnd, lineEndOffset);
    }

    /** {@code closestPointOnLine_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer closestPointOnLine_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer lineStart, int lineStartOffset, java.nio.ByteBuffer lineEnd, int lineEndOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _lineStartx = lineStart.getDouble(lineStartOffset);
        double _lineStarty = lineStart.getDouble(lineStartOffset + 8);
        double _lineStartz = lineStart.getDouble(lineStartOffset + 16);
        double _lineEndx = lineEnd.getDouble(lineEndOffset);
        double _lineEndy = lineEnd.getDouble(lineEndOffset + 8);
        double _lineEndz = lineEnd.getDouble(lineEndOffset + 16);
        double _t0 = _lineEndx - _lineStartx;
        double _t1 = _lineEndz - _lineStartz;
        double _t4 = _lineEndy - _lineStarty;
        double _t15 = java.lang.Math.fma(_t1, _selfz - _lineStartz, java.lang.Math.fma(_t0, _selfx - _lineStartx, _t4 * (_selfy - _lineStarty)));
        double _t16 = java.lang.Math.fma(_t1, _selfz - _lineEndz, java.lang.Math.fma(_t0, _selfx - _lineEndx, _t4 * (_selfy - _lineEndy)));
        return closestPointOnLine_api_fma_s6050f9f_1(dest, destOffset, _lineStartx, _lineStarty, _lineStartz, _lineEndx, _lineEndy, _lineEndz, _t0, _t1, _t4, _t15, _t16, (_t15 <= -_t16 ? Math.max(0.0, _t15) : Math.min(0.0, _t16)) / Math.max(java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t0, _t0, _t4 * _t4)), 4.9E-324));
    }

    /** Piece 2 of {@code closestPointOnLine_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer closestPointOnLine_api_fma_s6050f9f_1(java.nio.ByteBuffer dest, int destOffset, double _lineStartx, double _lineStarty, double _lineStartz, double _lineEndx, double _lineEndy, double _lineEndz, double _t0, double _t1, double _t4, double _t15, double _t16, double _t23) {
        if (_t15 <= -_t16) {
            dest.putDouble(destOffset, _t0 * _t23 + _lineStartx);
            dest.putDouble(destOffset + 8, _t4 * _t23 + _lineStarty);
            dest.putDouble(destOffset + 16, _t1 * _t23 + _lineStartz);
        } else {
            dest.putDouble(destOffset, _t0 * _t23 + _lineEndx);
            dest.putDouble(destOffset + 8, _t4 * _t23 + _lineEndy);
            dest.putDouble(destOffset + 16, _t1 * _t23 + _lineEndz);
        }
        return dest;
    }

    /** {@code closestPointOnLine_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer closestPointOnLine_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer lineStart, int lineStartOffset, java.nio.ByteBuffer lineEnd, int lineEndOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _lineStartx = lineStart.getDouble(lineStartOffset);
        double _lineStarty = lineStart.getDouble(lineStartOffset + 8);
        double _lineStartz = lineStart.getDouble(lineStartOffset + 16);
        double _lineEndx = lineEnd.getDouble(lineEndOffset);
        double _lineEndy = lineEnd.getDouble(lineEndOffset + 8);
        double _lineEndz = lineEnd.getDouble(lineEndOffset + 16);
        double _t0 = _lineEndx - _lineStartx;
        double _t1 = _lineEndz - _lineStartz;
        double _t4 = _lineEndy - _lineStarty;
        double _t15 = _t1 * (_selfz - _lineStartz) + (_t0 * (_selfx - _lineStartx) + _t4 * (_selfy - _lineStarty));
        double _t16 = _t1 * (_selfz - _lineEndz) + (_t0 * (_selfx - _lineEndx) + _t4 * (_selfy - _lineEndy));
        return closestPointOnLine_api_mulAdd_sd24be8be_1(dest, destOffset, _lineStartx, _lineStarty, _lineStartz, _lineEndx, _lineEndy, _lineEndz, _t0, _t1, _t4, _t15, _t16, (_t15 <= -_t16 ? Math.max(0.0, _t15) : Math.min(0.0, _t16)) / Math.max(_t1 * _t1 + (_t0 * _t0 + _t4 * _t4), 4.9E-324));
    }

    /** Piece 2 of {@code closestPointOnLine_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer closestPointOnLine_api_mulAdd_sd24be8be_1(java.nio.ByteBuffer dest, int destOffset, double _lineStartx, double _lineStarty, double _lineStartz, double _lineEndx, double _lineEndy, double _lineEndz, double _t0, double _t1, double _t4, double _t15, double _t16, double _t23) {
        if (_t15 <= -_t16) {
            dest.putDouble(destOffset, _t0 * _t23 + _lineStartx);
            dest.putDouble(destOffset + 8, _t4 * _t23 + _lineStarty);
            dest.putDouble(destOffset + 16, _t1 * _t23 + _lineStartz);
        } else {
            dest.putDouble(destOffset, _t0 * _t23 + _lineEndx);
            dest.putDouble(destOffset + 8, _t4 * _t23 + _lineEndy);
            dest.putDouble(destOffset + 16, _t1 * _t23 + _lineEndz);
        }
        return dest;
    }

    public static double compAdd_unsafe(java.nio.ByteBuffer src, int srcOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        return Double3OpsKernelsAddress.compAdd_unsafe(_srcBase);
    }

    public static double compAdd_api(java.nio.ByteBuffer src, int srcOffset) {
        return src.getDouble(srcOffset + 16) + (src.getDouble(srcOffset) + src.getDouble(srcOffset + 8));
    }

    public static double compMax_unsafe(java.nio.ByteBuffer src, int srcOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        return Double3OpsKernelsAddress.compMax_unsafe(_srcBase);
    }

    public static double compMax_api(java.nio.ByteBuffer src, int srcOffset) {
        return Math.max(Math.max(src.getDouble(srcOffset), src.getDouble(srcOffset + 8)), src.getDouble(srcOffset + 16));
    }

    public static double compMin_unsafe(java.nio.ByteBuffer src, int srcOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        return Double3OpsKernelsAddress.compMin_unsafe(_srcBase);
    }

    public static double compMin_api(java.nio.ByteBuffer src, int srcOffset) {
        return Math.min(Math.min(src.getDouble(srcOffset), src.getDouble(srcOffset + 8)), src.getDouble(srcOffset + 16));
    }

    public static double compMul_unsafe(java.nio.ByteBuffer src, int srcOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        return Double3OpsKernelsAddress.compMul_unsafe(_srcBase);
    }

    public static double compMul_api(java.nio.ByteBuffer src, int srcOffset) {
        return src.getDouble(srcOffset + 16) * src.getDouble(srcOffset) * src.getDouble(srcOffset + 8);
    }

    public static java.nio.ByteBuffer copySign_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double sign) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.copySign_unsafe(_destBase, _srcBase, sign);
        return dest;
    }

    public static java.nio.ByteBuffer copySign_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double sign) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.copySign(_selfx, sign));
        dest.putDouble(destOffset + 8, Math.copySign(_selfy, sign));
        dest.putDouble(destOffset + 16, Math.copySign(_selfz, sign));
        return dest;
    }

    public static java.nio.ByteBuffer copySign_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double signX, double signY, double signZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.copySign_unsafe(_destBase, _srcBase, signX, signY, signZ);
        return dest;
    }

    public static java.nio.ByteBuffer copySign_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double signX, double signY, double signZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.copySign(_selfx, signX));
        dest.putDouble(destOffset + 8, Math.copySign(_selfy, signY));
        dest.putDouble(destOffset + 16, Math.copySign(_selfz, signZ));
        return dest;
    }

    public static java.nio.ByteBuffer copySign_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer sign, int signOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _signBase = UnsafeOpsHolder.U.getLong(sign, UnsafeCopy.BB_ADDRESS_OFFSET) + signOffset;
        Double3OpsKernelsAddress.copySign_unsafe(_destBase, _srcBase, _signBase);
        return dest;
    }

    public static java.nio.ByteBuffer copySign_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer sign, int signOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _signx = sign.getDouble(signOffset);
        double _signy = sign.getDouble(signOffset + 8);
        double _signz = sign.getDouble(signOffset + 16);
        dest.putDouble(destOffset, Math.copySign(_selfx, _signx));
        dest.putDouble(destOffset + 8, Math.copySign(_selfy, _signy));
        dest.putDouble(destOffset + 16, Math.copySign(_selfz, _signz));
        return dest;
    }

    public static java.nio.ByteBuffer cos_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.cos_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer cos_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.cos(_selfx));
        dest.putDouble(destOffset + 8, Math.cos(_selfy));
        dest.putDouble(destOffset + 16, Math.cos(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer cosh_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.cosh_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer cosh_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.cosh(_selfx));
        dest.putDouble(destOffset + 8, Math.cosh(_selfy));
        dest.putDouble(destOffset + 16, Math.cosh(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer cross_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.cross_unsafe(_destBase, _srcBase, otherX, otherY, otherZ);
        return dest;
    }

    public static java.nio.ByteBuffer cross_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t3 = -(otherY * _selfz);
            double _t4 = -(otherZ * _selfx);
            double _t5 = -(otherX * _selfy);
            dest.putDouble(destOffset, java.lang.Math.fma(otherZ, _selfy, _t3) - java.lang.Math.fma(otherY, _selfz, _t3));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(otherX, _selfz, _t4) - java.lang.Math.fma(otherZ, _selfx, _t4));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(otherY, _selfx, _t5) - java.lang.Math.fma(otherX, _selfy, _t5));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            dest.putDouble(destOffset, otherZ * _selfy - otherY * _selfz);
            dest.putDouble(destOffset + 8, otherX * _selfz - otherZ * _selfx);
            dest.putDouble(destOffset + 16, otherY * _selfx - otherX * _selfy);
            return dest;
        }
    }

    public static java.nio.ByteBuffer cross_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3OpsKernelsAddress.cross_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.ByteBuffer cross_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return cross_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        double _t3 = -(_othery * _selfz);
        double _t4 = -(_otherz * _selfx);
        double _t5 = -(_otherx * _selfy);
        dest.putDouble(destOffset, java.lang.Math.fma(_otherz, _selfy, _t3) - java.lang.Math.fma(_othery, _selfz, _t3));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_otherx, _selfz, _t4) - java.lang.Math.fma(_otherz, _selfx, _t4));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_othery, _selfx, _t5) - java.lang.Math.fma(_otherx, _selfy, _t5));
        return dest;
    }

    /** {@code cross_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer cross_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        dest.putDouble(destOffset, _otherz * _selfy - _othery * _selfz);
        dest.putDouble(destOffset + 8, _otherx * _selfz - _otherz * _selfx);
        dest.putDouble(destOffset + 16, _othery * _selfx - _otherx * _selfy);
        return dest;
    }

    public static java.nio.ByteBuffer degrees_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.degrees_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer degrees_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.toDegrees(_selfx));
        dest.putDouble(destOffset + 8, Math.toDegrees(_selfy));
        dest.putDouble(destOffset + 16, Math.toDegrees(_selfz));
        return dest;
    }

    public static double distance_unsafe(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        return Double3OpsKernelsAddress.distance_unsafe(_srcBase, otherX, otherY, otherZ);
    }

    public static double distance_api(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _t0 = src.getDouble(srcOffset + 16) - otherZ;
            double _t1 = src.getDouble(srcOffset) - otherX;
            double _t2 = src.getDouble(srcOffset + 8) - otherY;
            return java.lang.Math.sqrt(java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, _t2 * _t2)));
        } else {
            double _t0 = src.getDouble(srcOffset + 16) - otherZ;
            double _t1 = src.getDouble(srcOffset) - otherX;
            double _t2 = src.getDouble(srcOffset + 8) - otherY;
            return java.lang.Math.sqrt(_t0 * _t0 + (_t1 * _t1 + _t2 * _t2));
        }
    }

    public static double distance_unsafe(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        return Double3OpsKernelsAddress.distance_unsafe(_srcBase, _otherBase);
    }

    public static double distance_api(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _t0 = src.getDouble(srcOffset + 16) - other.getDouble(otherOffset + 16);
            double _t1 = src.getDouble(srcOffset) - other.getDouble(otherOffset);
            double _t2 = src.getDouble(srcOffset + 8) - other.getDouble(otherOffset + 8);
            return java.lang.Math.sqrt(java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, _t2 * _t2)));
        } else {
            double _t0 = src.getDouble(srcOffset + 16) - other.getDouble(otherOffset + 16);
            double _t1 = src.getDouble(srcOffset) - other.getDouble(otherOffset);
            double _t2 = src.getDouble(srcOffset + 8) - other.getDouble(otherOffset + 8);
            return java.lang.Math.sqrt(_t0 * _t0 + (_t1 * _t1 + _t2 * _t2));
        }
    }

    public static double distanceSquared_unsafe(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        return Double3OpsKernelsAddress.distanceSquared_unsafe(_srcBase, otherX, otherY, otherZ);
    }

    public static double distanceSquared_api(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _t0 = src.getDouble(srcOffset + 16) - otherZ;
            double _t1 = src.getDouble(srcOffset) - otherX;
            double _t2 = src.getDouble(srcOffset + 8) - otherY;
            return java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, _t2 * _t2));
        } else {
            double _t0 = src.getDouble(srcOffset + 16) - otherZ;
            double _t1 = src.getDouble(srcOffset) - otherX;
            double _t2 = src.getDouble(srcOffset + 8) - otherY;
            return _t0 * _t0 + (_t1 * _t1 + _t2 * _t2);
        }
    }

    public static double distanceSquared_unsafe(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        return Double3OpsKernelsAddress.distanceSquared_unsafe(_srcBase, _otherBase);
    }

    public static double distanceSquared_api(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _t0 = src.getDouble(srcOffset + 16) - other.getDouble(otherOffset + 16);
            double _t1 = src.getDouble(srcOffset) - other.getDouble(otherOffset);
            double _t2 = src.getDouble(srcOffset + 8) - other.getDouble(otherOffset + 8);
            return java.lang.Math.fma(_t0, _t0, java.lang.Math.fma(_t1, _t1, _t2 * _t2));
        } else {
            double _t0 = src.getDouble(srcOffset + 16) - other.getDouble(otherOffset + 16);
            double _t1 = src.getDouble(srcOffset) - other.getDouble(otherOffset);
            double _t2 = src.getDouble(srcOffset + 8) - other.getDouble(otherOffset + 8);
            return _t0 * _t0 + (_t1 * _t1 + _t2 * _t2);
        }
    }

    public static double dot_unsafe(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        return Double3OpsKernelsAddress.dot_unsafe(_srcBase, otherX, otherY, otherZ);
    }

    public static double dot_api(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            return java.lang.Math.fma(otherZ, src.getDouble(srcOffset + 16), java.lang.Math.fma(otherX, src.getDouble(srcOffset), otherY * src.getDouble(srcOffset + 8)));
        } else {
            return otherZ * src.getDouble(srcOffset + 16) + (otherX * src.getDouble(srcOffset) + otherY * src.getDouble(srcOffset + 8));
        }
    }

    public static double dot_unsafe(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        return Double3OpsKernelsAddress.dot_unsafe(_srcBase, _otherBase);
    }

    public static double dot_api(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            return java.lang.Math.fma(other.getDouble(otherOffset + 16), src.getDouble(srcOffset + 16), java.lang.Math.fma(other.getDouble(otherOffset), src.getDouble(srcOffset), other.getDouble(otherOffset + 8) * src.getDouble(srcOffset + 8)));
        } else {
            return other.getDouble(otherOffset + 16) * src.getDouble(srcOffset + 16) + (other.getDouble(otherOffset) * src.getDouble(srcOffset) + other.getDouble(otherOffset + 8) * src.getDouble(srcOffset + 8));
        }
    }

    public static java.nio.ByteBuffer exp_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.exp_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer exp_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.exp(_selfx));
        dest.putDouble(destOffset + 8, Math.exp(_selfy));
        dest.putDouble(destOffset + 16, Math.exp(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer exp2_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.exp2_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer exp2_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.pow(2.0, _selfx));
        dest.putDouble(destOffset + 8, Math.pow(2.0, _selfy));
        dest.putDouble(destOffset + 16, Math.pow(2.0, _selfz));
        return dest;
    }

    public static java.nio.ByteBuffer expm1_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.expm1_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer expm1_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.expm1(_selfx));
        dest.putDouble(destOffset + 8, Math.expm1(_selfy));
        dest.putDouble(destOffset + 16, Math.expm1(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer faceforward_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double IX, double IY, double IZ, double NrefX, double NrefY, double NrefZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.faceforward_unsafe(_destBase, _srcBase, IX, IY, IZ, NrefX, NrefY, NrefZ);
        return dest;
    }

    public static java.nio.ByteBuffer faceforward_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double IX, double IY, double IZ, double NrefX, double NrefY, double NrefZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t3 = java.lang.Math.fma(IZ, NrefZ, java.lang.Math.fma(IX, NrefX, IY * NrefY)) < 0.0 ? 1.0 : -1.0;
            dest.putDouble(destOffset, _selfx * _t3);
            dest.putDouble(destOffset + 8, _selfy * _t3);
            dest.putDouble(destOffset + 16, _selfz * _t3);
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t3 = IZ * NrefZ + (IX * NrefX + IY * NrefY) < 0.0 ? 1.0 : -1.0;
            dest.putDouble(destOffset, _selfx * _t3);
            dest.putDouble(destOffset + 8, _selfy * _t3);
            dest.putDouble(destOffset + 16, _selfz * _t3);
            return dest;
        }
    }

    public static java.nio.ByteBuffer faceforward_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer I, int IOffset, java.nio.ByteBuffer Nref, int NrefOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _IBase = UnsafeOpsHolder.U.getLong(I, UnsafeCopy.BB_ADDRESS_OFFSET) + IOffset;
        long _NrefBase = UnsafeOpsHolder.U.getLong(Nref, UnsafeCopy.BB_ADDRESS_OFFSET) + NrefOffset;
        Double3OpsKernelsAddress.faceforward_unsafe(_destBase, _srcBase, _IBase, _NrefBase);
        return dest;
    }

    public static java.nio.ByteBuffer faceforward_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer I, int IOffset, java.nio.ByteBuffer Nref, int NrefOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return faceforward_api_mulAdd(dest, destOffset, src, srcOffset, I, IOffset, Nref, NrefOffset);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t3 = java.lang.Math.fma(I.getDouble(IOffset + 16), Nref.getDouble(NrefOffset + 16), java.lang.Math.fma(I.getDouble(IOffset), Nref.getDouble(NrefOffset), I.getDouble(IOffset + 8) * Nref.getDouble(NrefOffset + 8))) < 0.0 ? 1.0 : -1.0;
        dest.putDouble(destOffset, _selfx * _t3);
        dest.putDouble(destOffset + 8, _selfy * _t3);
        dest.putDouble(destOffset + 16, _selfz * _t3);
        return dest;
    }

    /** {@code faceforward_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer faceforward_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer I, int IOffset, java.nio.ByteBuffer Nref, int NrefOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t3 = I.getDouble(IOffset + 16) * Nref.getDouble(NrefOffset + 16) + (I.getDouble(IOffset) * Nref.getDouble(NrefOffset) + I.getDouble(IOffset + 8) * Nref.getDouble(NrefOffset + 8)) < 0.0 ? 1.0 : -1.0;
        dest.putDouble(destOffset, _selfx * _t3);
        dest.putDouble(destOffset + 8, _selfy * _t3);
        dest.putDouble(destOffset + 16, _selfz * _t3);
        return dest;
    }

    public static java.nio.ByteBuffer floor_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.floor_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer floor_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.floor(_selfx));
        dest.putDouble(destOffset + 8, Math.floor(_selfy));
        dest.putDouble(destOffset + 16, Math.floor(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer fract_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.fract_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer fract_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.min(_selfx - Math.floor(_selfx), 0.9999999999999999));
        dest.putDouble(destOffset + 8, Math.min(_selfy - Math.floor(_selfy), 0.9999999999999999));
        dest.putDouble(destOffset + 16, Math.min(_selfz - Math.floor(_selfz), 0.9999999999999999));
        return dest;
    }

    public static java.nio.ByteBuffer hypot_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double y) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.hypot_unsafe(_destBase, _srcBase, y);
        return dest;
    }

    public static java.nio.ByteBuffer hypot_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double y) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.hypot(_selfx, y));
        dest.putDouble(destOffset + 8, Math.hypot(_selfy, y));
        dest.putDouble(destOffset + 16, Math.hypot(_selfz, y));
        return dest;
    }

    public static java.nio.ByteBuffer hypot_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double yX, double yY, double yZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.hypot_unsafe(_destBase, _srcBase, yX, yY, yZ);
        return dest;
    }

    public static java.nio.ByteBuffer hypot_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double yX, double yY, double yZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.hypot(_selfx, yX));
        dest.putDouble(destOffset + 8, Math.hypot(_selfy, yY));
        dest.putDouble(destOffset + 16, Math.hypot(_selfz, yZ));
        return dest;
    }

    public static java.nio.ByteBuffer hypot_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer y, int yOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _yBase = UnsafeOpsHolder.U.getLong(y, UnsafeCopy.BB_ADDRESS_OFFSET) + yOffset;
        Double3OpsKernelsAddress.hypot_unsafe(_destBase, _srcBase, _yBase);
        return dest;
    }

    public static java.nio.ByteBuffer hypot_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer y, int yOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _yx = y.getDouble(yOffset);
        double _yy = y.getDouble(yOffset + 8);
        double _yz = y.getDouble(yOffset + 16);
        dest.putDouble(destOffset, Math.hypot(_selfx, _yx));
        dest.putDouble(destOffset + 8, Math.hypot(_selfy, _yy));
        dest.putDouble(destOffset + 16, Math.hypot(_selfz, _yz));
        return dest;
    }

    public static java.nio.ByteBuffer inverse_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.inverse_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer inverse_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, 1.0 / _selfx);
        dest.putDouble(destOffset + 8, 1.0 / _selfy);
        dest.putDouble(destOffset + 16, 1.0 / _selfz);
        return dest;
    }

    public static java.nio.ByteBuffer inverseSqrt_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.inverseSqrt_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer inverseSqrt_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, 1.0 / java.lang.Math.sqrt(_selfx));
        dest.putDouble(destOffset + 8, 1.0 / java.lang.Math.sqrt(_selfy));
        dest.putDouble(destOffset + 16, 1.0 / java.lang.Math.sqrt(_selfz));
        return dest;
    }

    public static double length_unsafe(java.nio.ByteBuffer src, int srcOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        return Double3OpsKernelsAddress.length_unsafe(_srcBase);
    }

    public static double length_api(java.nio.ByteBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            return java.lang.Math.sqrt(java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            return java.lang.Math.sqrt(_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy));
        }
    }

    public static double lengthSquared_unsafe(java.nio.ByteBuffer src, int srcOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        return Double3OpsKernelsAddress.lengthSquared_unsafe(_srcBase);
    }

    public static double lengthSquared_api(java.nio.ByteBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            return java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            return _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
        }
    }

    public static java.nio.ByteBuffer log_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.log_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer log_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.log(_selfx));
        dest.putDouble(destOffset + 8, Math.log(_selfy));
        dest.putDouble(destOffset + 16, Math.log(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer log10_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.log10_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer log10_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.log10(_selfx));
        dest.putDouble(destOffset + 8, Math.log10(_selfy));
        dest.putDouble(destOffset + 16, Math.log10(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer log1p_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.log1p_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer log1p_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.log1p(_selfx));
        dest.putDouble(destOffset + 8, Math.log1p(_selfy));
        dest.putDouble(destOffset + 16, Math.log1p(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer log2_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.log2_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer log2_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.log2(_selfx));
        dest.putDouble(destOffset + 8, Math.log2(_selfy));
        dest.putDouble(destOffset + 16, Math.log2(_selfz));
        return dest;
    }

    public static double manhattanDistance_unsafe(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        return Double3OpsKernelsAddress.manhattanDistance_unsafe(_srcBase, otherX, otherY, otherZ);
    }

    public static double manhattanDistance_api(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        return java.lang.Math.abs(src.getDouble(srcOffset) - otherX) + java.lang.Math.abs(src.getDouble(srcOffset + 8) - otherY) + java.lang.Math.abs(src.getDouble(srcOffset + 16) - otherZ);
    }

    public static double manhattanDistance_unsafe(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        return Double3OpsKernelsAddress.manhattanDistance_unsafe(_srcBase, _otherBase);
    }

    public static double manhattanDistance_api(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        return java.lang.Math.abs(src.getDouble(srcOffset) - other.getDouble(otherOffset)) + java.lang.Math.abs(src.getDouble(srcOffset + 8) - other.getDouble(otherOffset + 8)) + java.lang.Math.abs(src.getDouble(srcOffset + 16) - other.getDouble(otherOffset + 16));
    }

    public static double manhattanLength_unsafe(java.nio.ByteBuffer src, int srcOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        return Double3OpsKernelsAddress.manhattanLength_unsafe(_srcBase);
    }

    public static double manhattanLength_api(java.nio.ByteBuffer src, int srcOffset) {
        return java.lang.Math.abs(src.getDouble(srcOffset)) + java.lang.Math.abs(src.getDouble(srcOffset + 8)) + java.lang.Math.abs(src.getDouble(srcOffset + 16));
    }

    public static java.nio.ByteBuffer max_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double scalar) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.max_unsafe(_destBase, _srcBase, scalar);
        return dest;
    }

    public static java.nio.ByteBuffer max_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double scalar) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.max(_selfx, scalar));
        dest.putDouble(destOffset + 8, Math.max(_selfy, scalar));
        dest.putDouble(destOffset + 16, Math.max(_selfz, scalar));
        return dest;
    }

    public static java.nio.ByteBuffer max_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.max_unsafe(_destBase, _srcBase, otherX, otherY, otherZ);
        return dest;
    }

    public static java.nio.ByteBuffer max_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.max(_selfx, otherX));
        dest.putDouble(destOffset + 8, Math.max(_selfy, otherY));
        dest.putDouble(destOffset + 16, Math.max(_selfz, otherZ));
        return dest;
    }

    public static java.nio.ByteBuffer max_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3OpsKernelsAddress.max_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.ByteBuffer max_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        dest.putDouble(destOffset, Math.max(_selfx, _otherx));
        dest.putDouble(destOffset + 8, Math.max(_selfy, _othery));
        dest.putDouble(destOffset + 16, Math.max(_selfz, _otherz));
        return dest;
    }

    public static java.nio.ByteBuffer min_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double scalar) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.min_unsafe(_destBase, _srcBase, scalar);
        return dest;
    }

    public static java.nio.ByteBuffer min_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double scalar) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.min(_selfx, scalar));
        dest.putDouble(destOffset + 8, Math.min(_selfy, scalar));
        dest.putDouble(destOffset + 16, Math.min(_selfz, scalar));
        return dest;
    }

    public static java.nio.ByteBuffer min_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.min_unsafe(_destBase, _srcBase, otherX, otherY, otherZ);
        return dest;
    }

    public static java.nio.ByteBuffer min_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.min(_selfx, otherX));
        dest.putDouble(destOffset + 8, Math.min(_selfy, otherY));
        dest.putDouble(destOffset + 16, Math.min(_selfz, otherZ));
        return dest;
    }

    public static java.nio.ByteBuffer min_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        Double3OpsKernelsAddress.min_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.nio.ByteBuffer min_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        dest.putDouble(destOffset, Math.min(_selfx, _otherx));
        dest.putDouble(destOffset + 8, Math.min(_selfy, _othery));
        dest.putDouble(destOffset + 16, Math.min(_selfz, _otherz));
        return dest;
    }

    public static java.nio.ByteBuffer mod_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double y) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.mod_unsafe(_destBase, _srcBase, y);
        return dest;
    }

    public static java.nio.ByteBuffer mod_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double y) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, flooredMod(_selfx, y));
        dest.putDouble(destOffset + 8, flooredMod(_selfy, y));
        dest.putDouble(destOffset + 16, flooredMod(_selfz, y));
        return dest;
    }

    public static java.nio.ByteBuffer mod_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double yX, double yY, double yZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.mod_unsafe(_destBase, _srcBase, yX, yY, yZ);
        return dest;
    }

    public static java.nio.ByteBuffer mod_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double yX, double yY, double yZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, flooredMod(_selfx, yX));
        dest.putDouble(destOffset + 8, flooredMod(_selfy, yY));
        dest.putDouble(destOffset + 16, flooredMod(_selfz, yZ));
        return dest;
    }

    public static java.nio.ByteBuffer mod_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer y, int yOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _yBase = UnsafeOpsHolder.U.getLong(y, UnsafeCopy.BB_ADDRESS_OFFSET) + yOffset;
        Double3OpsKernelsAddress.mod_unsafe(_destBase, _srcBase, _yBase);
        return dest;
    }

    public static java.nio.ByteBuffer mod_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer y, int yOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _yx = y.getDouble(yOffset);
        double _yy = y.getDouble(yOffset + 8);
        double _yz = y.getDouble(yOffset + 16);
        dest.putDouble(destOffset, flooredMod(_selfx, _yx));
        dest.putDouble(destOffset + 8, flooredMod(_selfy, _yy));
        dest.putDouble(destOffset + 16, flooredMod(_selfz, _yz));
        return dest;
    }

    public static java.nio.ByteBuffer nextDown_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.nextDown_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer nextDown_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.nextDown(_selfx));
        dest.putDouble(destOffset + 8, Math.nextDown(_selfy));
        dest.putDouble(destOffset + 16, Math.nextDown(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer nextUp_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.nextUp_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer nextUp_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.nextUp(_selfx));
        dest.putDouble(destOffset + 8, Math.nextUp(_selfy));
        dest.putDouble(destOffset + 16, Math.nextUp(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer normalize_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.normalize_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer normalize_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t2 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
            double _t3 = 1.0 / java.lang.Math.sqrt(_t2);
            if (_t2 != 0.0) {
                dest.putDouble(destOffset, _selfx * _t3);
                dest.putDouble(destOffset + 8, _selfy * _t3);
                dest.putDouble(destOffset + 16, _selfz * _t3);
            } else {
                dest.putDouble(destOffset, 0.0);
                dest.putDouble(destOffset + 8, 0.0);
                dest.putDouble(destOffset + 16, 0.0);
            }
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t2 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
            double _t3 = 1.0 / java.lang.Math.sqrt(_t2);
            if (_t2 != 0.0) {
                dest.putDouble(destOffset, _selfx * _t3);
                dest.putDouble(destOffset + 8, _selfy * _t3);
                dest.putDouble(destOffset + 16, _selfz * _t3);
            } else {
                dest.putDouble(destOffset, 0.0);
                dest.putDouble(destOffset + 8, 0.0);
                dest.putDouble(destOffset + 16, 0.0);
            }
            return dest;
        }
    }

    public static java.nio.ByteBuffer normalizeMul_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double length) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.normalizeMul_unsafe(_destBase, _srcBase, length);
        return dest;
    }

    public static java.nio.ByteBuffer normalizeMul_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double length) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t2 = java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
            double _t4 = length / java.lang.Math.sqrt(_t2);
            if (_t2 != 0.0) {
                dest.putDouble(destOffset, _selfx * _t4);
                dest.putDouble(destOffset + 8, _selfy * _t4);
                dest.putDouble(destOffset + 16, _selfz * _t4);
            } else {
                dest.putDouble(destOffset, 0.0);
                dest.putDouble(destOffset + 8, 0.0);
                dest.putDouble(destOffset + 16, 0.0);
            }
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t2 = _selfz * _selfz + (_selfx * _selfx + _selfy * _selfy);
            double _t4 = length / java.lang.Math.sqrt(_t2);
            if (_t2 != 0.0) {
                dest.putDouble(destOffset, _selfx * _t4);
                dest.putDouble(destOffset + 8, _selfy * _t4);
                dest.putDouble(destOffset + 16, _selfz * _t4);
            } else {
                dest.putDouble(destOffset, 0.0);
                dest.putDouble(destOffset + 8, 0.0);
                dest.putDouble(destOffset + 16, 0.0);
            }
            return dest;
        }
    }

    public static double orientedAngle_unsafe(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double normalX, double normalY, double normalZ) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        return Double3OpsKernelsAddress.orientedAngle_unsafe(_srcBase, otherX, otherY, otherZ, normalX, normalY, normalZ);
    }

    public static double orientedAngle_api(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double normalX, double normalY, double normalZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return orientedAngle_api_mulAdd(src, srcOffset, otherX, otherY, otherZ, normalX, normalY, normalZ);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t3 = -(otherX * _selfy);
        double _t4 = -(otherZ * _selfx);
        double _t5 = -(otherY * _selfz);
        double _t12 = java.lang.Math.fma(otherY, _selfx, _t3) - java.lang.Math.fma(otherX, _selfy, _t3);
        double _t13 = java.lang.Math.fma(otherX, _selfz, _t4) - java.lang.Math.fma(otherZ, _selfx, _t4);
        double _t14 = java.lang.Math.fma(otherZ, _selfy, _t5) - java.lang.Math.fma(otherY, _selfz, _t5);
        double _ct0 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return Double3OpsKernelsByteBuffer.orientedAngle_degenerate(src, srcOffset, otherX, otherY, otherZ, normalX, normalY, normalZ);
        double _ct1 = java.lang.Math.fma(normalZ, _t12, java.lang.Math.fma(normalX, _t14, normalY * _t13));
        if (!(java.lang.Math.abs(_ct1) > 2.2250738585072014E-308 && java.lang.Math.abs(_ct1) < Double.POSITIVE_INFINITY)) return Double3OpsKernelsByteBuffer.orientedAngle_degenerate(src, srcOffset, otherX, otherY, otherZ, normalX, normalY, normalZ);
        return Math.copySign(Math.atan2(java.lang.Math.sqrt(_ct0), java.lang.Math.fma(otherZ, _selfz, java.lang.Math.fma(otherX, _selfx, otherY * _selfy))), _ct1);
    }

    /** {@code orientedAngle_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double orientedAngle_api_mulAdd(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double normalX, double normalY, double normalZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t12 = otherY * _selfx - otherX * _selfy;
        double _t13 = otherX * _selfz - otherZ * _selfx;
        double _t14 = otherZ * _selfy - otherY * _selfz;
        double _ct0 = _t12 * _t12 + (_t13 * _t13 + _t14 * _t14);
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return Double3OpsKernelsByteBuffer.orientedAngle_degenerate(src, srcOffset, otherX, otherY, otherZ, normalX, normalY, normalZ);
        double _ct1 = normalZ * _t12 + (normalX * _t14 + normalY * _t13);
        if (!(java.lang.Math.abs(_ct1) > 2.2250738585072014E-308 && java.lang.Math.abs(_ct1) < Double.POSITIVE_INFINITY)) return Double3OpsKernelsByteBuffer.orientedAngle_degenerate(src, srcOffset, otherX, otherY, otherZ, normalX, normalY, normalZ);
        return Math.copySign(Math.atan2(java.lang.Math.sqrt(_ct0), otherZ * _selfz + (otherX * _selfx + otherY * _selfy)), _ct1);
    }

    public static double orientedAngle_degenerate(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double normalX, double normalY, double normalZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3OpsKernelsByteBuffer.orientedAngle_degenerate_unsafe(src, srcOffset, otherX, otherY, otherZ, normalX, normalY, normalZ);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return orientedAngle_degenerate_api_fma(src, srcOffset, otherX, otherY, otherZ, normalX, normalY, normalZ);
        return orientedAngle_degenerate_api_mulAdd(src, srcOffset, otherX, otherY, otherZ, normalX, normalY, normalZ);
    }

    public static double orientedAngle_degenerate_unsafe(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double normalX, double normalY, double normalZ) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        return Double3OpsKernelsAddress.orientedAngle_degenerate_unsafe(_srcBase, otherX, otherY, otherZ, normalX, normalY, normalZ);
    }

    public static double orientedAngle_degenerate_api(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double normalX, double normalY, double normalZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return orientedAngle_degenerate_api_fma(src, srcOffset, otherX, otherY, otherZ, normalX, normalY, normalZ);
        return orientedAngle_degenerate_api_mulAdd(src, srcOffset, otherX, otherY, otherZ, normalX, normalY, normalZ);
    }

    /** {@code orientedAngle_degenerate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double orientedAngle_degenerate_api_fma(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double normalX, double normalY, double normalZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = unitScale(normalX, normalY, normalZ);
        double _t1 = unitScale(otherX, otherY, otherZ);
        double _t2 = unitScale(_selfx, _selfy, _selfz);
        double _t13 = otherY * _t1;
        double _t14 = _selfx * _t2;
        double _t15 = otherX * _t1;
        double _t16 = _selfy * _t2;
        double _t17 = otherZ * _t1;
        double _t18 = _selfz * _t2;
        double _t25 = -(_t15 * _t16);
        double _t26 = -(_t13 * _t18);
        double _t27 = -(_t17 * _t14);
        double _t36 = java.lang.Math.fma(_t13, _t14, _t25) - java.lang.Math.fma(_t15, _t16, _t25);
        double _t37 = java.lang.Math.fma(_t17, _t16, _t26) - java.lang.Math.fma(_t13, _t18, _t26);
        double _t38 = java.lang.Math.fma(_t15, _t18, _t27) - java.lang.Math.fma(_t17, _t14, _t27);
        double _t39 = unitScale(_t37, _t38, _t36);
        double _t45 = _t36 * _t39;
        double _t46 = _t37 * _t39;
        double _t47 = _t38 * _t39;
        return orientedAngle_degenerate_api_fma_sba2b4520_1(normalX, normalY, normalZ, _t13, _t14, _t15, _t16, _t17, _t18, _t39, _t45, _t46, _t47, java.lang.Math.fma(normalZ * _t0, _t45, java.lang.Math.fma(normalX * _t0, _t46, normalY * _t0 * _t47)));
    }

    /** Piece 2 of {@code orientedAngle_degenerate_api_fma}, split to fit the inline budget; reached only through it. */
    private static double orientedAngle_degenerate_api_fma_sba2b4520_1(double normalX, double normalY, double normalZ, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t39, double _t45, double _t46, double _t47, double _t51) {
        double _t55 = Math.atan2(java.lang.Math.sqrt(java.lang.Math.fma(_t45, _t45, java.lang.Math.fma(_t47, _t47, _t46 * _t46))), java.lang.Math.fma(_t17, _t18, java.lang.Math.fma(_t15, _t14, _t13 * _t16)) * _t39);
        return (_t51 != 0.0 ? _t51 : java.lang.Math.fma(normalZ, _t45, java.lang.Math.fma(normalX, _t46, normalY * _t47))) < 0.0 ? -_t55 : _t55;
    }

    /** {@code orientedAngle_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double orientedAngle_degenerate_api_mulAdd(java.nio.ByteBuffer src, int srcOffset, double otherX, double otherY, double otherZ, double normalX, double normalY, double normalZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = unitScale(normalX, normalY, normalZ);
        double _t1 = unitScale(otherX, otherY, otherZ);
        double _t2 = unitScale(_selfx, _selfy, _selfz);
        double _t13 = otherY * _t1;
        double _t14 = _selfx * _t2;
        double _t15 = otherX * _t1;
        double _t16 = _selfy * _t2;
        double _t17 = otherZ * _t1;
        double _t18 = _selfz * _t2;
        double _t36 = _t13 * _t14 - _t15 * _t16;
        double _t37 = _t17 * _t16 - _t13 * _t18;
        double _t38 = _t15 * _t18 - _t17 * _t14;
        double _t39 = unitScale(_t37, _t38, _t36);
        double _t45 = _t36 * _t39;
        double _t46 = _t37 * _t39;
        double _t47 = _t38 * _t39;
        double _t51 = normalZ * _t0 * _t45 + (normalX * _t0 * _t46 + normalY * _t0 * _t47);
        double _t55 = Math.atan2(java.lang.Math.sqrt(_t45 * _t45 + (_t47 * _t47 + _t46 * _t46)), (_t17 * _t18 + (_t15 * _t14 + _t13 * _t16)) * _t39);
        return (_t51 != 0.0 ? _t51 : normalZ * _t45 + (normalX * _t46 + normalY * _t47)) < 0.0 ? -_t55 : _t55;
    }

    public static double orientedAngle_unsafe(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, java.nio.ByteBuffer normal, int normalOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        long _normalBase = UnsafeOpsHolder.U.getLong(normal, UnsafeCopy.BB_ADDRESS_OFFSET) + normalOffset;
        return Double3OpsKernelsAddress.orientedAngle_unsafe(_srcBase, _otherBase, _normalBase);
    }

    public static double orientedAngle_api(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, java.nio.ByteBuffer normal, int normalOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return orientedAngle_api_fma(src, srcOffset, other, otherOffset, normal, normalOffset);
        return orientedAngle_api_mulAdd(src, srcOffset, other, otherOffset, normal, normalOffset);
    }

    /** {@code orientedAngle_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double orientedAngle_api_fma(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, java.nio.ByteBuffer normal, int normalOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        double _normalx = normal.getDouble(normalOffset);
        double _normaly = normal.getDouble(normalOffset + 8);
        double _normalz = normal.getDouble(normalOffset + 16);
        double _t3 = -(_otherx * _selfy);
        double _t4 = -(_otherz * _selfx);
        double _t5 = -(_othery * _selfz);
        double _t12 = java.lang.Math.fma(_othery, _selfx, _t3) - java.lang.Math.fma(_otherx, _selfy, _t3);
        double _t13 = java.lang.Math.fma(_otherx, _selfz, _t4) - java.lang.Math.fma(_otherz, _selfx, _t4);
        double _t14 = java.lang.Math.fma(_otherz, _selfy, _t5) - java.lang.Math.fma(_othery, _selfz, _t5);
        double _ct0 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return Double3OpsKernelsByteBuffer.orientedAngle_degenerate(src, srcOffset, other, otherOffset, normal, normalOffset);
        return orientedAngle_api_fma_s4aa96d2e_1(src, srcOffset, other, otherOffset, normal, normalOffset, _selfx, _selfy, _selfz, _otherx, _othery, _otherz, _ct0, java.lang.Math.fma(_normalz, _t12, java.lang.Math.fma(_normalx, _t14, _normaly * _t13)));
    }

    /** Piece 2 of {@code orientedAngle_api_fma}, split to fit the inline budget; reached only through it. */
    private static double orientedAngle_api_fma_s4aa96d2e_1(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, java.nio.ByteBuffer normal, int normalOffset, double _selfx, double _selfy, double _selfz, double _otherx, double _othery, double _otherz, double _ct0, double _ct1) {
        if (!(java.lang.Math.abs(_ct1) > 2.2250738585072014E-308 && java.lang.Math.abs(_ct1) < Double.POSITIVE_INFINITY)) return Double3OpsKernelsByteBuffer.orientedAngle_degenerate(src, srcOffset, other, otherOffset, normal, normalOffset);
        return Math.copySign(Math.atan2(java.lang.Math.sqrt(_ct0), java.lang.Math.fma(_otherz, _selfz, java.lang.Math.fma(_otherx, _selfx, _othery * _selfy))), _ct1);
    }

    /** {@code orientedAngle_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double orientedAngle_api_mulAdd(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, java.nio.ByteBuffer normal, int normalOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        double _normalx = normal.getDouble(normalOffset);
        double _normaly = normal.getDouble(normalOffset + 8);
        double _normalz = normal.getDouble(normalOffset + 16);
        double _t12 = _othery * _selfx - _otherx * _selfy;
        double _t13 = _otherx * _selfz - _otherz * _selfx;
        double _t14 = _otherz * _selfy - _othery * _selfz;
        double _ct0 = _t12 * _t12 + (_t13 * _t13 + _t14 * _t14);
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return Double3OpsKernelsByteBuffer.orientedAngle_degenerate(src, srcOffset, other, otherOffset, normal, normalOffset);
        double _ct1 = _normalz * _t12 + (_normalx * _t14 + _normaly * _t13);
        if (!(java.lang.Math.abs(_ct1) > 2.2250738585072014E-308 && java.lang.Math.abs(_ct1) < Double.POSITIVE_INFINITY)) return Double3OpsKernelsByteBuffer.orientedAngle_degenerate(src, srcOffset, other, otherOffset, normal, normalOffset);
        return Math.copySign(Math.atan2(java.lang.Math.sqrt(_ct0), _otherz * _selfz + (_otherx * _selfx + _othery * _selfy)), _ct1);
    }

    public static double orientedAngle_degenerate(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, java.nio.ByteBuffer normal, int normalOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder() && normal.isDirect() && normal.order() == java.nio.ByteOrder.nativeOrder()) return Double3OpsKernelsByteBuffer.orientedAngle_degenerate_unsafe(src, srcOffset, other, otherOffset, normal, normalOffset);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return orientedAngle_degenerate_api_fma(src, srcOffset, other, otherOffset, normal, normalOffset);
        return orientedAngle_degenerate_api_mulAdd(src, srcOffset, other, otherOffset, normal, normalOffset);
    }

    public static double orientedAngle_degenerate_unsafe(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, java.nio.ByteBuffer normal, int normalOffset) {
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _otherBase = UnsafeOpsHolder.U.getLong(other, UnsafeCopy.BB_ADDRESS_OFFSET) + otherOffset;
        long _normalBase = UnsafeOpsHolder.U.getLong(normal, UnsafeCopy.BB_ADDRESS_OFFSET) + normalOffset;
        return Double3OpsKernelsAddress.orientedAngle_degenerate_unsafe(_srcBase, _otherBase, _normalBase);
    }

    public static double orientedAngle_degenerate_api(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, java.nio.ByteBuffer normal, int normalOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return orientedAngle_degenerate_api_fma(src, srcOffset, other, otherOffset, normal, normalOffset);
        return orientedAngle_degenerate_api_mulAdd(src, srcOffset, other, otherOffset, normal, normalOffset);
    }

    /** {@code orientedAngle_degenerate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double orientedAngle_degenerate_api_fma(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, java.nio.ByteBuffer normal, int normalOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        double _normalx = normal.getDouble(normalOffset);
        double _normaly = normal.getDouble(normalOffset + 8);
        double _normalz = normal.getDouble(normalOffset + 16);
        double _t1 = unitScale(_otherx, _othery, _otherz);
        double _t2 = unitScale(_selfx, _selfy, _selfz);
        double _t13 = _othery * _t1;
        double _t14 = _selfx * _t2;
        double _t15 = _otherx * _t1;
        double _t16 = _selfy * _t2;
        double _t17 = _otherz * _t1;
        double _t18 = _selfz * _t2;
        double _t25 = -(_t15 * _t16);
        double _t26 = -(_t13 * _t18);
        double _t27 = -(_t17 * _t14);
        double _t36 = java.lang.Math.fma(_t13, _t14, _t25) - java.lang.Math.fma(_t15, _t16, _t25);
        double _t37 = java.lang.Math.fma(_t17, _t16, _t26) - java.lang.Math.fma(_t13, _t18, _t26);
        double _t38 = java.lang.Math.fma(_t15, _t18, _t27) - java.lang.Math.fma(_t17, _t14, _t27);
        double _t39 = unitScale(_t37, _t38, _t36);
        return orientedAngle_degenerate_api_fma_se2090c5_1(_normalx, _normaly, _normalz, unitScale(_normalx, _normaly, _normalz), _t13, _t14, _t15, _t16, _t17, _t18, _t39, _t36 * _t39, _t37 * _t39, _t38 * _t39);
    }

    /** Piece 2 of {@code orientedAngle_degenerate_api_fma}, split to fit the inline budget; reached only through it. */
    private static double orientedAngle_degenerate_api_fma_se2090c5_1(double _normalx, double _normaly, double _normalz, double _t0, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t39, double _t45, double _t46, double _t47) {
        double _t51 = java.lang.Math.fma(_normalz * _t0, _t45, java.lang.Math.fma(_normalx * _t0, _t46, _normaly * _t0 * _t47));
        double _t55 = Math.atan2(java.lang.Math.sqrt(java.lang.Math.fma(_t45, _t45, java.lang.Math.fma(_t47, _t47, _t46 * _t46))), java.lang.Math.fma(_t17, _t18, java.lang.Math.fma(_t15, _t14, _t13 * _t16)) * _t39);
        return (_t51 != 0.0 ? _t51 : java.lang.Math.fma(_normalz, _t45, java.lang.Math.fma(_normalx, _t46, _normaly * _t47))) < 0.0 ? -_t55 : _t55;
    }

    /** {@code orientedAngle_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double orientedAngle_degenerate_api_mulAdd(java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, java.nio.ByteBuffer normal, int normalOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _otherx = other.getDouble(otherOffset);
        double _othery = other.getDouble(otherOffset + 8);
        double _otherz = other.getDouble(otherOffset + 16);
        double _normalx = normal.getDouble(normalOffset);
        double _normaly = normal.getDouble(normalOffset + 8);
        double _normalz = normal.getDouble(normalOffset + 16);
        double _t0 = unitScale(_normalx, _normaly, _normalz);
        double _t1 = unitScale(_otherx, _othery, _otherz);
        double _t2 = unitScale(_selfx, _selfy, _selfz);
        double _t13 = _othery * _t1;
        double _t14 = _selfx * _t2;
        double _t15 = _otherx * _t1;
        double _t16 = _selfy * _t2;
        double _t17 = _otherz * _t1;
        double _t18 = _selfz * _t2;
        double _t36 = _t13 * _t14 - _t15 * _t16;
        double _t37 = _t17 * _t16 - _t13 * _t18;
        double _t38 = _t15 * _t18 - _t17 * _t14;
        double _t39 = unitScale(_t37, _t38, _t36);
        double _t45 = _t36 * _t39;
        double _t46 = _t37 * _t39;
        double _t47 = _t38 * _t39;
        return orientedAngle_degenerate_api_mulAdd_s533a14b8_1(_normalx, _normaly, _normalz, _t13, _t14, _t15, _t16, _t17, _t18, _t39, _t45, _t46, _t47, _normalz * _t0 * _t45 + (_normalx * _t0 * _t46 + _normaly * _t0 * _t47));
    }

    /** Piece 2 of {@code orientedAngle_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static double orientedAngle_degenerate_api_mulAdd_s533a14b8_1(double _normalx, double _normaly, double _normalz, double _t13, double _t14, double _t15, double _t16, double _t17, double _t18, double _t39, double _t45, double _t46, double _t47, double _t51) {
        double _t55 = Math.atan2(java.lang.Math.sqrt(_t45 * _t45 + (_t47 * _t47 + _t46 * _t46)), (_t17 * _t18 + (_t15 * _t14 + _t13 * _t16)) * _t39);
        return (_t51 != 0.0 ? _t51 : _normalz * _t45 + (_normalx * _t46 + _normaly * _t47)) < 0.0 ? -_t55 : _t55;
    }

    public static java.nio.ByteBuffer outerProduct_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double rowX, double rowY, double rowZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.outerProduct_unsafe(_destBase, _srcBase, rowX, rowY, rowZ);
        return dest;
    }

    public static java.nio.ByteBuffer outerProduct_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double rowX, double rowY, double rowZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, rowX * _selfx);
        dest.putDouble(destOffset + 8, rowX * _selfy);
        dest.putDouble(destOffset + 16, rowX * _selfz);
        dest.putDouble(destOffset + 24, rowY * _selfx);
        dest.putDouble(destOffset + 32, rowY * _selfy);
        dest.putDouble(destOffset + 40, rowY * _selfz);
        dest.putDouble(destOffset + 48, rowZ * _selfx);
        dest.putDouble(destOffset + 56, rowZ * _selfy);
        dest.putDouble(destOffset + 64, rowZ * _selfz);
        return dest;
    }

    public static java.nio.ByteBuffer outerProduct_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer row, int rowOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _rowBase = UnsafeOpsHolder.U.getLong(row, UnsafeCopy.BB_ADDRESS_OFFSET) + rowOffset;
        Double3OpsKernelsAddress.outerProduct_unsafe(_destBase, _srcBase, _rowBase);
        return dest;
    }

    public static java.nio.ByteBuffer outerProduct_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer row, int rowOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _rowx = row.getDouble(rowOffset);
        double _rowy = row.getDouble(rowOffset + 8);
        double _rowz = row.getDouble(rowOffset + 16);
        dest.putDouble(destOffset, _rowx * _selfx);
        dest.putDouble(destOffset + 8, _rowx * _selfy);
        dest.putDouble(destOffset + 16, _rowx * _selfz);
        dest.putDouble(destOffset + 24, _rowy * _selfx);
        dest.putDouble(destOffset + 32, _rowy * _selfy);
        dest.putDouble(destOffset + 40, _rowy * _selfz);
        dest.putDouble(destOffset + 48, _rowz * _selfx);
        dest.putDouble(destOffset + 56, _rowz * _selfy);
        dest.putDouble(destOffset + 64, _rowz * _selfz);
        return dest;
    }

    public static java.nio.ByteBuffer perpendicular_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.perpendicular_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer perpendicular_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        if (java.lang.Math.abs(_selfz) < java.lang.Math.abs(_selfx)) {
            dest.putDouble(destOffset, _selfy);
            dest.putDouble(destOffset + 8, -_selfx);
            dest.putDouble(destOffset + 16, 0.0);
        } else {
            dest.putDouble(destOffset, 0.0);
            dest.putDouble(destOffset + 8, _selfz);
            dest.putDouble(destOffset + 16, -_selfy);
        }
        return dest;
    }

    public static java.nio.ByteBuffer pow_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double exponent) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.pow_unsafe(_destBase, _srcBase, exponent);
        return dest;
    }

    public static java.nio.ByteBuffer pow_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double exponent) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.pow(_selfx, exponent));
        dest.putDouble(destOffset + 8, Math.pow(_selfy, exponent));
        dest.putDouble(destOffset + 16, Math.pow(_selfz, exponent));
        return dest;
    }

    public static java.nio.ByteBuffer pow_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double exponentX, double exponentY, double exponentZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.pow_unsafe(_destBase, _srcBase, exponentX, exponentY, exponentZ);
        return dest;
    }

    public static java.nio.ByteBuffer pow_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double exponentX, double exponentY, double exponentZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.pow(_selfx, exponentX));
        dest.putDouble(destOffset + 8, Math.pow(_selfy, exponentY));
        dest.putDouble(destOffset + 16, Math.pow(_selfz, exponentZ));
        return dest;
    }

    public static java.nio.ByteBuffer pow_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer exponent, int exponentOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _exponentBase = UnsafeOpsHolder.U.getLong(exponent, UnsafeCopy.BB_ADDRESS_OFFSET) + exponentOffset;
        Double3OpsKernelsAddress.pow_unsafe(_destBase, _srcBase, _exponentBase);
        return dest;
    }

    public static java.nio.ByteBuffer pow_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer exponent, int exponentOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _exponentx = exponent.getDouble(exponentOffset);
        double _exponenty = exponent.getDouble(exponentOffset + 8);
        double _exponentz = exponent.getDouble(exponentOffset + 16);
        dest.putDouble(destOffset, Math.pow(_selfx, _exponentx));
        dest.putDouble(destOffset + 8, Math.pow(_selfy, _exponenty));
        dest.putDouble(destOffset + 16, Math.pow(_selfz, _exponentz));
        return dest;
    }

    public static java.nio.ByteBuffer project_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double ontoX, double ontoY, double ontoZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.project_unsafe(_destBase, _srcBase, ontoX, ontoY, ontoZ);
        return dest;
    }

    public static java.nio.ByteBuffer project_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double ontoX, double ontoY, double ontoZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _t7 = java.lang.Math.fma(ontoZ, src.getDouble(srcOffset + 16), java.lang.Math.fma(ontoX, src.getDouble(srcOffset), ontoY * src.getDouble(srcOffset + 8))) / java.lang.Math.fma(ontoZ, ontoZ, java.lang.Math.fma(ontoX, ontoX, ontoY * ontoY));
            dest.putDouble(destOffset, ontoX * _t7);
            dest.putDouble(destOffset + 8, ontoY * _t7);
            dest.putDouble(destOffset + 16, ontoZ * _t7);
            return dest;
        } else {
            double _t7 = (ontoZ * src.getDouble(srcOffset + 16) + (ontoX * src.getDouble(srcOffset) + ontoY * src.getDouble(srcOffset + 8))) / (ontoZ * ontoZ + (ontoX * ontoX + ontoY * ontoY));
            dest.putDouble(destOffset, ontoX * _t7);
            dest.putDouble(destOffset + 8, ontoY * _t7);
            dest.putDouble(destOffset + 16, ontoZ * _t7);
            return dest;
        }
    }

    public static java.nio.ByteBuffer project_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer onto, int ontoOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _ontoBase = UnsafeOpsHolder.U.getLong(onto, UnsafeCopy.BB_ADDRESS_OFFSET) + ontoOffset;
        Double3OpsKernelsAddress.project_unsafe(_destBase, _srcBase, _ontoBase);
        return dest;
    }

    public static java.nio.ByteBuffer project_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer onto, int ontoOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _ontox = onto.getDouble(ontoOffset);
            double _ontoy = onto.getDouble(ontoOffset + 8);
            double _ontoz = onto.getDouble(ontoOffset + 16);
            double _t7 = java.lang.Math.fma(_ontoz, src.getDouble(srcOffset + 16), java.lang.Math.fma(_ontox, src.getDouble(srcOffset), _ontoy * src.getDouble(srcOffset + 8))) / java.lang.Math.fma(_ontoz, _ontoz, java.lang.Math.fma(_ontox, _ontox, _ontoy * _ontoy));
            dest.putDouble(destOffset, _ontox * _t7);
            dest.putDouble(destOffset + 8, _ontoy * _t7);
            dest.putDouble(destOffset + 16, _ontoz * _t7);
            return dest;
        } else {
            double _ontox = onto.getDouble(ontoOffset);
            double _ontoy = onto.getDouble(ontoOffset + 8);
            double _ontoz = onto.getDouble(ontoOffset + 16);
            double _t7 = (_ontoz * src.getDouble(srcOffset + 16) + (_ontox * src.getDouble(srcOffset) + _ontoy * src.getDouble(srcOffset + 8))) / (_ontoz * _ontoz + (_ontox * _ontox + _ontoy * _ontoy));
            dest.putDouble(destOffset, _ontox * _t7);
            dest.putDouble(destOffset + 8, _ontoy * _t7);
            dest.putDouble(destOffset + 16, _ontoz * _t7);
            return dest;
        }
    }

    public static java.nio.ByteBuffer projectOnPlane_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double normalX, double normalY, double normalZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.projectOnPlane_unsafe(_destBase, _srcBase, normalX, normalY, normalZ);
        return dest;
    }

    public static java.nio.ByteBuffer projectOnPlane_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double normalX, double normalY, double normalZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t2 = java.lang.Math.fma(normalZ, _selfz, java.lang.Math.fma(normalX, _selfx, normalY * _selfy));
            dest.putDouble(destOffset, java.lang.Math.fma(-normalX, _t2, _selfx));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(-normalY, _t2, _selfy));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(-normalZ, _t2, _selfz));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t2 = normalZ * _selfz + (normalX * _selfx + normalY * _selfy);
            dest.putDouble(destOffset, _selfx - normalX * _t2);
            dest.putDouble(destOffset + 8, _selfy - normalY * _t2);
            dest.putDouble(destOffset + 16, _selfz - normalZ * _t2);
            return dest;
        }
    }

    public static java.nio.ByteBuffer projectOnPlane_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer normal, int normalOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _normalBase = UnsafeOpsHolder.U.getLong(normal, UnsafeCopy.BB_ADDRESS_OFFSET) + normalOffset;
        Double3OpsKernelsAddress.projectOnPlane_unsafe(_destBase, _srcBase, _normalBase);
        return dest;
    }

    public static java.nio.ByteBuffer projectOnPlane_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer normal, int normalOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _normalx = normal.getDouble(normalOffset);
            double _normaly = normal.getDouble(normalOffset + 8);
            double _normalz = normal.getDouble(normalOffset + 16);
            double _t2 = java.lang.Math.fma(_normalz, _selfz, java.lang.Math.fma(_normalx, _selfx, _normaly * _selfy));
            dest.putDouble(destOffset, java.lang.Math.fma(-_normalx, _t2, _selfx));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(-_normaly, _t2, _selfy));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(-_normalz, _t2, _selfz));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _normalx = normal.getDouble(normalOffset);
            double _normaly = normal.getDouble(normalOffset + 8);
            double _normalz = normal.getDouble(normalOffset + 16);
            double _t2 = _normalz * _selfz + (_normalx * _selfx + _normaly * _selfy);
            dest.putDouble(destOffset, _selfx - _normalx * _t2);
            dest.putDouble(destOffset + 8, _selfy - _normaly * _t2);
            dest.putDouble(destOffset + 16, _selfz - _normalz * _t2);
            return dest;
        }
    }

    public static java.nio.ByteBuffer radians_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.radians_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer radians_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.toRadians(_selfx));
        dest.putDouble(destOffset + 8, Math.toRadians(_selfy));
        dest.putDouble(destOffset + 16, Math.toRadians(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer reflect_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double normalX, double normalY, double normalZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.reflect_unsafe(_destBase, _srcBase, normalX, normalY, normalZ);
        return dest;
    }

    public static java.nio.ByteBuffer reflect_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double normalX, double normalY, double normalZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t3 = 2.0 * java.lang.Math.fma(normalZ, _selfz, java.lang.Math.fma(normalX, _selfx, normalY * _selfy));
            dest.putDouble(destOffset, java.lang.Math.fma(-normalX, _t3, _selfx));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(-normalY, _t3, _selfy));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(-normalZ, _t3, _selfz));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t3 = 2.0 * (normalZ * _selfz + (normalX * _selfx + normalY * _selfy));
            dest.putDouble(destOffset, _selfx - normalX * _t3);
            dest.putDouble(destOffset + 8, _selfy - normalY * _t3);
            dest.putDouble(destOffset + 16, _selfz - normalZ * _t3);
            return dest;
        }
    }

    public static java.nio.ByteBuffer reflect_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer normal, int normalOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _normalBase = UnsafeOpsHolder.U.getLong(normal, UnsafeCopy.BB_ADDRESS_OFFSET) + normalOffset;
        Double3OpsKernelsAddress.reflect_unsafe(_destBase, _srcBase, _normalBase);
        return dest;
    }

    public static java.nio.ByteBuffer reflect_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer normal, int normalOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _normalx = normal.getDouble(normalOffset);
            double _normaly = normal.getDouble(normalOffset + 8);
            double _normalz = normal.getDouble(normalOffset + 16);
            double _t3 = 2.0 * java.lang.Math.fma(_normalz, _selfz, java.lang.Math.fma(_normalx, _selfx, _normaly * _selfy));
            dest.putDouble(destOffset, java.lang.Math.fma(-_normalx, _t3, _selfx));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(-_normaly, _t3, _selfy));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(-_normalz, _t3, _selfz));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _normalx = normal.getDouble(normalOffset);
            double _normaly = normal.getDouble(normalOffset + 8);
            double _normalz = normal.getDouble(normalOffset + 16);
            double _t3 = 2.0 * (_normalz * _selfz + (_normalx * _selfx + _normaly * _selfy));
            dest.putDouble(destOffset, _selfx - _normalx * _t3);
            dest.putDouble(destOffset + 8, _selfy - _normaly * _t3);
            dest.putDouble(destOffset + 16, _selfz - _normalz * _t3);
            return dest;
        }
    }

    public static java.nio.ByteBuffer refract_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double normalX, double normalY, double normalZ, double eta) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.refract_unsafe(_destBase, _srcBase, normalX, normalY, normalZ, eta);
        return dest;
    }

    public static java.nio.ByteBuffer refract_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double normalX, double normalY, double normalZ, double eta) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return refract_api_mulAdd(dest, destOffset, src, srcOffset, normalX, normalY, normalZ, eta);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t3 = java.lang.Math.fma(normalZ, _selfz, java.lang.Math.fma(normalX, _selfx, normalY * _selfy));
        double _t6 = java.lang.Math.fma(java.lang.Math.fma(_t3, _t3, -1.0), eta * eta, 1.0);
        double _t8 = java.lang.Math.fma(eta, _t3, java.lang.Math.sqrt(_t6));
        if (_t6 >= 0.0) {
            dest.putDouble(destOffset, java.lang.Math.fma(eta, _selfx, -(normalX * _t8)));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(eta, _selfy, -(normalY * _t8)));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(eta, _selfz, -(normalZ * _t8)));
        } else {
            dest.putDouble(destOffset, 0.0);
            dest.putDouble(destOffset + 8, 0.0);
            dest.putDouble(destOffset + 16, 0.0);
        }
        return dest;
    }

    /** {@code refract_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer refract_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double normalX, double normalY, double normalZ, double eta) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t3 = normalZ * _selfz + (normalX * _selfx + normalY * _selfy);
        double _t6 = (_t3 * _t3 - 1.0) * (eta * eta) + 1.0;
        double _t8 = eta * _t3 + java.lang.Math.sqrt(_t6);
        if (_t6 >= 0.0) {
            dest.putDouble(destOffset, eta * _selfx - normalX * _t8);
            dest.putDouble(destOffset + 8, eta * _selfy - normalY * _t8);
            dest.putDouble(destOffset + 16, eta * _selfz - normalZ * _t8);
        } else {
            dest.putDouble(destOffset, 0.0);
            dest.putDouble(destOffset + 8, 0.0);
            dest.putDouble(destOffset + 16, 0.0);
        }
        return dest;
    }

    public static java.nio.ByteBuffer refract_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer normal, int normalOffset, double eta) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _normalBase = UnsafeOpsHolder.U.getLong(normal, UnsafeCopy.BB_ADDRESS_OFFSET) + normalOffset;
        Double3OpsKernelsAddress.refract_unsafe(_destBase, _srcBase, _normalBase, eta);
        return dest;
    }

    public static java.nio.ByteBuffer refract_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer normal, int normalOffset, double eta) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return refract_api_mulAdd(dest, destOffset, src, srcOffset, normal, normalOffset, eta);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _normalx = normal.getDouble(normalOffset);
        double _normaly = normal.getDouble(normalOffset + 8);
        double _normalz = normal.getDouble(normalOffset + 16);
        double _t3 = java.lang.Math.fma(_normalz, _selfz, java.lang.Math.fma(_normalx, _selfx, _normaly * _selfy));
        double _t6 = java.lang.Math.fma(java.lang.Math.fma(_t3, _t3, -1.0), eta * eta, 1.0);
        double _t8 = java.lang.Math.fma(eta, _t3, java.lang.Math.sqrt(_t6));
        if (_t6 >= 0.0) {
            dest.putDouble(destOffset, java.lang.Math.fma(eta, _selfx, -(_normalx * _t8)));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(eta, _selfy, -(_normaly * _t8)));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(eta, _selfz, -(_normalz * _t8)));
        } else {
            dest.putDouble(destOffset, 0.0);
            dest.putDouble(destOffset + 8, 0.0);
            dest.putDouble(destOffset + 16, 0.0);
        }
        return dest;
    }

    /** {@code refract_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer refract_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer normal, int normalOffset, double eta) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _normalx = normal.getDouble(normalOffset);
        double _normaly = normal.getDouble(normalOffset + 8);
        double _normalz = normal.getDouble(normalOffset + 16);
        double _t3 = _normalz * _selfz + (_normalx * _selfx + _normaly * _selfy);
        double _t6 = (_t3 * _t3 - 1.0) * (eta * eta) + 1.0;
        double _t8 = eta * _t3 + java.lang.Math.sqrt(_t6);
        if (_t6 >= 0.0) {
            dest.putDouble(destOffset, eta * _selfx - _normalx * _t8);
            dest.putDouble(destOffset + 8, eta * _selfy - _normaly * _t8);
            dest.putDouble(destOffset + 16, eta * _selfz - _normalz * _t8);
        } else {
            dest.putDouble(destOffset, 0.0);
            dest.putDouble(destOffset + 8, 0.0);
            dest.putDouble(destOffset + 16, 0.0);
        }
        return dest;
    }

    public static java.nio.ByteBuffer round_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.round_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer round_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.rint(_selfx));
        dest.putDouble(destOffset + 8, Math.rint(_selfy));
        dest.putDouble(destOffset + 16, Math.rint(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer sign_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.sign_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer sign_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.signum(_selfx));
        dest.putDouble(destOffset + 8, Math.signum(_selfy));
        dest.putDouble(destOffset + 16, Math.signum(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer sin_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.sin_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer sin_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.sin(_selfx));
        dest.putDouble(destOffset + 8, Math.sin(_selfy));
        dest.putDouble(destOffset + 16, Math.sin(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer sinh_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.sinh_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer sinh_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.sinh(_selfx));
        dest.putDouble(destOffset + 8, Math.sinh(_selfy));
        dest.putDouble(destOffset + 16, Math.sinh(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer smoothstep_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double edge0, double edge1) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.smoothstep_unsafe(_destBase, _srcBase, edge0, edge1);
        return dest;
    }

    public static java.nio.ByteBuffer smoothstep_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double edge0, double edge1) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return smoothstep_api_mulAdd(dest, destOffset, src, srcOffset, edge0, edge1);
        double _t0_inv = 1.0 / (edge1 - edge0);
        double _t10 = Math.max(0.0, Math.min(1.0, (src.getDouble(srcOffset) - edge0) * _t0_inv));
        double _t11 = Math.max(0.0, Math.min(1.0, (src.getDouble(srcOffset + 8) - edge0) * _t0_inv));
        double _t12 = Math.max(0.0, Math.min(1.0, (src.getDouble(srcOffset + 16) - edge0) * _t0_inv));
        dest.putDouble(destOffset, java.lang.Math.fma(-2.0, _t10, 3.0) * _t10 * _t10);
        dest.putDouble(destOffset + 8, java.lang.Math.fma(-2.0, _t11, 3.0) * _t11 * _t11);
        dest.putDouble(destOffset + 16, java.lang.Math.fma(-2.0, _t12, 3.0) * _t12 * _t12);
        return dest;
    }

    /** {@code smoothstep_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer smoothstep_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double edge0, double edge1) {
        double _t0_inv = 1.0 / (edge1 - edge0);
        double _t10 = Math.max(0.0, Math.min(1.0, (src.getDouble(srcOffset) - edge0) * _t0_inv));
        double _t11 = Math.max(0.0, Math.min(1.0, (src.getDouble(srcOffset + 8) - edge0) * _t0_inv));
        double _t12 = Math.max(0.0, Math.min(1.0, (src.getDouble(srcOffset + 16) - edge0) * _t0_inv));
        dest.putDouble(destOffset, (3.0 - 2.0 * _t10) * _t10 * _t10);
        dest.putDouble(destOffset + 8, (3.0 - 2.0 * _t11) * _t11 * _t11);
        dest.putDouble(destOffset + 16, (3.0 - 2.0 * _t12) * _t12 * _t12);
        return dest;
    }

    public static java.nio.ByteBuffer smoothstep_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double edge0X, double edge0Y, double edge0Z, double edge1X, double edge1Y, double edge1Z) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.smoothstep_unsafe(_destBase, _srcBase, edge0X, edge0Y, edge0Z, edge1X, edge1Y, edge1Z);
        return dest;
    }

    public static java.nio.ByteBuffer smoothstep_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double edge0X, double edge0Y, double edge0Z, double edge1X, double edge1Y, double edge1Z) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return smoothstep_api_mulAdd(dest, destOffset, src, srcOffset, edge0X, edge0Y, edge0Z, edge1X, edge1Y, edge1Z);
        double _t12 = Math.max(0.0, Math.min(1.0, (src.getDouble(srcOffset) - edge0X) / (edge1X - edge0X)));
        double _t13 = Math.max(0.0, Math.min(1.0, (src.getDouble(srcOffset + 8) - edge0Y) / (edge1Y - edge0Y)));
        double _t14 = Math.max(0.0, Math.min(1.0, (src.getDouble(srcOffset + 16) - edge0Z) / (edge1Z - edge0Z)));
        dest.putDouble(destOffset, java.lang.Math.fma(-2.0, _t12, 3.0) * _t12 * _t12);
        dest.putDouble(destOffset + 8, java.lang.Math.fma(-2.0, _t13, 3.0) * _t13 * _t13);
        dest.putDouble(destOffset + 16, java.lang.Math.fma(-2.0, _t14, 3.0) * _t14 * _t14);
        return dest;
    }

    /** {@code smoothstep_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer smoothstep_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double edge0X, double edge0Y, double edge0Z, double edge1X, double edge1Y, double edge1Z) {
        double _t12 = Math.max(0.0, Math.min(1.0, (src.getDouble(srcOffset) - edge0X) / (edge1X - edge0X)));
        double _t13 = Math.max(0.0, Math.min(1.0, (src.getDouble(srcOffset + 8) - edge0Y) / (edge1Y - edge0Y)));
        double _t14 = Math.max(0.0, Math.min(1.0, (src.getDouble(srcOffset + 16) - edge0Z) / (edge1Z - edge0Z)));
        dest.putDouble(destOffset, (3.0 - 2.0 * _t12) * _t12 * _t12);
        dest.putDouble(destOffset + 8, (3.0 - 2.0 * _t13) * _t13 * _t13);
        dest.putDouble(destOffset + 16, (3.0 - 2.0 * _t14) * _t14 * _t14);
        return dest;
    }

    public static java.nio.ByteBuffer smoothstep_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer edge0, int edge0Offset, java.nio.ByteBuffer edge1, int edge1Offset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _edge0Base = UnsafeOpsHolder.U.getLong(edge0, UnsafeCopy.BB_ADDRESS_OFFSET) + edge0Offset;
        long _edge1Base = UnsafeOpsHolder.U.getLong(edge1, UnsafeCopy.BB_ADDRESS_OFFSET) + edge1Offset;
        Double3OpsKernelsAddress.smoothstep_unsafe(_destBase, _srcBase, _edge0Base, _edge1Base);
        return dest;
    }

    public static java.nio.ByteBuffer smoothstep_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer edge0, int edge0Offset, java.nio.ByteBuffer edge1, int edge1Offset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return smoothstep_api_mulAdd(dest, destOffset, src, srcOffset, edge0, edge0Offset, edge1, edge1Offset);
        double _edge0x = edge0.getDouble(edge0Offset);
        double _edge0y = edge0.getDouble(edge0Offset + 8);
        double _edge0z = edge0.getDouble(edge0Offset + 16);
        double _t12 = Math.max(0.0, Math.min(1.0, (src.getDouble(srcOffset) - _edge0x) / (edge1.getDouble(edge1Offset) - _edge0x)));
        double _t13 = Math.max(0.0, Math.min(1.0, (src.getDouble(srcOffset + 8) - _edge0y) / (edge1.getDouble(edge1Offset + 8) - _edge0y)));
        double _t14 = Math.max(0.0, Math.min(1.0, (src.getDouble(srcOffset + 16) - _edge0z) / (edge1.getDouble(edge1Offset + 16) - _edge0z)));
        dest.putDouble(destOffset, java.lang.Math.fma(-2.0, _t12, 3.0) * _t12 * _t12);
        dest.putDouble(destOffset + 8, java.lang.Math.fma(-2.0, _t13, 3.0) * _t13 * _t13);
        dest.putDouble(destOffset + 16, java.lang.Math.fma(-2.0, _t14, 3.0) * _t14 * _t14);
        return dest;
    }

    /** {@code smoothstep_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer smoothstep_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer edge0, int edge0Offset, java.nio.ByteBuffer edge1, int edge1Offset) {
        double _edge0x = edge0.getDouble(edge0Offset);
        double _edge0y = edge0.getDouble(edge0Offset + 8);
        double _edge0z = edge0.getDouble(edge0Offset + 16);
        double _t12 = Math.max(0.0, Math.min(1.0, (src.getDouble(srcOffset) - _edge0x) / (edge1.getDouble(edge1Offset) - _edge0x)));
        double _t13 = Math.max(0.0, Math.min(1.0, (src.getDouble(srcOffset + 8) - _edge0y) / (edge1.getDouble(edge1Offset + 8) - _edge0y)));
        double _t14 = Math.max(0.0, Math.min(1.0, (src.getDouble(srcOffset + 16) - _edge0z) / (edge1.getDouble(edge1Offset + 16) - _edge0z)));
        dest.putDouble(destOffset, (3.0 - 2.0 * _t12) * _t12 * _t12);
        dest.putDouble(destOffset + 8, (3.0 - 2.0 * _t13) * _t13 * _t13);
        dest.putDouble(destOffset + 16, (3.0 - 2.0 * _t14) * _t14 * _t14);
        return dest;
    }

    public static java.nio.ByteBuffer sqrt_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.sqrt_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer sqrt_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, java.lang.Math.sqrt(_selfx));
        dest.putDouble(destOffset + 8, java.lang.Math.sqrt(_selfy));
        dest.putDouble(destOffset + 16, java.lang.Math.sqrt(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer step_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double edge) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.step_unsafe(_destBase, _srcBase, edge);
        return dest;
    }

    public static java.nio.ByteBuffer step_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double edge) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, _selfx < edge ? 0.0 : 1.0);
        dest.putDouble(destOffset + 8, _selfy < edge ? 0.0 : 1.0);
        dest.putDouble(destOffset + 16, _selfz < edge ? 0.0 : 1.0);
        return dest;
    }

    public static java.nio.ByteBuffer step_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double edgeX, double edgeY, double edgeZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.step_unsafe(_destBase, _srcBase, edgeX, edgeY, edgeZ);
        return dest;
    }

    public static java.nio.ByteBuffer step_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double edgeX, double edgeY, double edgeZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, _selfx < edgeX ? 0.0 : 1.0);
        dest.putDouble(destOffset + 8, _selfy < edgeY ? 0.0 : 1.0);
        dest.putDouble(destOffset + 16, _selfz < edgeZ ? 0.0 : 1.0);
        return dest;
    }

    public static java.nio.ByteBuffer step_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer edge, int edgeOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _edgeBase = UnsafeOpsHolder.U.getLong(edge, UnsafeCopy.BB_ADDRESS_OFFSET) + edgeOffset;
        Double3OpsKernelsAddress.step_unsafe(_destBase, _srcBase, _edgeBase);
        return dest;
    }

    public static java.nio.ByteBuffer step_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer edge, int edgeOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _edgex = edge.getDouble(edgeOffset);
        double _edgey = edge.getDouble(edgeOffset + 8);
        double _edgez = edge.getDouble(edgeOffset + 16);
        dest.putDouble(destOffset, _selfx < _edgex ? 0.0 : 1.0);
        dest.putDouble(destOffset + 8, _selfy < _edgey ? 0.0 : 1.0);
        dest.putDouble(destOffset + 16, _selfz < _edgez ? 0.0 : 1.0);
        return dest;
    }

    public static java.nio.ByteBuffer tan_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.tan_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer tan_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.tan(_selfx));
        dest.putDouble(destOffset + 8, Math.tan(_selfy));
        dest.putDouble(destOffset + 16, Math.tan(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer tanh_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.tanh_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer tanh_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.tanh(_selfx));
        dest.putDouble(destOffset + 8, Math.tanh(_selfy));
        dest.putDouble(destOffset + 16, Math.tanh(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer triangleNormal_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.triangleNormal_unsafe(_destBase, _srcBase, p1X, p1Y, p1Z, p2X, p2Y, p2Z);
        return dest;
    }

    public static java.nio.ByteBuffer triangleNormal_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return triangleNormal_api_mulAdd(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p2X, p2Y, p2Z);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = p1Y - _selfy;
        double _t1 = p2Z - _selfz;
        double _t2 = p1Z - _selfz;
        double _t3 = p2Y - _selfy;
        double _t4 = p1X - _selfx;
        double _t5 = p2X - _selfx;
        double _t9 = -(_t2 * _t3);
        double _t10 = -(_t0 * _t5);
        double _t11 = -(_t4 * _t1);
        double _t18 = java.lang.Math.fma(_t0, _t1, _t9) - java.lang.Math.fma(_t2, _t3, _t9);
        double _t19 = java.lang.Math.fma(_t4, _t3, _t10) - java.lang.Math.fma(_t0, _t5, _t10);
        double _t20 = java.lang.Math.fma(_t2, _t5, _t11) - java.lang.Math.fma(_t4, _t1, _t11);
        double _ct0 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return Double3OpsKernelsByteBuffer.triangleNormal_degenerate(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p2X, p2Y, p2Z);
        double _t25 = 1.0 / java.lang.Math.sqrt(_ct0);
        dest.putDouble(destOffset, _t18 * _t25);
        dest.putDouble(destOffset + 8, _t20 * _t25);
        dest.putDouble(destOffset + 16, _t19 * _t25);
        return dest;
    }

    /** {@code triangleNormal_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer triangleNormal_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = p1Y - _selfy;
        double _t1 = p2Z - _selfz;
        double _t2 = p1Z - _selfz;
        double _t3 = p2Y - _selfy;
        double _t4 = p1X - _selfx;
        double _t5 = p2X - _selfx;
        double _t18 = _t0 * _t1 - _t2 * _t3;
        double _t19 = _t4 * _t3 - _t0 * _t5;
        double _t20 = _t2 * _t5 - _t4 * _t1;
        double _ct0 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return Double3OpsKernelsByteBuffer.triangleNormal_degenerate(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p2X, p2Y, p2Z);
        double _t25 = 1.0 / java.lang.Math.sqrt(_ct0);
        dest.putDouble(destOffset, _t18 * _t25);
        dest.putDouble(destOffset + 8, _t20 * _t25);
        dest.putDouble(destOffset + 16, _t19 * _t25);
        return dest;
    }

    public static java.nio.ByteBuffer triangleNormal_degenerate(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Double3OpsKernelsByteBuffer.triangleNormal_degenerate_unsafe(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p2X, p2Y, p2Z);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return triangleNormal_degenerate_api_fma(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p2X, p2Y, p2Z);
        return triangleNormal_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p2X, p2Y, p2Z);
    }

    public static java.nio.ByteBuffer triangleNormal_degenerate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.triangleNormal_degenerate_unsafe(_destBase, _srcBase, p1X, p1Y, p1Z, p2X, p2Y, p2Z);
        return dest;
    }

    public static java.nio.ByteBuffer triangleNormal_degenerate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return triangleNormal_degenerate_api_fma(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p2X, p2Y, p2Z);
        return triangleNormal_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p2X, p2Y, p2Z);
    }

    /** {@code triangleNormal_degenerate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer triangleNormal_degenerate_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t17 = Math.min(4.49423283715579E307, unitScale(Math.max(java.lang.Math.abs(p2X), java.lang.Math.abs(p2Y)), Math.max(java.lang.Math.abs(p2Z), Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy))), Math.max(Math.max(java.lang.Math.abs(_selfz), java.lang.Math.abs(p1X)), Math.max(java.lang.Math.abs(p1Y), java.lang.Math.abs(p1Z)))) * 3.196670515523576E147);
        double _t27 = _selfy * _t17;
        double _t28 = p1Y * _t17;
        double _t29 = p2Y * _t17;
        double _t30 = _selfz * _t17;
        double _t31 = p1Z * _t17;
        double _t32 = p2Z * _t17;
        double _t33 = _selfx * _t17;
        double _t34 = p1X * _t17;
        double _t35 = p2X * _t17;
        double _t36 = detCold(_t27, _t28, _t29, _t30, _t31, _t32, 1.0, 1.0, 1.0);
        double _t37 = detCold(_t30, _t31, _t32, _t33, _t34, _t35, 1.0, 1.0, 1.0);
        double _t38 = detCold(_t33, _t34, _t35, _t27, _t28, _t29, 1.0, 1.0, 1.0);
        double _t39 = unitScale(_t36, _t37, _t38);
        double _t43 = _t39 * _t38;
        double _t44 = _t39 * _t36;
        double _t45 = _t39 * _t37;
        double _t48 = java.lang.Math.fma(_t43, _t43, java.lang.Math.fma(_t44, _t44, _t45 * _t45));
        return triangleNormal_degenerate_api_fma_s3b161e4_1(dest, destOffset, _t43, _t44, _t45, _t48, 1.0 / java.lang.Math.sqrt(_t48));
    }

    /** Piece 2 of {@code triangleNormal_degenerate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer triangleNormal_degenerate_api_fma_s3b161e4_1(java.nio.ByteBuffer dest, int destOffset, double _t43, double _t44, double _t45, double _t48, double _t49) {
        if (_t48 != 0.0) {
            dest.putDouble(destOffset, _t49 * _t44);
            dest.putDouble(destOffset + 8, _t49 * _t45);
            dest.putDouble(destOffset + 16, _t49 * _t43);
        } else {
            dest.putDouble(destOffset, 0.0);
            dest.putDouble(destOffset + 8, 0.0);
            dest.putDouble(destOffset + 16, 0.0);
        }
        return dest;
    }

    /** {@code triangleNormal_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer triangleNormal_degenerate_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double p1X, double p1Y, double p1Z, double p2X, double p2Y, double p2Z) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t17 = Math.min(4.49423283715579E307, unitScale(Math.max(java.lang.Math.abs(p2X), java.lang.Math.abs(p2Y)), Math.max(java.lang.Math.abs(p2Z), Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy))), Math.max(Math.max(java.lang.Math.abs(_selfz), java.lang.Math.abs(p1X)), Math.max(java.lang.Math.abs(p1Y), java.lang.Math.abs(p1Z)))) * 3.196670515523576E147);
        double _t27 = _selfy * _t17;
        double _t28 = p1Y * _t17;
        double _t29 = p2Y * _t17;
        double _t30 = _selfz * _t17;
        double _t31 = p1Z * _t17;
        double _t32 = p2Z * _t17;
        double _t33 = _selfx * _t17;
        double _t34 = p1X * _t17;
        double _t35 = p2X * _t17;
        double _t36 = detCold(_t27, _t28, _t29, _t30, _t31, _t32, 1.0, 1.0, 1.0);
        double _t37 = detCold(_t30, _t31, _t32, _t33, _t34, _t35, 1.0, 1.0, 1.0);
        double _t38 = detCold(_t33, _t34, _t35, _t27, _t28, _t29, 1.0, 1.0, 1.0);
        double _t39 = unitScale(_t36, _t37, _t38);
        double _t43 = _t39 * _t38;
        double _t44 = _t39 * _t36;
        double _t45 = _t39 * _t37;
        double _t48 = _t43 * _t43 + (_t44 * _t44 + _t45 * _t45);
        return triangleNormal_degenerate_api_mulAdd_s6918066d_1(dest, destOffset, _t43, _t44, _t45, _t48, 1.0 / java.lang.Math.sqrt(_t48));
    }

    /** Piece 2 of {@code triangleNormal_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer triangleNormal_degenerate_api_mulAdd_s6918066d_1(java.nio.ByteBuffer dest, int destOffset, double _t43, double _t44, double _t45, double _t48, double _t49) {
        if (_t48 != 0.0) {
            dest.putDouble(destOffset, _t49 * _t44);
            dest.putDouble(destOffset + 8, _t49 * _t45);
            dest.putDouble(destOffset + 16, _t49 * _t43);
        } else {
            dest.putDouble(destOffset, 0.0);
            dest.putDouble(destOffset + 8, 0.0);
            dest.putDouble(destOffset + 16, 0.0);
        }
        return dest;
    }

    public static java.nio.ByteBuffer triangleNormal_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _p1Base = UnsafeOpsHolder.U.getLong(p1, UnsafeCopy.BB_ADDRESS_OFFSET) + p1Offset;
        long _p2Base = UnsafeOpsHolder.U.getLong(p2, UnsafeCopy.BB_ADDRESS_OFFSET) + p2Offset;
        Double3OpsKernelsAddress.triangleNormal_unsafe(_destBase, _srcBase, _p1Base, _p2Base);
        return dest;
    }

    public static java.nio.ByteBuffer triangleNormal_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return triangleNormal_api_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset);
        return triangleNormal_api_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset);
    }

    /** {@code triangleNormal_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer triangleNormal_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = p1.getDouble(p1Offset + 8) - _selfy;
        double _t1 = p2.getDouble(p2Offset + 16) - _selfz;
        double _t2 = p1.getDouble(p1Offset + 16) - _selfz;
        double _t3 = p2.getDouble(p2Offset + 8) - _selfy;
        double _t4 = p1.getDouble(p1Offset) - _selfx;
        double _t5 = p2.getDouble(p2Offset) - _selfx;
        double _t9 = -(_t2 * _t3);
        double _t10 = -(_t0 * _t5);
        double _t11 = -(_t4 * _t1);
        double _t18 = java.lang.Math.fma(_t0, _t1, _t9) - java.lang.Math.fma(_t2, _t3, _t9);
        double _t19 = java.lang.Math.fma(_t4, _t3, _t10) - java.lang.Math.fma(_t0, _t5, _t10);
        double _t20 = java.lang.Math.fma(_t2, _t5, _t11) - java.lang.Math.fma(_t4, _t1, _t11);
        double _ct0 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return Double3OpsKernelsByteBuffer.triangleNormal_degenerate(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset);
        double _t25 = 1.0 / java.lang.Math.sqrt(_ct0);
        dest.putDouble(destOffset, _t18 * _t25);
        dest.putDouble(destOffset + 8, _t20 * _t25);
        dest.putDouble(destOffset + 16, _t19 * _t25);
        return dest;
    }

    /** {@code triangleNormal_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer triangleNormal_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = p1.getDouble(p1Offset + 8) - _selfy;
        double _t1 = p2.getDouble(p2Offset + 16) - _selfz;
        double _t2 = p1.getDouble(p1Offset + 16) - _selfz;
        double _t3 = p2.getDouble(p2Offset + 8) - _selfy;
        double _t4 = p1.getDouble(p1Offset) - _selfx;
        double _t5 = p2.getDouble(p2Offset) - _selfx;
        double _t18 = _t0 * _t1 - _t2 * _t3;
        double _t19 = _t4 * _t3 - _t0 * _t5;
        double _t20 = _t2 * _t5 - _t4 * _t1;
        double _ct0 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return Double3OpsKernelsByteBuffer.triangleNormal_degenerate(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset);
        double _t25 = 1.0 / java.lang.Math.sqrt(_ct0);
        dest.putDouble(destOffset, _t18 * _t25);
        dest.putDouble(destOffset + 8, _t20 * _t25);
        dest.putDouble(destOffset + 16, _t19 * _t25);
        return dest;
    }

    public static java.nio.ByteBuffer triangleNormal_degenerate(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && p1.isDirect() && p1.order() == java.nio.ByteOrder.nativeOrder() && p2.isDirect() && p2.order() == java.nio.ByteOrder.nativeOrder()) return Double3OpsKernelsByteBuffer.triangleNormal_degenerate_unsafe(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return triangleNormal_degenerate_api_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset);
        return triangleNormal_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset);
    }

    public static java.nio.ByteBuffer triangleNormal_degenerate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _p1Base = UnsafeOpsHolder.U.getLong(p1, UnsafeCopy.BB_ADDRESS_OFFSET) + p1Offset;
        long _p2Base = UnsafeOpsHolder.U.getLong(p2, UnsafeCopy.BB_ADDRESS_OFFSET) + p2Offset;
        Double3OpsKernelsAddress.triangleNormal_degenerate_unsafe(_destBase, _srcBase, _p1Base, _p2Base);
        return dest;
    }

    public static java.nio.ByteBuffer triangleNormal_degenerate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return triangleNormal_degenerate_api_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset);
        return triangleNormal_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset);
    }

    /** {@code triangleNormal_degenerate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer triangleNormal_degenerate_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _p1x = p1.getDouble(p1Offset);
        double _p1y = p1.getDouble(p1Offset + 8);
        double _p1z = p1.getDouble(p1Offset + 16);
        double _p2x = p2.getDouble(p2Offset);
        double _p2y = p2.getDouble(p2Offset + 8);
        double _p2z = p2.getDouble(p2Offset + 16);
        double _t17 = Math.min(4.49423283715579E307, unitScale(Math.max(java.lang.Math.abs(_p2x), java.lang.Math.abs(_p2y)), Math.max(java.lang.Math.abs(_p2z), Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy))), Math.max(Math.max(java.lang.Math.abs(_selfz), java.lang.Math.abs(_p1x)), Math.max(java.lang.Math.abs(_p1y), java.lang.Math.abs(_p1z)))) * 3.196670515523576E147);
        double _t27 = _selfy * _t17;
        double _t28 = _p1y * _t17;
        double _t29 = _p2y * _t17;
        double _t30 = _selfz * _t17;
        double _t31 = _p1z * _t17;
        double _t32 = _p2z * _t17;
        double _t33 = _selfx * _t17;
        double _t34 = _p1x * _t17;
        double _t35 = _p2x * _t17;
        return triangleNormal_degenerate_api_fma_sa755fcd7_1(dest, destOffset, detCold(_t27, _t28, _t29, _t30, _t31, _t32, 1.0, 1.0, 1.0), detCold(_t30, _t31, _t32, _t33, _t34, _t35, 1.0, 1.0, 1.0), detCold(_t33, _t34, _t35, _t27, _t28, _t29, 1.0, 1.0, 1.0));
    }

    /** Piece 2 of {@code triangleNormal_degenerate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer triangleNormal_degenerate_api_fma_sa755fcd7_1(java.nio.ByteBuffer dest, int destOffset, double _t36, double _t37, double _t38) {
        double _t39 = unitScale(_t36, _t37, _t38);
        double _t43 = _t39 * _t38;
        double _t44 = _t39 * _t36;
        double _t45 = _t39 * _t37;
        double _t48 = java.lang.Math.fma(_t43, _t43, java.lang.Math.fma(_t44, _t44, _t45 * _t45));
        double _t49 = 1.0 / java.lang.Math.sqrt(_t48);
        if (_t48 != 0.0) {
            dest.putDouble(destOffset, _t49 * _t44);
            dest.putDouble(destOffset + 8, _t49 * _t45);
            dest.putDouble(destOffset + 16, _t49 * _t43);
        } else {
            dest.putDouble(destOffset, 0.0);
            dest.putDouble(destOffset + 8, 0.0);
            dest.putDouble(destOffset + 16, 0.0);
        }
        return dest;
    }

    /** {@code triangleNormal_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer triangleNormal_degenerate_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer p1, int p1Offset, java.nio.ByteBuffer p2, int p2Offset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _p1x = p1.getDouble(p1Offset);
        double _p1y = p1.getDouble(p1Offset + 8);
        double _p1z = p1.getDouble(p1Offset + 16);
        double _p2x = p2.getDouble(p2Offset);
        double _p2y = p2.getDouble(p2Offset + 8);
        double _p2z = p2.getDouble(p2Offset + 16);
        double _t17 = Math.min(4.49423283715579E307, unitScale(Math.max(java.lang.Math.abs(_p2x), java.lang.Math.abs(_p2y)), Math.max(java.lang.Math.abs(_p2z), Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy))), Math.max(Math.max(java.lang.Math.abs(_selfz), java.lang.Math.abs(_p1x)), Math.max(java.lang.Math.abs(_p1y), java.lang.Math.abs(_p1z)))) * 3.196670515523576E147);
        double _t27 = _selfy * _t17;
        double _t28 = _p1y * _t17;
        double _t29 = _p2y * _t17;
        double _t30 = _selfz * _t17;
        double _t31 = _p1z * _t17;
        double _t32 = _p2z * _t17;
        double _t33 = _selfx * _t17;
        double _t34 = _p1x * _t17;
        double _t35 = _p2x * _t17;
        return triangleNormal_degenerate_api_mulAdd_s376d16b6_1(dest, destOffset, detCold(_t27, _t28, _t29, _t30, _t31, _t32, 1.0, 1.0, 1.0), detCold(_t30, _t31, _t32, _t33, _t34, _t35, 1.0, 1.0, 1.0), detCold(_t33, _t34, _t35, _t27, _t28, _t29, 1.0, 1.0, 1.0));
    }

    /** Piece 2 of {@code triangleNormal_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer triangleNormal_degenerate_api_mulAdd_s376d16b6_1(java.nio.ByteBuffer dest, int destOffset, double _t36, double _t37, double _t38) {
        double _t39 = unitScale(_t36, _t37, _t38);
        double _t43 = _t39 * _t38;
        double _t44 = _t39 * _t36;
        double _t45 = _t39 * _t37;
        double _t48 = _t43 * _t43 + (_t44 * _t44 + _t45 * _t45);
        double _t49 = 1.0 / java.lang.Math.sqrt(_t48);
        if (_t48 != 0.0) {
            dest.putDouble(destOffset, _t49 * _t44);
            dest.putDouble(destOffset + 8, _t49 * _t45);
            dest.putDouble(destOffset + 16, _t49 * _t43);
        } else {
            dest.putDouble(destOffset, 0.0);
            dest.putDouble(destOffset + 8, 0.0);
            dest.putDouble(destOffset + 16, 0.0);
        }
        return dest;
    }

    public static java.nio.ByteBuffer trunc_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.trunc_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer trunc_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, _selfx >= 0.0 ? Math.floor(_selfx) : Math.ceil(_selfx));
        dest.putDouble(destOffset + 8, _selfy >= 0.0 ? Math.floor(_selfy) : Math.ceil(_selfy));
        dest.putDouble(destOffset + 16, _selfz >= 0.0 ? Math.floor(_selfz) : Math.ceil(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer ulp_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.ulp_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer ulp_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, Math.ulp(_selfx));
        dest.putDouble(destOffset + 8, Math.ulp(_selfy));
        dest.putDouble(destOffset + 16, Math.ulp(_selfz));
        return dest;
    }

    public static java.nio.ByteBuffer xyz0_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.xyz0_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer xyz0_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, _selfx);
        dest.putDouble(destOffset + 8, _selfy);
        dest.putDouble(destOffset + 16, _selfz);
        dest.putDouble(destOffset + 24, 0.0);
        return dest;
    }

    public static java.nio.ByteBuffer xyz1_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.xyz1_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.nio.ByteBuffer xyz1_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        dest.putDouble(destOffset, _selfx);
        dest.putDouble(destOffset + 8, _selfy);
        dest.putDouble(destOffset + 16, _selfz);
        dest.putDouble(destOffset + 24, 1.0);
        return dest;
    }

    public static java.nio.ByteBuffer preMulMat2x3_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _matBase = UnsafeOpsHolder.U.getLong(mat, UnsafeCopy.BB_ADDRESS_OFFSET) + matOffset;
        Double3OpsKernelsAddress.preMulMat2x3_unsafe(_destBase, _srcBase, _matBase);
        return dest;
    }

    public static java.nio.ByteBuffer preMulMat2x3_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMulMat2x3_api_mulAdd(dest, destOffset, src, srcOffset, mat, matOffset);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _mat00 = mat.getDouble(matOffset);
        double _mat10 = mat.getDouble(matOffset + 8);
        double _mat01 = mat.getDouble(matOffset + 16);
        double _mat11 = mat.getDouble(matOffset + 24);
        double _mat02 = mat.getDouble(matOffset + 32);
        double _mat12 = mat.getDouble(matOffset + 40);
        dest.putDouble(destOffset, java.lang.Math.fma(_mat02, _selfz, java.lang.Math.fma(_mat00, _selfx, _mat01 * _selfy)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_mat12, _selfz, java.lang.Math.fma(_mat10, _selfx, _mat11 * _selfy)));
        dest.putDouble(destOffset + 16, _selfz);
        return dest;
    }

    /** {@code preMulMat2x3_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preMulMat2x3_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _mat00 = mat.getDouble(matOffset);
        double _mat10 = mat.getDouble(matOffset + 8);
        double _mat01 = mat.getDouble(matOffset + 16);
        double _mat11 = mat.getDouble(matOffset + 24);
        double _mat02 = mat.getDouble(matOffset + 32);
        double _mat12 = mat.getDouble(matOffset + 40);
        dest.putDouble(destOffset, _mat02 * _selfz + (_mat00 * _selfx + _mat01 * _selfy));
        dest.putDouble(destOffset + 8, _mat12 * _selfz + (_mat10 * _selfx + _mat11 * _selfy));
        dest.putDouble(destOffset + 16, _selfz);
        return dest;
    }

    public static java.nio.ByteBuffer preMul_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _matBase = UnsafeOpsHolder.U.getLong(mat, UnsafeCopy.BB_ADDRESS_OFFSET) + matOffset;
        Double3OpsKernelsAddress.preMul_unsafe(_destBase, _srcBase, _matBase);
        return dest;
    }

    public static java.nio.ByteBuffer preMul_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMul_api_mulAdd(dest, destOffset, src, srcOffset, mat, matOffset);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _mat00 = mat.getDouble(matOffset);
        double _mat10 = mat.getDouble(matOffset + 8);
        double _mat20 = mat.getDouble(matOffset + 16);
        double _mat01 = mat.getDouble(matOffset + 24);
        double _mat11 = mat.getDouble(matOffset + 32);
        double _mat21 = mat.getDouble(matOffset + 40);
        double _mat02 = mat.getDouble(matOffset + 48);
        double _mat12 = mat.getDouble(matOffset + 56);
        double _mat22 = mat.getDouble(matOffset + 64);
        dest.putDouble(destOffset, java.lang.Math.fma(_mat02, _selfz, java.lang.Math.fma(_mat00, _selfx, _mat01 * _selfy)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_mat12, _selfz, java.lang.Math.fma(_mat10, _selfx, _mat11 * _selfy)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_mat22, _selfz, java.lang.Math.fma(_mat20, _selfx, _mat21 * _selfy)));
        return dest;
    }

    /** {@code preMul_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preMul_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _mat00 = mat.getDouble(matOffset);
        double _mat10 = mat.getDouble(matOffset + 8);
        double _mat20 = mat.getDouble(matOffset + 16);
        double _mat01 = mat.getDouble(matOffset + 24);
        double _mat11 = mat.getDouble(matOffset + 32);
        double _mat21 = mat.getDouble(matOffset + 40);
        double _mat02 = mat.getDouble(matOffset + 48);
        double _mat12 = mat.getDouble(matOffset + 56);
        double _mat22 = mat.getDouble(matOffset + 64);
        dest.putDouble(destOffset, _mat02 * _selfz + (_mat00 * _selfx + _mat01 * _selfy));
        dest.putDouble(destOffset + 8, _mat12 * _selfz + (_mat10 * _selfx + _mat11 * _selfy));
        dest.putDouble(destOffset + 16, _mat22 * _selfz + (_mat20 * _selfx + _mat21 * _selfy));
        return dest;
    }

    public static java.nio.ByteBuffer preMulDirectionMat3x4_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _matBase = UnsafeOpsHolder.U.getLong(mat, UnsafeCopy.BB_ADDRESS_OFFSET) + matOffset;
        Double3OpsKernelsAddress.preMulDirectionMat3x4_unsafe(_destBase, _srcBase, _matBase);
        return dest;
    }

    public static java.nio.ByteBuffer preMulDirectionMat3x4_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMulDirectionMat3x4_api_mulAdd(dest, destOffset, src, srcOffset, mat, matOffset);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _mat00 = mat.getDouble(matOffset);
        double _mat01 = mat.getDouble(matOffset + 8);
        double _mat02 = mat.getDouble(matOffset + 16);
        double _mat10 = mat.getDouble(matOffset + 32);
        double _mat11 = mat.getDouble(matOffset + 40);
        double _mat12 = mat.getDouble(matOffset + 48);
        double _mat20 = mat.getDouble(matOffset + 64);
        double _mat21 = mat.getDouble(matOffset + 72);
        double _mat22 = mat.getDouble(matOffset + 80);
        dest.putDouble(destOffset, java.lang.Math.fma(_mat02, _selfz, java.lang.Math.fma(_mat00, _selfx, _mat01 * _selfy)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_mat12, _selfz, java.lang.Math.fma(_mat10, _selfx, _mat11 * _selfy)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_mat22, _selfz, java.lang.Math.fma(_mat20, _selfx, _mat21 * _selfy)));
        return dest;
    }

    /** {@code preMulDirectionMat3x4_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preMulDirectionMat3x4_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _mat00 = mat.getDouble(matOffset);
        double _mat01 = mat.getDouble(matOffset + 8);
        double _mat02 = mat.getDouble(matOffset + 16);
        double _mat10 = mat.getDouble(matOffset + 32);
        double _mat11 = mat.getDouble(matOffset + 40);
        double _mat12 = mat.getDouble(matOffset + 48);
        double _mat20 = mat.getDouble(matOffset + 64);
        double _mat21 = mat.getDouble(matOffset + 72);
        double _mat22 = mat.getDouble(matOffset + 80);
        dest.putDouble(destOffset, _mat02 * _selfz + (_mat00 * _selfx + _mat01 * _selfy));
        dest.putDouble(destOffset + 8, _mat12 * _selfz + (_mat10 * _selfx + _mat11 * _selfy));
        dest.putDouble(destOffset + 16, _mat22 * _selfz + (_mat20 * _selfx + _mat21 * _selfy));
        return dest;
    }

    public static java.nio.ByteBuffer preMulDirectionMat4x4_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _matBase = UnsafeOpsHolder.U.getLong(mat, UnsafeCopy.BB_ADDRESS_OFFSET) + matOffset;
        Double3OpsKernelsAddress.preMulDirectionMat4x4_unsafe(_destBase, _srcBase, _matBase);
        return dest;
    }

    public static java.nio.ByteBuffer preMulDirectionMat4x4_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMulDirectionMat4x4_api_mulAdd(dest, destOffset, src, srcOffset, mat, matOffset);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _mat00 = mat.getDouble(matOffset);
        double _mat10 = mat.getDouble(matOffset + 8);
        double _mat20 = mat.getDouble(matOffset + 16);
        double _mat01 = mat.getDouble(matOffset + 32);
        double _mat11 = mat.getDouble(matOffset + 40);
        double _mat21 = mat.getDouble(matOffset + 48);
        double _mat02 = mat.getDouble(matOffset + 64);
        double _mat12 = mat.getDouble(matOffset + 72);
        double _mat22 = mat.getDouble(matOffset + 80);
        dest.putDouble(destOffset, java.lang.Math.fma(_mat02, _selfz, java.lang.Math.fma(_mat00, _selfx, _mat01 * _selfy)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_mat12, _selfz, java.lang.Math.fma(_mat10, _selfx, _mat11 * _selfy)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_mat22, _selfz, java.lang.Math.fma(_mat20, _selfx, _mat21 * _selfy)));
        return dest;
    }

    /** {@code preMulDirectionMat4x4_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preMulDirectionMat4x4_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _mat00 = mat.getDouble(matOffset);
        double _mat10 = mat.getDouble(matOffset + 8);
        double _mat20 = mat.getDouble(matOffset + 16);
        double _mat01 = mat.getDouble(matOffset + 32);
        double _mat11 = mat.getDouble(matOffset + 40);
        double _mat21 = mat.getDouble(matOffset + 48);
        double _mat02 = mat.getDouble(matOffset + 64);
        double _mat12 = mat.getDouble(matOffset + 72);
        double _mat22 = mat.getDouble(matOffset + 80);
        dest.putDouble(destOffset, _mat02 * _selfz + (_mat00 * _selfx + _mat01 * _selfy));
        dest.putDouble(destOffset + 8, _mat12 * _selfz + (_mat10 * _selfx + _mat11 * _selfy));
        dest.putDouble(destOffset + 16, _mat22 * _selfz + (_mat20 * _selfx + _mat21 * _selfy));
        return dest;
    }

    public static java.nio.ByteBuffer preMulPositionMat3x4_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _matBase = UnsafeOpsHolder.U.getLong(mat, UnsafeCopy.BB_ADDRESS_OFFSET) + matOffset;
        Double3OpsKernelsAddress.preMulPositionMat3x4_unsafe(_destBase, _srcBase, _matBase);
        return dest;
    }

    public static java.nio.ByteBuffer preMulPositionMat3x4_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMulPositionMat3x4_api_mulAdd(dest, destOffset, src, srcOffset, mat, matOffset);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _mat00 = mat.getDouble(matOffset);
        double _mat01 = mat.getDouble(matOffset + 8);
        double _mat02 = mat.getDouble(matOffset + 16);
        double _mat03 = mat.getDouble(matOffset + 24);
        double _mat10 = mat.getDouble(matOffset + 32);
        double _mat11 = mat.getDouble(matOffset + 40);
        double _mat12 = mat.getDouble(matOffset + 48);
        double _mat13 = mat.getDouble(matOffset + 56);
        double _mat20 = mat.getDouble(matOffset + 64);
        double _mat21 = mat.getDouble(matOffset + 72);
        double _mat22 = mat.getDouble(matOffset + 80);
        double _mat23 = mat.getDouble(matOffset + 88);
        dest.putDouble(destOffset, java.lang.Math.fma(_mat00, _selfx, java.lang.Math.fma(_mat01, _selfy, java.lang.Math.fma(_mat02, _selfz, _mat03))));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_mat10, _selfx, java.lang.Math.fma(_mat11, _selfy, java.lang.Math.fma(_mat12, _selfz, _mat13))));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_mat20, _selfx, java.lang.Math.fma(_mat21, _selfy, java.lang.Math.fma(_mat22, _selfz, _mat23))));
        return dest;
    }

    /** {@code preMulPositionMat3x4_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preMulPositionMat3x4_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _mat00 = mat.getDouble(matOffset);
        double _mat01 = mat.getDouble(matOffset + 8);
        double _mat02 = mat.getDouble(matOffset + 16);
        double _mat03 = mat.getDouble(matOffset + 24);
        double _mat10 = mat.getDouble(matOffset + 32);
        double _mat11 = mat.getDouble(matOffset + 40);
        double _mat12 = mat.getDouble(matOffset + 48);
        double _mat13 = mat.getDouble(matOffset + 56);
        double _mat20 = mat.getDouble(matOffset + 64);
        double _mat21 = mat.getDouble(matOffset + 72);
        double _mat22 = mat.getDouble(matOffset + 80);
        double _mat23 = mat.getDouble(matOffset + 88);
        dest.putDouble(destOffset, _mat00 * _selfx + (_mat01 * _selfy + (_mat02 * _selfz + _mat03)));
        dest.putDouble(destOffset + 8, _mat10 * _selfx + (_mat11 * _selfy + (_mat12 * _selfz + _mat13)));
        dest.putDouble(destOffset + 16, _mat20 * _selfx + (_mat21 * _selfy + (_mat22 * _selfz + _mat23)));
        return dest;
    }

    public static java.nio.ByteBuffer preMulPositionMat4x4_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _matBase = UnsafeOpsHolder.U.getLong(mat, UnsafeCopy.BB_ADDRESS_OFFSET) + matOffset;
        Double3OpsKernelsAddress.preMulPositionMat4x4_unsafe(_destBase, _srcBase, _matBase);
        return dest;
    }

    public static java.nio.ByteBuffer preMulPositionMat4x4_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMulPositionMat4x4_api_mulAdd(dest, destOffset, src, srcOffset, mat, matOffset);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _mat00 = mat.getDouble(matOffset);
        double _mat10 = mat.getDouble(matOffset + 8);
        double _mat20 = mat.getDouble(matOffset + 16);
        double _mat01 = mat.getDouble(matOffset + 32);
        double _mat11 = mat.getDouble(matOffset + 40);
        double _mat21 = mat.getDouble(matOffset + 48);
        double _mat02 = mat.getDouble(matOffset + 64);
        double _mat12 = mat.getDouble(matOffset + 72);
        double _mat22 = mat.getDouble(matOffset + 80);
        double _mat03 = mat.getDouble(matOffset + 96);
        double _mat13 = mat.getDouble(matOffset + 104);
        double _mat23 = mat.getDouble(matOffset + 112);
        dest.putDouble(destOffset, java.lang.Math.fma(_mat00, _selfx, java.lang.Math.fma(_mat01, _selfy, java.lang.Math.fma(_mat02, _selfz, _mat03))));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_mat10, _selfx, java.lang.Math.fma(_mat11, _selfy, java.lang.Math.fma(_mat12, _selfz, _mat13))));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_mat20, _selfx, java.lang.Math.fma(_mat21, _selfy, java.lang.Math.fma(_mat22, _selfz, _mat23))));
        return dest;
    }

    /** {@code preMulPositionMat4x4_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preMulPositionMat4x4_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _mat00 = mat.getDouble(matOffset);
        double _mat10 = mat.getDouble(matOffset + 8);
        double _mat20 = mat.getDouble(matOffset + 16);
        double _mat01 = mat.getDouble(matOffset + 32);
        double _mat11 = mat.getDouble(matOffset + 40);
        double _mat21 = mat.getDouble(matOffset + 48);
        double _mat02 = mat.getDouble(matOffset + 64);
        double _mat12 = mat.getDouble(matOffset + 72);
        double _mat22 = mat.getDouble(matOffset + 80);
        double _mat03 = mat.getDouble(matOffset + 96);
        double _mat13 = mat.getDouble(matOffset + 104);
        double _mat23 = mat.getDouble(matOffset + 112);
        dest.putDouble(destOffset, _mat00 * _selfx + (_mat01 * _selfy + (_mat02 * _selfz + _mat03)));
        dest.putDouble(destOffset + 8, _mat10 * _selfx + (_mat11 * _selfy + (_mat12 * _selfz + _mat13)));
        dest.putDouble(destOffset + 16, _mat20 * _selfx + (_mat21 * _selfy + (_mat22 * _selfz + _mat23)));
        return dest;
    }

    public static java.nio.ByteBuffer preMulProject_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _matBase = UnsafeOpsHolder.U.getLong(mat, UnsafeCopy.BB_ADDRESS_OFFSET) + matOffset;
        Double3OpsKernelsAddress.preMulProject_unsafe(_destBase, _srcBase, _matBase);
        return dest;
    }

    public static java.nio.ByteBuffer preMulProject_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preMulProject_api_fma(dest, destOffset, src, srcOffset, mat, matOffset);
        return preMulProject_api_mulAdd(dest, destOffset, src, srcOffset, mat, matOffset);
    }

    /** {@code preMulProject_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preMulProject_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _mat00 = mat.getDouble(matOffset);
        double _mat10 = mat.getDouble(matOffset + 8);
        double _mat20 = mat.getDouble(matOffset + 16);
        double _mat01 = mat.getDouble(matOffset + 32);
        double _mat11 = mat.getDouble(matOffset + 40);
        double _mat21 = mat.getDouble(matOffset + 48);
        double _mat02 = mat.getDouble(matOffset + 64);
        double _mat12 = mat.getDouble(matOffset + 72);
        double _mat22 = mat.getDouble(matOffset + 80);
        double _mat03 = mat.getDouble(matOffset + 96);
        double _mat13 = mat.getDouble(matOffset + 104);
        double _mat23 = mat.getDouble(matOffset + 112);
        double _t2_inv = 1.0 / java.lang.Math.fma(mat.getDouble(matOffset + 24), _selfx, java.lang.Math.fma(mat.getDouble(matOffset + 56), _selfy, java.lang.Math.fma(mat.getDouble(matOffset + 88), _selfz, mat.getDouble(matOffset + 120))));
        dest.putDouble(destOffset, java.lang.Math.fma(_mat00, _selfx, java.lang.Math.fma(_mat01, _selfy, java.lang.Math.fma(_mat02, _selfz, _mat03))) * _t2_inv);
        return preMulProject_api_fma_s1bef05f9_1(dest, destOffset, _selfx, _selfy, _selfz, _mat10, _mat20, _mat11, _mat21, _mat12, _mat22, _mat13, _mat23, _t2_inv);
    }

    /** Piece 2 of {@code preMulProject_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer preMulProject_api_fma_s1bef05f9_1(java.nio.ByteBuffer dest, int destOffset, double _selfx, double _selfy, double _selfz, double _mat10, double _mat20, double _mat11, double _mat21, double _mat12, double _mat22, double _mat13, double _mat23, double _t2_inv) {
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_mat10, _selfx, java.lang.Math.fma(_mat11, _selfy, java.lang.Math.fma(_mat12, _selfz, _mat13))) * _t2_inv);
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_mat20, _selfx, java.lang.Math.fma(_mat21, _selfy, java.lang.Math.fma(_mat22, _selfz, _mat23))) * _t2_inv);
        return dest;
    }

    /** {@code preMulProject_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer preMulProject_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer mat, int matOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _mat00 = mat.getDouble(matOffset);
        double _mat10 = mat.getDouble(matOffset + 8);
        double _mat20 = mat.getDouble(matOffset + 16);
        double _mat01 = mat.getDouble(matOffset + 32);
        double _mat11 = mat.getDouble(matOffset + 40);
        double _mat21 = mat.getDouble(matOffset + 48);
        double _mat02 = mat.getDouble(matOffset + 64);
        double _mat12 = mat.getDouble(matOffset + 72);
        double _mat22 = mat.getDouble(matOffset + 80);
        double _mat03 = mat.getDouble(matOffset + 96);
        double _mat13 = mat.getDouble(matOffset + 104);
        double _mat23 = mat.getDouble(matOffset + 112);
        double _t2_inv = 1.0 / (mat.getDouble(matOffset + 24) * _selfx + (mat.getDouble(matOffset + 56) * _selfy + (mat.getDouble(matOffset + 88) * _selfz + mat.getDouble(matOffset + 120))));
        dest.putDouble(destOffset, (_mat00 * _selfx + (_mat01 * _selfy + (_mat02 * _selfz + _mat03))) * _t2_inv);
        return preMulProject_api_mulAdd_s4bd1981c_1(dest, destOffset, _selfx, _selfy, _selfz, _mat10, _mat20, _mat11, _mat21, _mat12, _mat22, _mat13, _mat23, _t2_inv);
    }

    /** Piece 2 of {@code preMulProject_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.nio.ByteBuffer preMulProject_api_mulAdd_s4bd1981c_1(java.nio.ByteBuffer dest, int destOffset, double _selfx, double _selfy, double _selfz, double _mat10, double _mat20, double _mat11, double _mat21, double _mat12, double _mat22, double _mat13, double _mat23, double _t2_inv) {
        dest.putDouble(destOffset + 8, (_mat10 * _selfx + (_mat11 * _selfy + (_mat12 * _selfz + _mat13))) * _t2_inv);
        dest.putDouble(destOffset + 16, (_mat20 * _selfx + (_mat21 * _selfy + (_mat22 * _selfz + _mat23))) * _t2_inv);
        return dest;
    }

    public static java.nio.ByteBuffer rotate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double quatX, double quatY, double quatZ, double quatW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.rotate_unsafe(_destBase, _srcBase, quatX, quatY, quatZ, quatW);
        return dest;
    }

    public static java.nio.ByteBuffer rotate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double quatX, double quatY, double quatZ, double quatW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotate_api_mulAdd(dest, destOffset, src, srcOffset, quatX, quatY, quatZ, quatW);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t9 = 2.0 * java.lang.Math.fma(quatX, _selfy, -(quatY * _selfx));
        double _t10 = 2.0 * java.lang.Math.fma(quatZ, _selfx, -(quatX * _selfz));
        double _t11 = 2.0 * java.lang.Math.fma(quatY, _selfz, -(quatZ * _selfy));
        dest.putDouble(destOffset, java.lang.Math.fma(quatY, _t9, java.lang.Math.fma(-quatZ, _t10, java.lang.Math.fma(quatW, _t11, _selfx))));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(quatZ, _t11, java.lang.Math.fma(-quatX, _t9, java.lang.Math.fma(quatW, _t10, _selfy))));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(quatX, _t10, java.lang.Math.fma(-quatY, _t11, java.lang.Math.fma(quatW, _t9, _selfz))));
        return dest;
    }

    /** {@code rotate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotate_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double quatX, double quatY, double quatZ, double quatW) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t9 = 2.0 * (quatX * _selfy - quatY * _selfx);
        double _t10 = 2.0 * (quatZ * _selfx - quatX * _selfz);
        double _t11 = 2.0 * (quatY * _selfz - quatZ * _selfy);
        dest.putDouble(destOffset, quatY * _t9 + (quatW * _t11 + _selfx - quatZ * _t10));
        dest.putDouble(destOffset + 8, quatZ * _t11 + (quatW * _t10 + _selfy - quatX * _t9));
        dest.putDouble(destOffset + 16, quatX * _t10 + (quatW * _t9 + _selfz - quatY * _t11));
        return dest;
    }

    public static java.nio.ByteBuffer rotate_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer quat, int quatOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _quatBase = UnsafeOpsHolder.U.getLong(quat, UnsafeCopy.BB_ADDRESS_OFFSET) + quatOffset;
        Double3OpsKernelsAddress.rotate_unsafe(_destBase, _srcBase, _quatBase);
        return dest;
    }

    public static java.nio.ByteBuffer rotate_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer quat, int quatOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotate_api_mulAdd(dest, destOffset, src, srcOffset, quat, quatOffset);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _quatx = quat.getDouble(quatOffset);
        double _quaty = quat.getDouble(quatOffset + 8);
        double _quatz = quat.getDouble(quatOffset + 16);
        double _quatw = quat.getDouble(quatOffset + 24);
        double _t9 = 2.0 * java.lang.Math.fma(_quatx, _selfy, -(_quaty * _selfx));
        double _t10 = 2.0 * java.lang.Math.fma(_quatz, _selfx, -(_quatx * _selfz));
        double _t11 = 2.0 * java.lang.Math.fma(_quaty, _selfz, -(_quatz * _selfy));
        dest.putDouble(destOffset, java.lang.Math.fma(_quaty, _t9, java.lang.Math.fma(-_quatz, _t10, java.lang.Math.fma(_quatw, _t11, _selfx))));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_quatz, _t11, java.lang.Math.fma(-_quatx, _t9, java.lang.Math.fma(_quatw, _t10, _selfy))));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_quatx, _t10, java.lang.Math.fma(-_quaty, _t11, java.lang.Math.fma(_quatw, _t9, _selfz))));
        return dest;
    }

    /** {@code rotate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotate_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer quat, int quatOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _quatx = quat.getDouble(quatOffset);
        double _quaty = quat.getDouble(quatOffset + 8);
        double _quatz = quat.getDouble(quatOffset + 16);
        double _quatw = quat.getDouble(quatOffset + 24);
        double _t9 = 2.0 * (_quatx * _selfy - _quaty * _selfx);
        double _t10 = 2.0 * (_quatz * _selfx - _quatx * _selfz);
        double _t11 = 2.0 * (_quaty * _selfz - _quatz * _selfy);
        dest.putDouble(destOffset, _quaty * _t9 + (_quatw * _t11 + _selfx - _quatz * _t10));
        dest.putDouble(destOffset + 8, _quatz * _t11 + (_quatw * _t10 + _selfy - _quatx * _t9));
        dest.putDouble(destOffset + 16, _quatx * _t10 + (_quatw * _t9 + _selfz - _quaty * _t11));
        return dest;
    }

    public static java.nio.ByteBuffer rotateAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double quatX, double quatY, double quatZ, double quatW, double pivotX, double pivotY, double pivotZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.rotateAround_unsafe(_destBase, _srcBase, quatX, quatY, quatZ, quatW, pivotX, pivotY, pivotZ);
        return dest;
    }

    public static java.nio.ByteBuffer rotateAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double quatX, double quatY, double quatZ, double quatW, double pivotX, double pivotY, double pivotZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateAround_api_mulAdd(dest, destOffset, src, srcOffset, quatX, quatY, quatZ, quatW, pivotX, pivotY, pivotZ);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = _selfy - pivotY;
        double _t1 = _selfx - pivotX;
        double _t2 = _selfz - pivotZ;
        double _t12 = 2.0 * java.lang.Math.fma(quatX, _t0, -(quatY * _t1));
        double _t13 = 2.0 * java.lang.Math.fma(quatZ, _t1, -(quatX * _t2));
        double _t14 = 2.0 * java.lang.Math.fma(quatY, _t2, -(quatZ * _t0));
        dest.putDouble(destOffset, java.lang.Math.fma(quatY, _t12, java.lang.Math.fma(-quatZ, _t13, java.lang.Math.fma(quatW, _t14, _selfx))));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(quatZ, _t14, java.lang.Math.fma(-quatX, _t12, java.lang.Math.fma(quatW, _t13, _selfy))));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(quatX, _t13, java.lang.Math.fma(-quatY, _t14, java.lang.Math.fma(quatW, _t12, _selfz))));
        return dest;
    }

    /** {@code rotateAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateAround_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double quatX, double quatY, double quatZ, double quatW, double pivotX, double pivotY, double pivotZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = _selfy - pivotY;
        double _t1 = _selfx - pivotX;
        double _t2 = _selfz - pivotZ;
        double _t12 = 2.0 * (quatX * _t0 - quatY * _t1);
        double _t13 = 2.0 * (quatZ * _t1 - quatX * _t2);
        double _t14 = 2.0 * (quatY * _t2 - quatZ * _t0);
        dest.putDouble(destOffset, quatY * _t12 + (quatW * _t14 + _selfx - quatZ * _t13));
        dest.putDouble(destOffset + 8, quatZ * _t14 + (quatW * _t13 + _selfy - quatX * _t12));
        dest.putDouble(destOffset + 16, quatX * _t13 + (quatW * _t12 + _selfz - quatY * _t14));
        return dest;
    }

    public static java.nio.ByteBuffer rotateAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer quat, int quatOffset, java.nio.ByteBuffer pivot, int pivotOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _quatBase = UnsafeOpsHolder.U.getLong(quat, UnsafeCopy.BB_ADDRESS_OFFSET) + quatOffset;
        long _pivotBase = UnsafeOpsHolder.U.getLong(pivot, UnsafeCopy.BB_ADDRESS_OFFSET) + pivotOffset;
        Double3OpsKernelsAddress.rotateAround_unsafe(_destBase, _srcBase, _quatBase, _pivotBase);
        return dest;
    }

    public static java.nio.ByteBuffer rotateAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer quat, int quatOffset, java.nio.ByteBuffer pivot, int pivotOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateAround_api_mulAdd(dest, destOffset, src, srcOffset, quat, quatOffset, pivot, pivotOffset);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _quatx = quat.getDouble(quatOffset);
        double _quaty = quat.getDouble(quatOffset + 8);
        double _quatz = quat.getDouble(quatOffset + 16);
        double _quatw = quat.getDouble(quatOffset + 24);
        double _t0 = _selfy - pivot.getDouble(pivotOffset + 8);
        double _t1 = _selfx - pivot.getDouble(pivotOffset);
        double _t2 = _selfz - pivot.getDouble(pivotOffset + 16);
        double _t12 = 2.0 * java.lang.Math.fma(_quatx, _t0, -(_quaty * _t1));
        double _t13 = 2.0 * java.lang.Math.fma(_quatz, _t1, -(_quatx * _t2));
        double _t14 = 2.0 * java.lang.Math.fma(_quaty, _t2, -(_quatz * _t0));
        dest.putDouble(destOffset, java.lang.Math.fma(_quaty, _t12, java.lang.Math.fma(-_quatz, _t13, java.lang.Math.fma(_quatw, _t14, _selfx))));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_quatz, _t14, java.lang.Math.fma(-_quatx, _t12, java.lang.Math.fma(_quatw, _t13, _selfy))));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_quatx, _t13, java.lang.Math.fma(-_quaty, _t14, java.lang.Math.fma(_quatw, _t12, _selfz))));
        return dest;
    }

    /** {@code rotateAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateAround_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer quat, int quatOffset, java.nio.ByteBuffer pivot, int pivotOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _quatx = quat.getDouble(quatOffset);
        double _quaty = quat.getDouble(quatOffset + 8);
        double _quatz = quat.getDouble(quatOffset + 16);
        double _quatw = quat.getDouble(quatOffset + 24);
        double _t0 = _selfy - pivot.getDouble(pivotOffset + 8);
        double _t1 = _selfx - pivot.getDouble(pivotOffset);
        double _t2 = _selfz - pivot.getDouble(pivotOffset + 16);
        double _t12 = 2.0 * (_quatx * _t0 - _quaty * _t1);
        double _t13 = 2.0 * (_quatz * _t1 - _quatx * _t2);
        double _t14 = 2.0 * (_quaty * _t2 - _quatz * _t0);
        dest.putDouble(destOffset, _quaty * _t12 + (_quatw * _t14 + _selfx - _quatz * _t13));
        dest.putDouble(destOffset + 8, _quatz * _t14 + (_quatw * _t13 + _selfy - _quatx * _t12));
        dest.putDouble(destOffset + 16, _quatx * _t13 + (_quatw * _t12 + _selfz - _quaty * _t14));
        return dest;
    }

    public static java.nio.ByteBuffer rotateAxis_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.rotateAxis_unsafe(_destBase, _srcBase, angle, axisX, axisY, axisZ);
        return dest;
    }

    public static java.nio.ByteBuffer rotateAxis_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxis_api_mulAdd(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t4 = java.lang.Math.fma(axisZ, _selfz, java.lang.Math.fma(axisX, _selfx, axisY * _selfy));
        double _t5 = java.lang.Math.fma(-_t4, _t0, _t4);
        dest.putDouble(destOffset, java.lang.Math.fma(axisX, _t5, java.lang.Math.fma(_selfx, _t0, java.lang.Math.fma(axisY, _selfz, -(axisZ * _selfy)) * _t1)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(axisY, _t5, java.lang.Math.fma(_selfy, _t0, java.lang.Math.fma(axisZ, _selfx, -(axisX * _selfz)) * _t1)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(axisZ, _t5, java.lang.Math.fma(_selfz, _t0, java.lang.Math.fma(axisX, _selfy, -(axisY * _selfx)) * _t1)));
        return dest;
    }

    /** {@code rotateAxis_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateAxis_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t5 = (axisZ * _selfz + (axisX * _selfx + axisY * _selfy)) * (1 - _t0);
        dest.putDouble(destOffset, axisX * _t5 + (_selfx * _t0 + (axisY * _selfz - axisZ * _selfy) * _t1));
        dest.putDouble(destOffset + 8, axisY * _t5 + (_selfy * _t0 + (axisZ * _selfx - axisX * _selfz) * _t1));
        dest.putDouble(destOffset + 16, axisZ * _t5 + (_selfz * _t0 + (axisX * _selfy - axisY * _selfx) * _t1));
        return dest;
    }

    public static java.nio.ByteBuffer rotateAxis_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer axis, int axisOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _axisBase = UnsafeOpsHolder.U.getLong(axis, UnsafeCopy.BB_ADDRESS_OFFSET) + axisOffset;
        Double3OpsKernelsAddress.rotateAxis_unsafe(_destBase, _srcBase, _axisBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer rotateAxis_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer axis, int axisOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxis_api_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _axisx = axis.getDouble(axisOffset);
        double _axisy = axis.getDouble(axisOffset + 8);
        double _axisz = axis.getDouble(axisOffset + 16);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t4 = java.lang.Math.fma(_axisz, _selfz, java.lang.Math.fma(_axisx, _selfx, _axisy * _selfy));
        double _t5 = java.lang.Math.fma(-_t4, _t0, _t4);
        dest.putDouble(destOffset, java.lang.Math.fma(_axisx, _t5, java.lang.Math.fma(_selfx, _t0, java.lang.Math.fma(_axisy, _selfz, -(_axisz * _selfy)) * _t1)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_axisy, _t5, java.lang.Math.fma(_selfy, _t0, java.lang.Math.fma(_axisz, _selfx, -(_axisx * _selfz)) * _t1)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_axisz, _t5, java.lang.Math.fma(_selfz, _t0, java.lang.Math.fma(_axisx, _selfy, -(_axisy * _selfx)) * _t1)));
        return dest;
    }

    /** {@code rotateAxis_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateAxis_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer axis, int axisOffset, double angle) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _axisx = axis.getDouble(axisOffset);
        double _axisy = axis.getDouble(axisOffset + 8);
        double _axisz = axis.getDouble(axisOffset + 16);
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t5 = (_axisz * _selfz + (_axisx * _selfx + _axisy * _selfy)) * (1 - _t0);
        dest.putDouble(destOffset, _axisx * _t5 + (_selfx * _t0 + (_axisy * _selfz - _axisz * _selfy) * _t1));
        dest.putDouble(destOffset + 8, _axisy * _t5 + (_selfy * _t0 + (_axisz * _selfx - _axisx * _selfz) * _t1));
        dest.putDouble(destOffset + 16, _axisz * _t5 + (_selfz * _t0 + (_axisx * _selfy - _axisy * _selfx) * _t1));
        return dest;
    }

    public static java.nio.ByteBuffer rotateAxisAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ, double pivotX, double pivotY, double pivotZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.rotateAxisAround_unsafe(_destBase, _srcBase, angle, axisX, axisY, axisZ, pivotX, pivotY, pivotZ);
        return dest;
    }

    public static java.nio.ByteBuffer rotateAxisAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ, double pivotX, double pivotY, double pivotZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxisAround_api_mulAdd(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ, pivotX, pivotY, pivotZ);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = angle * 0.5;
        double _t1 = Math.sinWithCos(_t0);
        double _t3 = _selfy - pivotY;
        double _t4 = _selfx - pivotX;
        double _t5 = _selfz - pivotZ;
        double _t6 = _t1 + _t1;
        double _t13 = _t6 * _t1;
        double _t14 = _t6 * Math.cosWithSin(_t0);
        double _t15 = axisY * _t13;
        double _t16 = axisZ * _t13;
        double _t17 = axisX * _t13;
        double _t18 = java.lang.Math.fma(axisX, _t3, -(axisY * _t4));
        double _t19 = java.lang.Math.fma(axisZ, _t4, -(axisX * _t5));
        double _t20 = java.lang.Math.fma(axisY, _t5, -(axisZ * _t3));
        dest.putDouble(destOffset, java.lang.Math.fma(_t18, _t15, java.lang.Math.fma(-_t19, _t16, java.lang.Math.fma(_t20, _t14, _selfx))));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t20, _t16, java.lang.Math.fma(-_t18, _t17, java.lang.Math.fma(_t19, _t14, _selfy))));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_t19, _t17, java.lang.Math.fma(-_t20, _t15, java.lang.Math.fma(_t18, _t14, _selfz))));
        return dest;
    }

    /** {@code rotateAxisAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateAxisAround_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double axisX, double axisY, double axisZ, double pivotX, double pivotY, double pivotZ) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = angle * 0.5;
        double _t1 = Math.sinWithCos(_t0);
        double _t3 = _selfy - pivotY;
        double _t4 = _selfx - pivotX;
        double _t5 = _selfz - pivotZ;
        double _t6 = _t1 + _t1;
        double _t13 = _t6 * _t1;
        double _t14 = _t6 * Math.cosWithSin(_t0);
        double _t15 = axisY * _t13;
        double _t16 = axisZ * _t13;
        double _t17 = axisX * _t13;
        double _t18 = axisX * _t3 - axisY * _t4;
        double _t19 = axisZ * _t4 - axisX * _t5;
        double _t20 = axisY * _t5 - axisZ * _t3;
        dest.putDouble(destOffset, _t18 * _t15 + (_t20 * _t14 + _selfx - _t19 * _t16));
        dest.putDouble(destOffset + 8, _t20 * _t16 + (_t19 * _t14 + _selfy - _t18 * _t17));
        dest.putDouble(destOffset + 16, _t19 * _t17 + (_t18 * _t14 + _selfz - _t20 * _t15));
        return dest;
    }

    public static java.nio.ByteBuffer rotateAxisAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer axis, int axisOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _axisBase = UnsafeOpsHolder.U.getLong(axis, UnsafeCopy.BB_ADDRESS_OFFSET) + axisOffset;
        long _pivotBase = UnsafeOpsHolder.U.getLong(pivot, UnsafeCopy.BB_ADDRESS_OFFSET) + pivotOffset;
        Double3OpsKernelsAddress.rotateAxisAround_unsafe(_destBase, _srcBase, _axisBase, _pivotBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer rotateAxisAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer axis, int axisOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxisAround_api_fma(dest, destOffset, src, srcOffset, axis, axisOffset, pivot, pivotOffset, angle);
        return rotateAxisAround_api_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset, pivot, pivotOffset, angle);
    }

    /** {@code rotateAxisAround_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateAxisAround_api_fma(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer axis, int axisOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        double _t0 = angle * 0.5;
        double _t1 = Math.sinWithCos(_t0);
        double _t6 = _t1 + _t1;
        double _t14 = _t6 * Math.cosWithSin(_t0);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _axisx = axis.getDouble(axisOffset);
        double _axisy = axis.getDouble(axisOffset + 8);
        double _axisz = axis.getDouble(axisOffset + 16);
        double _t3 = _selfy - pivot.getDouble(pivotOffset + 8);
        double _t4 = _selfx - pivot.getDouble(pivotOffset);
        double _t5 = _selfz - pivot.getDouble(pivotOffset + 16);
        double _t13 = _t6 * _t1;
        double _t15 = _axisy * _t13;
        double _t16 = _axisz * _t13;
        double _t17 = _axisx * _t13;
        double _t18 = java.lang.Math.fma(_axisx, _t3, -(_axisy * _t4));
        double _t19 = java.lang.Math.fma(_axisz, _t4, -(_axisx * _t5));
        double _t20 = java.lang.Math.fma(_axisy, _t5, -(_axisz * _t3));
        dest.putDouble(destOffset, java.lang.Math.fma(_t18, _t15, java.lang.Math.fma(-_t19, _t16, java.lang.Math.fma(_t20, _t14, _selfx))));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t20, _t16, java.lang.Math.fma(-_t18, _t17, java.lang.Math.fma(_t19, _t14, _selfy))));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_t19, _t17, java.lang.Math.fma(-_t20, _t15, java.lang.Math.fma(_t18, _t14, _selfz))));
        return dest;
    }

    /** {@code rotateAxisAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateAxisAround_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer axis, int axisOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        double _t0 = angle * 0.5;
        double _t1 = Math.sinWithCos(_t0);
        double _t6 = _t1 + _t1;
        double _t14 = _t6 * Math.cosWithSin(_t0);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _axisx = axis.getDouble(axisOffset);
        double _axisy = axis.getDouble(axisOffset + 8);
        double _axisz = axis.getDouble(axisOffset + 16);
        double _t3 = _selfy - pivot.getDouble(pivotOffset + 8);
        double _t4 = _selfx - pivot.getDouble(pivotOffset);
        double _t5 = _selfz - pivot.getDouble(pivotOffset + 16);
        double _t13 = _t6 * _t1;
        double _t15 = _axisy * _t13;
        double _t16 = _axisz * _t13;
        double _t17 = _axisx * _t13;
        double _t18 = _axisx * _t3 - _axisy * _t4;
        double _t19 = _axisz * _t4 - _axisx * _t5;
        double _t20 = _axisy * _t5 - _axisz * _t3;
        dest.putDouble(destOffset, _t18 * _t15 + (_t20 * _t14 + _selfx - _t19 * _t16));
        dest.putDouble(destOffset + 8, _t20 * _t16 + (_t19 * _t14 + _selfy - _t18 * _t17));
        dest.putDouble(destOffset + 16, _t19 * _t17 + (_t18 * _t14 + _selfz - _t20 * _t15));
        return dest;
    }

    public static java.nio.ByteBuffer rotateInverse_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double quatX, double quatY, double quatZ, double quatW) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.rotateInverse_unsafe(_destBase, _srcBase, quatX, quatY, quatZ, quatW);
        return dest;
    }

    public static java.nio.ByteBuffer rotateInverse_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double quatX, double quatY, double quatZ, double quatW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateInverse_api_mulAdd(dest, destOffset, src, srcOffset, quatX, quatY, quatZ, quatW);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t9 = 2.0 * java.lang.Math.fma(quatX, _selfz, -(quatZ * _selfx));
        double _t10 = 2.0 * java.lang.Math.fma(quatY, _selfx, -(quatX * _selfy));
        double _t11 = 2.0 * java.lang.Math.fma(quatZ, _selfy, -(quatY * _selfz));
        dest.putDouble(destOffset, java.lang.Math.fma(quatZ, _t9, java.lang.Math.fma(-quatY, _t10, java.lang.Math.fma(quatW, _t11, _selfx))));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(quatX, _t10, java.lang.Math.fma(-quatZ, _t11, java.lang.Math.fma(quatW, _t9, _selfy))));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(quatY, _t11, java.lang.Math.fma(-quatX, _t9, java.lang.Math.fma(quatW, _t10, _selfz))));
        return dest;
    }

    /** {@code rotateInverse_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateInverse_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double quatX, double quatY, double quatZ, double quatW) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t9 = 2.0 * (quatX * _selfz - quatZ * _selfx);
        double _t10 = 2.0 * (quatY * _selfx - quatX * _selfy);
        double _t11 = 2.0 * (quatZ * _selfy - quatY * _selfz);
        dest.putDouble(destOffset, quatZ * _t9 + (quatW * _t11 + _selfx - quatY * _t10));
        dest.putDouble(destOffset + 8, quatX * _t10 + (quatW * _t9 + _selfy - quatZ * _t11));
        dest.putDouble(destOffset + 16, quatY * _t11 + (quatW * _t10 + _selfz - quatX * _t9));
        return dest;
    }

    public static java.nio.ByteBuffer rotateInverse_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer quat, int quatOffset) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _quatBase = UnsafeOpsHolder.U.getLong(quat, UnsafeCopy.BB_ADDRESS_OFFSET) + quatOffset;
        Double3OpsKernelsAddress.rotateInverse_unsafe(_destBase, _srcBase, _quatBase);
        return dest;
    }

    public static java.nio.ByteBuffer rotateInverse_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer quat, int quatOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateInverse_api_mulAdd(dest, destOffset, src, srcOffset, quat, quatOffset);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _quatx = quat.getDouble(quatOffset);
        double _quaty = quat.getDouble(quatOffset + 8);
        double _quatz = quat.getDouble(quatOffset + 16);
        double _quatw = quat.getDouble(quatOffset + 24);
        double _t9 = 2.0 * java.lang.Math.fma(_quatx, _selfz, -(_quatz * _selfx));
        double _t10 = 2.0 * java.lang.Math.fma(_quaty, _selfx, -(_quatx * _selfy));
        double _t11 = 2.0 * java.lang.Math.fma(_quatz, _selfy, -(_quaty * _selfz));
        dest.putDouble(destOffset, java.lang.Math.fma(_quatz, _t9, java.lang.Math.fma(-_quaty, _t10, java.lang.Math.fma(_quatw, _t11, _selfx))));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_quatx, _t10, java.lang.Math.fma(-_quatz, _t11, java.lang.Math.fma(_quatw, _t9, _selfy))));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_quaty, _t11, java.lang.Math.fma(-_quatx, _t9, java.lang.Math.fma(_quatw, _t10, _selfz))));
        return dest;
    }

    /** {@code rotateInverse_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateInverse_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer quat, int quatOffset) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _quatx = quat.getDouble(quatOffset);
        double _quaty = quat.getDouble(quatOffset + 8);
        double _quatz = quat.getDouble(quatOffset + 16);
        double _quatw = quat.getDouble(quatOffset + 24);
        double _t9 = 2.0 * (_quatx * _selfz - _quatz * _selfx);
        double _t10 = 2.0 * (_quaty * _selfx - _quatx * _selfy);
        double _t11 = 2.0 * (_quatz * _selfy - _quaty * _selfz);
        dest.putDouble(destOffset, _quatz * _t9 + (_quatw * _t11 + _selfx - _quaty * _t10));
        dest.putDouble(destOffset + 8, _quatx * _t10 + (_quatw * _t9 + _selfy - _quatz * _t11));
        dest.putDouble(destOffset + 16, _quaty * _t11 + (_quatw * _t10 + _selfz - _quatx * _t9));
        return dest;
    }

    public static java.nio.ByteBuffer rotateX_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.rotateX_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer rotateX_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t0 = Math.cosWithSin(angle);
            double _t1 = Math.sinWithCos(angle);
            dest.putDouble(destOffset, _selfx);
            dest.putDouble(destOffset + 8, java.lang.Math.fma(_selfy, _t0, -(_selfz * _t1)));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(_selfy, _t1, _selfz * _t0));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t0 = Math.cosWithSin(angle);
            double _t1 = Math.sinWithCos(angle);
            dest.putDouble(destOffset, _selfx);
            dest.putDouble(destOffset + 8, _selfy * _t0 - _selfz * _t1);
            dest.putDouble(destOffset + 16, _selfy * _t1 + _selfz * _t0);
            return dest;
        }
    }

    public static java.nio.ByteBuffer rotateXAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double pivotY, double pivotZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.rotateXAround_unsafe(_destBase, _srcBase, angle, pivotY, pivotZ);
        return dest;
    }

    public static java.nio.ByteBuffer rotateXAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double pivotY, double pivotZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t0 = angle * 0.5;
            double _t1 = Math.sinWithCos(_t0);
            double _t3 = _selfy - pivotY;
            double _t5 = _t1 + _t1;
            double _t6 = pivotZ - _selfz;
            double _t7 = _t5 * _t1;
            double _t8 = _t5 * Math.cosWithSin(_t0);
            dest.putDouble(destOffset, _selfx);
            dest.putDouble(destOffset + 8, java.lang.Math.fma(-_t3, _t7, java.lang.Math.fma(_t6, _t8, _selfy)));
            dest.putDouble(destOffset + 16, java.lang.Math.fma(_t3, _t8, java.lang.Math.fma(_t6, _t7, _selfz)));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t0 = angle * 0.5;
            double _t1 = Math.sinWithCos(_t0);
            double _t3 = _selfy - pivotY;
            double _t5 = _t1 + _t1;
            double _t6 = pivotZ - _selfz;
            double _t7 = _t5 * _t1;
            double _t8 = _t5 * Math.cosWithSin(_t0);
            dest.putDouble(destOffset, _selfx);
            dest.putDouble(destOffset + 8, _t6 * _t8 + _selfy - _t3 * _t7);
            dest.putDouble(destOffset + 16, _t3 * _t8 + (_t6 * _t7 + _selfz));
            return dest;
        }
    }

    public static java.nio.ByteBuffer rotateXAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _pivotBase = UnsafeOpsHolder.U.getLong(pivot, UnsafeCopy.BB_ADDRESS_OFFSET) + pivotOffset;
        Double3OpsKernelsAddress.rotateXAround_unsafe(_destBase, _srcBase, _pivotBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer rotateXAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateXAround_api_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = angle * 0.5;
        double _t1 = Math.sinWithCos(_t0);
        double _t3 = _selfy - pivot.getDouble(pivotOffset + 8);
        double _t5 = _t1 + _t1;
        double _t6 = pivot.getDouble(pivotOffset + 16) - _selfz;
        double _t7 = _t5 * _t1;
        double _t8 = _t5 * Math.cosWithSin(_t0);
        dest.putDouble(destOffset, _selfx);
        dest.putDouble(destOffset + 8, java.lang.Math.fma(-_t3, _t7, java.lang.Math.fma(_t6, _t8, _selfy)));
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_t3, _t8, java.lang.Math.fma(_t6, _t7, _selfz)));
        return dest;
    }

    /** {@code rotateXAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateXAround_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = angle * 0.5;
        double _t1 = Math.sinWithCos(_t0);
        double _t3 = _selfy - pivot.getDouble(pivotOffset + 8);
        double _t5 = _t1 + _t1;
        double _t6 = pivot.getDouble(pivotOffset + 16) - _selfz;
        double _t7 = _t5 * _t1;
        double _t8 = _t5 * Math.cosWithSin(_t0);
        dest.putDouble(destOffset, _selfx);
        dest.putDouble(destOffset + 8, _t6 * _t8 + _selfy - _t3 * _t7);
        dest.putDouble(destOffset + 16, _t3 * _t8 + (_t6 * _t7 + _selfz));
        return dest;
    }

    public static java.nio.ByteBuffer rotateY_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.rotateY_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer rotateY_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t0 = Math.cosWithSin(angle);
            double _t1 = Math.sinWithCos(angle);
            dest.putDouble(destOffset, java.lang.Math.fma(_selfx, _t0, _selfz * _t1));
            dest.putDouble(destOffset + 8, _selfy);
            dest.putDouble(destOffset + 16, java.lang.Math.fma(_selfz, _t0, -(_selfx * _t1)));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t0 = Math.cosWithSin(angle);
            double _t1 = Math.sinWithCos(angle);
            dest.putDouble(destOffset, _selfx * _t0 + _selfz * _t1);
            dest.putDouble(destOffset + 8, _selfy);
            dest.putDouble(destOffset + 16, _selfz * _t0 - _selfx * _t1);
            return dest;
        }
    }

    public static java.nio.ByteBuffer rotateYAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double pivotX, double pivotZ) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.rotateYAround_unsafe(_destBase, _srcBase, angle, pivotX, pivotZ);
        return dest;
    }

    public static java.nio.ByteBuffer rotateYAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double pivotX, double pivotZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t0 = angle * 0.5;
            double _t1 = Math.sinWithCos(_t0);
            double _t3 = _selfz - pivotZ;
            double _t5 = _t1 + _t1;
            double _t6 = pivotX - _selfx;
            double _t7 = _t5 * Math.cosWithSin(_t0);
            double _t8 = _t5 * _t1;
            dest.putDouble(destOffset, java.lang.Math.fma(_t3, _t7, java.lang.Math.fma(_t6, _t8, _selfx)));
            dest.putDouble(destOffset + 8, _selfy);
            dest.putDouble(destOffset + 16, java.lang.Math.fma(_t6, _t7, java.lang.Math.fma(-_t3, _t8, _selfz)));
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t0 = angle * 0.5;
            double _t1 = Math.sinWithCos(_t0);
            double _t3 = _selfz - pivotZ;
            double _t5 = _t1 + _t1;
            double _t6 = pivotX - _selfx;
            double _t7 = _t5 * Math.cosWithSin(_t0);
            double _t8 = _t5 * _t1;
            dest.putDouble(destOffset, _t3 * _t7 + (_t6 * _t8 + _selfx));
            dest.putDouble(destOffset + 8, _selfy);
            dest.putDouble(destOffset + 16, _t6 * _t7 + (_selfz - _t3 * _t8));
            return dest;
        }
    }

    public static java.nio.ByteBuffer rotateYAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _pivotBase = UnsafeOpsHolder.U.getLong(pivot, UnsafeCopy.BB_ADDRESS_OFFSET) + pivotOffset;
        Double3OpsKernelsAddress.rotateYAround_unsafe(_destBase, _srcBase, _pivotBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer rotateYAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateYAround_api_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = angle * 0.5;
        double _t1 = Math.sinWithCos(_t0);
        double _t3 = _selfz - pivot.getDouble(pivotOffset + 16);
        double _t5 = _t1 + _t1;
        double _t6 = pivot.getDouble(pivotOffset) - _selfx;
        double _t7 = _t5 * Math.cosWithSin(_t0);
        double _t8 = _t5 * _t1;
        dest.putDouble(destOffset, java.lang.Math.fma(_t3, _t7, java.lang.Math.fma(_t6, _t8, _selfx)));
        dest.putDouble(destOffset + 8, _selfy);
        dest.putDouble(destOffset + 16, java.lang.Math.fma(_t6, _t7, java.lang.Math.fma(-_t3, _t8, _selfz)));
        return dest;
    }

    /** {@code rotateYAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateYAround_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = angle * 0.5;
        double _t1 = Math.sinWithCos(_t0);
        double _t3 = _selfz - pivot.getDouble(pivotOffset + 16);
        double _t5 = _t1 + _t1;
        double _t6 = pivot.getDouble(pivotOffset) - _selfx;
        double _t7 = _t5 * Math.cosWithSin(_t0);
        double _t8 = _t5 * _t1;
        dest.putDouble(destOffset, _t3 * _t7 + (_t6 * _t8 + _selfx));
        dest.putDouble(destOffset + 8, _selfy);
        dest.putDouble(destOffset + 16, _t6 * _t7 + (_selfz - _t3 * _t8));
        return dest;
    }

    public static java.nio.ByteBuffer rotateZ_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.rotateZ_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer rotateZ_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t0 = Math.cosWithSin(angle);
            double _t1 = Math.sinWithCos(angle);
            dest.putDouble(destOffset, java.lang.Math.fma(_selfx, _t0, -(_selfy * _t1)));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(_selfx, _t1, _selfy * _t0));
            dest.putDouble(destOffset + 16, _selfz);
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t0 = Math.cosWithSin(angle);
            double _t1 = Math.sinWithCos(angle);
            dest.putDouble(destOffset, _selfx * _t0 - _selfy * _t1);
            dest.putDouble(destOffset + 8, _selfx * _t1 + _selfy * _t0);
            dest.putDouble(destOffset + 16, _selfz);
            return dest;
        }
    }

    public static java.nio.ByteBuffer rotateZAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        Double3OpsKernelsAddress.rotateZAround_unsafe(_destBase, _srcBase, angle, pivotX, pivotY);
        return dest;
    }

    public static java.nio.ByteBuffer rotateZAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, double angle, double pivotX, double pivotY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t0 = angle * 0.5;
            double _t1 = Math.sinWithCos(_t0);
            double _t3 = _selfx - pivotX;
            double _t5 = _t1 + _t1;
            double _t6 = pivotY - _selfy;
            double _t7 = _t5 * _t1;
            double _t8 = _t5 * Math.cosWithSin(_t0);
            dest.putDouble(destOffset, java.lang.Math.fma(-_t3, _t7, java.lang.Math.fma(_t6, _t8, _selfx)));
            dest.putDouble(destOffset + 8, java.lang.Math.fma(_t3, _t8, java.lang.Math.fma(_t6, _t7, _selfy)));
            dest.putDouble(destOffset + 16, _selfz);
            return dest;
        } else {
            double _selfx = src.getDouble(srcOffset);
            double _selfy = src.getDouble(srcOffset + 8);
            double _selfz = src.getDouble(srcOffset + 16);
            double _t0 = angle * 0.5;
            double _t1 = Math.sinWithCos(_t0);
            double _t3 = _selfx - pivotX;
            double _t5 = _t1 + _t1;
            double _t6 = pivotY - _selfy;
            double _t7 = _t5 * _t1;
            double _t8 = _t5 * Math.cosWithSin(_t0);
            dest.putDouble(destOffset, _t6 * _t8 + _selfx - _t3 * _t7);
            dest.putDouble(destOffset + 8, _t3 * _t8 + (_t6 * _t7 + _selfy));
            dest.putDouble(destOffset + 16, _selfz);
            return dest;
        }
    }

    public static java.nio.ByteBuffer rotateZAround_unsafe(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        long _destBase = UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset;
        long _srcBase = UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset;
        long _pivotBase = UnsafeOpsHolder.U.getLong(pivot, UnsafeCopy.BB_ADDRESS_OFFSET) + pivotOffset;
        Double3OpsKernelsAddress.rotateZAround_unsafe(_destBase, _srcBase, _pivotBase, angle);
        return dest;
    }

    public static java.nio.ByteBuffer rotateZAround_api(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateZAround_api_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = angle * 0.5;
        double _t1 = Math.sinWithCos(_t0);
        double _t3 = _selfx - pivot.getDouble(pivotOffset);
        double _t5 = _t1 + _t1;
        double _t6 = pivot.getDouble(pivotOffset + 8) - _selfy;
        double _t7 = _t5 * _t1;
        double _t8 = _t5 * Math.cosWithSin(_t0);
        dest.putDouble(destOffset, java.lang.Math.fma(-_t3, _t7, java.lang.Math.fma(_t6, _t8, _selfx)));
        dest.putDouble(destOffset + 8, java.lang.Math.fma(_t3, _t8, java.lang.Math.fma(_t6, _t7, _selfy)));
        dest.putDouble(destOffset + 16, _selfz);
        return dest;
    }

    /** {@code rotateZAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.nio.ByteBuffer rotateZAround_api_mulAdd(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, double angle) {
        double _selfx = src.getDouble(srcOffset);
        double _selfy = src.getDouble(srcOffset + 8);
        double _selfz = src.getDouble(srcOffset + 16);
        double _t0 = angle * 0.5;
        double _t1 = Math.sinWithCos(_t0);
        double _t3 = _selfx - pivot.getDouble(pivotOffset);
        double _t5 = _t1 + _t1;
        double _t6 = pivot.getDouble(pivotOffset + 8) - _selfy;
        double _t7 = _t5 * _t1;
        double _t8 = _t5 * Math.cosWithSin(_t0);
        dest.putDouble(destOffset, _t6 * _t8 + _selfx - _t3 * _t7);
        dest.putDouble(destOffset + 8, _t3 * _t8 + (_t6 * _t7 + _selfy));
        dest.putDouble(destOffset + 16, _selfz);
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

    /** Low part of a * (b*c - d*e), including the rounding of the corrected minor. */
    private static double detCold_termError(double a, double b, double c, double d, double e, double minor, double term) {
        double p = b * c, q = d * e, diff = p - q;
        double low = detCold_low(b, c, d, e, p, q, diff);
        return a * detCold_sumError(diff, low, minor) + detCold_productError(a, minor, term);
    }

    /** Recover the errors of all three minors, their multiplications and both additions.
     * Each float input widens exactly before the first product. */
    private static double detCold(double a, double b, double c, double d, double e, double f, double g, double h, double i) {
        double u = detCold(e, f, h, i), v = detCold(f, d, i, g), w = detCold(d, e, g, h);
        double x = a * u, y = b * v, z = c * w;
        double xy = x + y, sum = xy + z;
        double low = detCold_termError(a, e, i, f, h, u, x)
                + (detCold_termError(b, f, g, d, i, v, y) + detCold_sumError(x, y, xy))
                + (detCold_termError(c, d, h, e, g, w, z) + detCold_sumError(xy, z, sum));
        return sum + low;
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
