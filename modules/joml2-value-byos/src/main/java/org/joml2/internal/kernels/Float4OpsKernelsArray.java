// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link Float4Ops} whose leading storage
 * parameter is a {@code float[]} array. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code Float4Ops}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class Float4OpsKernelsArray {
    private Float4OpsKernelsArray() {}

    public static float[] add_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = otherX + src[srcOffset];
        dest[destOffset + 1] = otherY + _selfy;
        dest[destOffset + 2] = otherZ + _selfz;
        dest[destOffset + 3] = otherW + _selfw;
        return dest;
    }

    public static float[] add_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        dest[destOffset] = other[otherOffset] + src[srcOffset];
        dest[destOffset + 1] = _othery + _selfy;
        dest[destOffset + 2] = _otherz + _selfz;
        dest[destOffset + 3] = _otherw + _selfw;
        return dest;
    }

    public static float[] div_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float scalar) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = src[srcOffset] / scalar;
        dest[destOffset + 1] = _selfy / scalar;
        dest[destOffset + 2] = _selfz / scalar;
        dest[destOffset + 3] = _selfw / scalar;
        return dest;
    }

    public static float[] div_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = src[srcOffset] / otherX;
        dest[destOffset + 1] = _selfy / otherY;
        dest[destOffset + 2] = _selfz / otherZ;
        dest[destOffset + 3] = _selfw / otherW;
        return dest;
    }

    public static float[] div_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        dest[destOffset] = src[srcOffset] / other[otherOffset];
        dest[destOffset + 1] = _selfy / _othery;
        dest[destOffset + 2] = _selfz / _otherz;
        dest[destOffset + 3] = _selfw / _otherw;
        return dest;
    }

    public static float[] fma_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float b, float cX, float cY, float cZ, float cW) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            dest[destOffset] = java.lang.Math.fma(src[srcOffset], b, cX);
            dest[destOffset + 1] = java.lang.Math.fma(_selfy, b, cY);
            dest[destOffset + 2] = java.lang.Math.fma(_selfz, b, cZ);
            dest[destOffset + 3] = java.lang.Math.fma(_selfw, b, cW);
            return dest;
        } else {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            dest[destOffset] = src[srcOffset] * b + cX;
            dest[destOffset + 1] = _selfy * b + cY;
            dest[destOffset + 2] = _selfz * b + cZ;
            dest[destOffset + 3] = _selfw * b + cW;
            return dest;
        }
    }

    public static float[] fma_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] c, int cOffset, float b) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _cy = c[cOffset + 1];
            float _cz = c[cOffset + 2];
            float _cw = c[cOffset + 3];
            dest[destOffset] = java.lang.Math.fma(src[srcOffset], b, c[cOffset]);
            dest[destOffset + 1] = java.lang.Math.fma(_selfy, b, _cy);
            dest[destOffset + 2] = java.lang.Math.fma(_selfz, b, _cz);
            dest[destOffset + 3] = java.lang.Math.fma(_selfw, b, _cw);
            return dest;
        } else {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _cy = c[cOffset + 1];
            float _cz = c[cOffset + 2];
            float _cw = c[cOffset + 3];
            dest[destOffset] = src[srcOffset] * b + c[cOffset];
            dest[destOffset + 1] = _selfy * b + _cy;
            dest[destOffset + 2] = _selfz * b + _cz;
            dest[destOffset + 3] = _selfw * b + _cw;
            return dest;
        }
    }

    public static float[] fma_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] b, int bOffset, float[] c, int cOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _by = b[bOffset + 1];
            float _bz = b[bOffset + 2];
            float _bw = b[bOffset + 3];
            float _cy = c[cOffset + 1];
            float _cz = c[cOffset + 2];
            float _cw = c[cOffset + 3];
            dest[destOffset] = java.lang.Math.fma(src[srcOffset], b[bOffset], c[cOffset]);
            dest[destOffset + 1] = java.lang.Math.fma(_selfy, _by, _cy);
            dest[destOffset + 2] = java.lang.Math.fma(_selfz, _bz, _cz);
            dest[destOffset + 3] = java.lang.Math.fma(_selfw, _bw, _cw);
            return dest;
        } else {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _by = b[bOffset + 1];
            float _bz = b[bOffset + 2];
            float _bw = b[bOffset + 3];
            float _cy = c[cOffset + 1];
            float _cz = c[cOffset + 2];
            float _cw = c[cOffset + 3];
            dest[destOffset] = src[srcOffset] * b[bOffset] + c[cOffset];
            dest[destOffset + 1] = _selfy * _by + _cy;
            dest[destOffset + 2] = _selfz * _bz + _cz;
            dest[destOffset + 3] = _selfw * _bw + _cw;
            return dest;
        }
    }

    public static float[] mul_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float scalar) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = scalar * src[srcOffset];
        dest[destOffset + 1] = scalar * _selfy;
        dest[destOffset + 2] = scalar * _selfz;
        dest[destOffset + 3] = scalar * _selfw;
        return dest;
    }

    public static float[] mul_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = otherX * src[srcOffset];
        dest[destOffset + 1] = otherY * _selfy;
        dest[destOffset + 2] = otherZ * _selfz;
        dest[destOffset + 3] = otherW * _selfw;
        return dest;
    }

    public static float[] mul_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        dest[destOffset] = other[otherOffset] * src[srcOffset];
        dest[destOffset + 1] = _othery * _selfy;
        dest[destOffset + 2] = _otherz * _selfz;
        dest[destOffset + 3] = _otherw * _selfw;
        return dest;
    }

    public static float[] negate_scalar(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = -src[srcOffset];
        dest[destOffset + 1] = -_selfy;
        dest[destOffset + 2] = -_selfz;
        dest[destOffset + 3] = -_selfw;
        return dest;
    }

    public static float[] sub_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = src[srcOffset] - otherX;
        dest[destOffset + 1] = _selfy - otherY;
        dest[destOffset + 2] = _selfz - otherZ;
        dest[destOffset + 3] = _selfw - otherW;
        return dest;
    }

    public static float[] sub_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        dest[destOffset] = src[srcOffset] - other[otherOffset];
        dest[destOffset + 1] = _selfy - _othery;
        dest[destOffset + 2] = _selfz - _otherz;
        dest[destOffset + 3] = _selfw - _otherw;
        return dest;
    }

    public static float[] set_scalar(float[] dest, int destOffset, float[] v, int vOffset) {
        float _vy = v[vOffset + 1];
        float _vz = v[vOffset + 2];
        float _vw = v[vOffset + 3];
        dest[destOffset] = v[vOffset];
        dest[destOffset + 1] = _vy;
        dest[destOffset + 2] = _vz;
        dest[destOffset + 3] = _vw;
        return dest;
    }

    public static float[] set_scalar(float[] dest, int destOffset, float s) {
        dest[destOffset] = s;
        dest[destOffset + 1] = s;
        dest[destOffset + 2] = s;
        dest[destOffset + 3] = s;
        return dest;
    }

    public static float[] makeZero_scalar(float[] dest, int destOffset) {
        dest[destOffset] = 0.0f;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = 0.0f;
        return dest;
    }

    public static float[] bezier_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] p1, int p1Offset, float[] p2, int p2Offset, float[] p3, int p3Offset, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return bezier_scalar_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        return bezier_scalar_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
    }

    /** {@code bezier_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] bezier_scalar_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] p1, int p1Offset, float[] p2, int p2Offset, float[] p3, int p3Offset, float t) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _p1y = p1[p1Offset + 1];
        float _p1z = p1[p1Offset + 2];
        float _p1w = p1[p1Offset + 3];
        float _p2y = p2[p2Offset + 1];
        float _p2z = p2[p2Offset + 2];
        float _p2w = p2[p2Offset + 3];
        float _p3y = p3[p3Offset + 1];
        float _p3z = p3[p3Offset + 2];
        float _p3w = p3[p3Offset + 3];
        float _t0 = 1.0f - t;
        float _t3 = t * t * t;
        float _t4 = _t0 * 3.0f * t;
        float _t6 = _t0 * _t0 * _t0;
        dest[destOffset] = java.lang.Math.fma(java.lang.Math.fma(t, p2[p2Offset], p1[p1Offset] * _t0), _t4, java.lang.Math.fma(p3[p3Offset], _t3, src[srcOffset] * _t6));
        dest[destOffset + 1] = java.lang.Math.fma(java.lang.Math.fma(t, _p2y, _p1y * _t0), _t4, java.lang.Math.fma(_p3y, _t3, _selfy * _t6));
        dest[destOffset + 2] = java.lang.Math.fma(java.lang.Math.fma(t, _p2z, _p1z * _t0), _t4, java.lang.Math.fma(_p3z, _t3, _selfz * _t6));
        dest[destOffset + 3] = java.lang.Math.fma(java.lang.Math.fma(t, _p2w, _p1w * _t0), _t4, java.lang.Math.fma(_p3w, _t3, _selfw * _t6));
        return dest;
    }

    /** {@code bezier_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] bezier_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] p1, int p1Offset, float[] p2, int p2Offset, float[] p3, int p3Offset, float t) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _p1y = p1[p1Offset + 1];
        float _p1z = p1[p1Offset + 2];
        float _p1w = p1[p1Offset + 3];
        float _p2y = p2[p2Offset + 1];
        float _p2z = p2[p2Offset + 2];
        float _p2w = p2[p2Offset + 3];
        float _p3y = p3[p3Offset + 1];
        float _p3z = p3[p3Offset + 2];
        float _p3w = p3[p3Offset + 3];
        float _t0 = 1.0f - t;
        float _t3 = t * t * t;
        float _t4 = _t0 * 3.0f * t;
        float _t6 = _t0 * _t0 * _t0;
        dest[destOffset] = (t * p2[p2Offset] + p1[p1Offset] * _t0) * _t4 + (p3[p3Offset] * _t3 + src[srcOffset] * _t6);
        dest[destOffset + 1] = (t * _p2y + _p1y * _t0) * _t4 + (_p3y * _t3 + _selfy * _t6);
        dest[destOffset + 2] = (t * _p2z + _p1z * _t0) * _t4 + (_p3z * _t3 + _selfz * _t6);
        dest[destOffset + 3] = (t * _p2w + _p1w * _t0) * _t4 + (_p3w * _t3 + _selfw * _t6);
        return dest;
    }

    public static float[] bezier2_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] p1, int p1Offset, float[] p2, int p2Offset, float t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return bezier2_scalar_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, t);
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _p1y = p1[p1Offset + 1];
        float _p1z = p1[p1Offset + 2];
        float _p1w = p1[p1Offset + 3];
        float _p2y = p2[p2Offset + 1];
        float _p2z = p2[p2Offset + 2];
        float _p2w = p2[p2Offset + 3];
        float _t0 = t * t;
        float _t1 = 1.0f - t;
        float _t3 = (t + t) * _t1;
        float _t4 = _t1 * _t1;
        dest[destOffset] = java.lang.Math.fma(p2[p2Offset], _t0, java.lang.Math.fma(p1[p1Offset], _t3, src[srcOffset] * _t4));
        dest[destOffset + 1] = java.lang.Math.fma(_p2y, _t0, java.lang.Math.fma(_p1y, _t3, _selfy * _t4));
        dest[destOffset + 2] = java.lang.Math.fma(_p2z, _t0, java.lang.Math.fma(_p1z, _t3, _selfz * _t4));
        dest[destOffset + 3] = java.lang.Math.fma(_p2w, _t0, java.lang.Math.fma(_p1w, _t3, _selfw * _t4));
        return dest;
    }

    /** {@code bezier2_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] bezier2_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] p1, int p1Offset, float[] p2, int p2Offset, float t) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _p1y = p1[p1Offset + 1];
        float _p1z = p1[p1Offset + 2];
        float _p1w = p1[p1Offset + 3];
        float _p2y = p2[p2Offset + 1];
        float _p2z = p2[p2Offset + 2];
        float _p2w = p2[p2Offset + 3];
        float _t0 = t * t;
        float _t1 = 1.0f - t;
        float _t3 = (t + t) * _t1;
        float _t4 = _t1 * _t1;
        dest[destOffset] = p2[p2Offset] * _t0 + (p1[p1Offset] * _t3 + src[srcOffset] * _t4);
        dest[destOffset + 1] = _p2y * _t0 + (_p1y * _t3 + _selfy * _t4);
        dest[destOffset + 2] = _p2z * _t0 + (_p1z * _t3 + _selfz * _t4);
        dest[destOffset + 3] = _p2w * _t0 + (_p1w * _t3 + _selfw * _t4);
        return dest;
    }

    public static float[] bezier2Tangent_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float p1X, float p1Y, float p1Z, float p1W, float p2X, float p2Y, float p2Z, float p2W, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _t0 = t + t;
            float _t1 = java.lang.Math.fma(-2.0f, t, 2.0f);
            dest[destOffset] = java.lang.Math.fma(_t1, p1X - src[srcOffset], (p2X - p1X) * _t0);
            dest[destOffset + 1] = java.lang.Math.fma(_t1, p1Y - _selfy, (p2Y - p1Y) * _t0);
            dest[destOffset + 2] = java.lang.Math.fma(_t1, p1Z - _selfz, (p2Z - p1Z) * _t0);
            dest[destOffset + 3] = java.lang.Math.fma(_t1, p1W - _selfw, (p2W - p1W) * _t0);
            return dest;
        } else {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _t0 = t + t;
            float _t1 = 2.0f * (1 - t);
            dest[destOffset] = _t1 * (p1X - src[srcOffset]) + (p2X - p1X) * _t0;
            dest[destOffset + 1] = _t1 * (p1Y - _selfy) + (p2Y - p1Y) * _t0;
            dest[destOffset + 2] = _t1 * (p1Z - _selfz) + (p2Z - p1Z) * _t0;
            dest[destOffset + 3] = _t1 * (p1W - _selfw) + (p2W - p1W) * _t0;
            return dest;
        }
    }

    public static float[] bezier2Tangent_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] p1, int p1Offset, float[] p2, int p2Offset, float t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return bezier2Tangent_scalar_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, t);
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _p1x = p1[p1Offset];
        float _p1y = p1[p1Offset + 1];
        float _p1z = p1[p1Offset + 2];
        float _p1w = p1[p1Offset + 3];
        float _p2y = p2[p2Offset + 1];
        float _p2z = p2[p2Offset + 2];
        float _p2w = p2[p2Offset + 3];
        float _t0 = t + t;
        float _t1 = java.lang.Math.fma(-2.0f, t, 2.0f);
        dest[destOffset] = java.lang.Math.fma(_t1, _p1x - src[srcOffset], (p2[p2Offset] - _p1x) * _t0);
        dest[destOffset + 1] = java.lang.Math.fma(_t1, _p1y - _selfy, (_p2y - _p1y) * _t0);
        dest[destOffset + 2] = java.lang.Math.fma(_t1, _p1z - _selfz, (_p2z - _p1z) * _t0);
        dest[destOffset + 3] = java.lang.Math.fma(_t1, _p1w - _selfw, (_p2w - _p1w) * _t0);
        return dest;
    }

    /** {@code bezier2Tangent_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] bezier2Tangent_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] p1, int p1Offset, float[] p2, int p2Offset, float t) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _p1x = p1[p1Offset];
        float _p1y = p1[p1Offset + 1];
        float _p1z = p1[p1Offset + 2];
        float _p1w = p1[p1Offset + 3];
        float _p2y = p2[p2Offset + 1];
        float _p2z = p2[p2Offset + 2];
        float _p2w = p2[p2Offset + 3];
        float _t0 = t + t;
        float _t1 = 2.0f * (1 - t);
        dest[destOffset] = _t1 * (_p1x - src[srcOffset]) + (p2[p2Offset] - _p1x) * _t0;
        dest[destOffset + 1] = _t1 * (_p1y - _selfy) + (_p2y - _p1y) * _t0;
        dest[destOffset + 2] = _t1 * (_p1z - _selfz) + (_p2z - _p1z) * _t0;
        dest[destOffset + 3] = _t1 * (_p1w - _selfw) + (_p2w - _p1w) * _t0;
        return dest;
    }

    public static float[] bezierTangent_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float p1X, float p1Y, float p1Z, float p1W, float p2X, float p2Y, float p2Z, float p2W, float p3X, float p3Y, float p3Z, float p3W, float t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return bezierTangent_scalar_mulAdd(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p1W, p2X, p2Y, p2Z, p2W, p3X, p3Y, p3Z, p3W, t);
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t1 = 1.0f - t;
        float _t2 = 3.0f * t * t;
        float _t5 = 6.0f * t * _t1;
        float _t6 = 3.0f * _t1 * _t1;
        dest[destOffset] = java.lang.Math.fma(p3X - p2X, _t2, java.lang.Math.fma(p1X - src[srcOffset], _t6, (p2X - p1X) * _t5));
        dest[destOffset + 1] = java.lang.Math.fma(p3Y - p2Y, _t2, java.lang.Math.fma(p1Y - _selfy, _t6, (p2Y - p1Y) * _t5));
        dest[destOffset + 2] = java.lang.Math.fma(p3Z - p2Z, _t2, java.lang.Math.fma(p1Z - _selfz, _t6, (p2Z - p1Z) * _t5));
        dest[destOffset + 3] = java.lang.Math.fma(p3W - p2W, _t2, java.lang.Math.fma(p1W - _selfw, _t6, (p2W - p1W) * _t5));
        return dest;
    }

    /** {@code bezierTangent_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] bezierTangent_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float p1X, float p1Y, float p1Z, float p1W, float p2X, float p2Y, float p2Z, float p2W, float p3X, float p3Y, float p3Z, float p3W, float t) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t1 = 1.0f - t;
        float _t2 = 3.0f * t * t;
        float _t5 = 6.0f * t * _t1;
        float _t6 = 3.0f * _t1 * _t1;
        dest[destOffset] = (p3X - p2X) * _t2 + ((p1X - src[srcOffset]) * _t6 + (p2X - p1X) * _t5);
        dest[destOffset + 1] = (p3Y - p2Y) * _t2 + ((p1Y - _selfy) * _t6 + (p2Y - p1Y) * _t5);
        dest[destOffset + 2] = (p3Z - p2Z) * _t2 + ((p1Z - _selfz) * _t6 + (p2Z - p1Z) * _t5);
        dest[destOffset + 3] = (p3W - p2W) * _t2 + ((p1W - _selfw) * _t6 + (p2W - p1W) * _t5);
        return dest;
    }

    public static float[] bezierTangent_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] p1, int p1Offset, float[] p2, int p2Offset, float[] p3, int p3Offset, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return bezierTangent_scalar_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        return bezierTangent_scalar_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
    }

    /** {@code bezierTangent_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] bezierTangent_scalar_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] p1, int p1Offset, float[] p2, int p2Offset, float[] p3, int p3Offset, float t) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _p1x = p1[p1Offset];
        float _p1y = p1[p1Offset + 1];
        float _p1z = p1[p1Offset + 2];
        float _p1w = p1[p1Offset + 3];
        float _p2x = p2[p2Offset];
        float _p2y = p2[p2Offset + 1];
        float _p2z = p2[p2Offset + 2];
        float _p2w = p2[p2Offset + 3];
        float _p3y = p3[p3Offset + 1];
        float _p3z = p3[p3Offset + 2];
        float _p3w = p3[p3Offset + 3];
        float _t1 = 1.0f - t;
        float _t2 = 3.0f * t * t;
        float _t5 = 6.0f * t * _t1;
        float _t6 = 3.0f * _t1 * _t1;
        dest[destOffset] = java.lang.Math.fma(p3[p3Offset] - _p2x, _t2, java.lang.Math.fma(_p1x - src[srcOffset], _t6, (_p2x - _p1x) * _t5));
        dest[destOffset + 1] = java.lang.Math.fma(_p3y - _p2y, _t2, java.lang.Math.fma(_p1y - _selfy, _t6, (_p2y - _p1y) * _t5));
        dest[destOffset + 2] = java.lang.Math.fma(_p3z - _p2z, _t2, java.lang.Math.fma(_p1z - _selfz, _t6, (_p2z - _p1z) * _t5));
        dest[destOffset + 3] = java.lang.Math.fma(_p3w - _p2w, _t2, java.lang.Math.fma(_p1w - _selfw, _t6, (_p2w - _p1w) * _t5));
        return dest;
    }

    /** {@code bezierTangent_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] bezierTangent_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] p1, int p1Offset, float[] p2, int p2Offset, float[] p3, int p3Offset, float t) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _p1x = p1[p1Offset];
        float _p1y = p1[p1Offset + 1];
        float _p1z = p1[p1Offset + 2];
        float _p1w = p1[p1Offset + 3];
        float _p2x = p2[p2Offset];
        float _p2y = p2[p2Offset + 1];
        float _p2z = p2[p2Offset + 2];
        float _p2w = p2[p2Offset + 3];
        float _p3y = p3[p3Offset + 1];
        float _p3z = p3[p3Offset + 2];
        float _p3w = p3[p3Offset + 3];
        float _t1 = 1.0f - t;
        float _t2 = 3.0f * t * t;
        float _t5 = 6.0f * t * _t1;
        float _t6 = 3.0f * _t1 * _t1;
        dest[destOffset] = (p3[p3Offset] - _p2x) * _t2 + ((_p1x - src[srcOffset]) * _t6 + (_p2x - _p1x) * _t5);
        dest[destOffset + 1] = (_p3y - _p2y) * _t2 + ((_p1y - _selfy) * _t6 + (_p2y - _p1y) * _t5);
        dest[destOffset + 2] = (_p3z - _p2z) * _t2 + ((_p1z - _selfz) * _t6 + (_p2z - _p1z) * _t5);
        dest[destOffset + 3] = (_p3w - _p2w) * _t2 + ((_p1w - _selfw) * _t6 + (_p2w - _p1w) * _t5);
        return dest;
    }

    public static float[] catmullRom_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] p1, int p1Offset, float[] p2, int p2Offset, float[] p3, int p3Offset, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return catmullRom_scalar_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        return catmullRom_scalar_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
    }

    /** {@code catmullRom_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] catmullRom_scalar_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] p1, int p1Offset, float[] p2, int p2Offset, float[] p3, int p3Offset, float t) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _p1y = p1[p1Offset + 1];
        float _p1z = p1[p1Offset + 2];
        float _p1w = p1[p1Offset + 3];
        float _p2y = p2[p2Offset + 1];
        float _p2z = p2[p2Offset + 2];
        float _p2w = p2[p2Offset + 3];
        float _p3y = p3[p3Offset + 1];
        float _p3z = p3[p3Offset + 2];
        float _p3w = p3[p3Offset + 3];
        float _t0 = 1.0f - t;
        float _t4 = _t0 * 0.5f * t;
        float _t5 = java.lang.Math.fma(java.lang.Math.fma(3.0f, t, -1.0f), _t4, t);
        float _t6 = java.lang.Math.fma(java.lang.Math.fma(-3.0f, t, 2.0f), _t4, _t0);
        dest[destOffset] = java.lang.Math.fma(java.lang.Math.fma(t, p3[p3Offset], src[srcOffset] * _t0), -_t4, java.lang.Math.fma(p1[p1Offset], _t6, p2[p2Offset] * _t5));
        dest[destOffset + 1] = java.lang.Math.fma(java.lang.Math.fma(t, _p3y, _selfy * _t0), -_t4, java.lang.Math.fma(_p1y, _t6, _p2y * _t5));
        dest[destOffset + 2] = java.lang.Math.fma(java.lang.Math.fma(t, _p3z, _selfz * _t0), -_t4, java.lang.Math.fma(_p1z, _t6, _p2z * _t5));
        dest[destOffset + 3] = java.lang.Math.fma(java.lang.Math.fma(t, _p3w, _selfw * _t0), -_t4, java.lang.Math.fma(_p1w, _t6, _p2w * _t5));
        return dest;
    }

    /** {@code catmullRom_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] catmullRom_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] p1, int p1Offset, float[] p2, int p2Offset, float[] p3, int p3Offset, float t) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _p1y = p1[p1Offset + 1];
        float _p1z = p1[p1Offset + 2];
        float _p1w = p1[p1Offset + 3];
        float _p2y = p2[p2Offset + 1];
        float _p2z = p2[p2Offset + 2];
        float _p2w = p2[p2Offset + 3];
        float _p3y = p3[p3Offset + 1];
        float _p3z = p3[p3Offset + 2];
        float _p3w = p3[p3Offset + 3];
        float _t0 = 1.0f - t;
        float _t4 = _t0 * 0.5f * t;
        float _t5 = (3.0f * t - 1.0f) * _t4 + t;
        float _t6 = (2.0f - 3.0f * t) * _t4 + _t0;
        dest[destOffset] = p1[p1Offset] * _t6 + p2[p2Offset] * _t5 - (t * p3[p3Offset] + src[srcOffset] * _t0) * _t4;
        dest[destOffset + 1] = _p1y * _t6 + _p2y * _t5 - (t * _p3y + _selfy * _t0) * _t4;
        dest[destOffset + 2] = _p1z * _t6 + _p2z * _t5 - (t * _p3z + _selfz * _t0) * _t4;
        dest[destOffset + 3] = _p1w * _t6 + _p2w * _t5 - (t * _p3w + _selfw * _t0) * _t4;
        return dest;
    }

    public static float[] catmullRomTangent_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float p1X, float p1Y, float p1Z, float p1W, float p2X, float p2Y, float p2Z, float p2W, float p3X, float p3Y, float p3Z, float p3W, float t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return catmullRomTangent_scalar_mulAdd(dest, destOffset, src, srcOffset, p1X, p1Y, p1Z, p1W, p2X, p2Y, p2Z, p2W, p3X, p3Y, p3Z, p3W, t);
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t1 = java.lang.Math.fma(-0.5f, t, 0.5f);
        float _t2 = t * _t1;
        float _t3 = 12.0f * _t2;
        float _t6 = java.lang.Math.fma(0.5f, t, -3.0f * _t2);
        float _t7 = java.lang.Math.fma(-3.0f, _t2, _t1);
        dest[destOffset] = java.lang.Math.fma(p2X - p1X, _t3, java.lang.Math.fma(p2X - src[srcOffset], _t7, (p3X - p1X) * _t6));
        dest[destOffset + 1] = java.lang.Math.fma(p2Y - p1Y, _t3, java.lang.Math.fma(p2Y - _selfy, _t7, (p3Y - p1Y) * _t6));
        dest[destOffset + 2] = java.lang.Math.fma(p2Z - p1Z, _t3, java.lang.Math.fma(p2Z - _selfz, _t7, (p3Z - p1Z) * _t6));
        dest[destOffset + 3] = java.lang.Math.fma(p2W - p1W, _t3, java.lang.Math.fma(p2W - _selfw, _t7, (p3W - p1W) * _t6));
        return dest;
    }

    /** {@code catmullRomTangent_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] catmullRomTangent_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float p1X, float p1Y, float p1Z, float p1W, float p2X, float p2Y, float p2Z, float p2W, float p3X, float p3Y, float p3Z, float p3W, float t) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t1 = 0.5f * (1 - t);
        float _t2 = t * _t1;
        float _t3 = 12.0f * _t2;
        float _t6 = 0.5f * t - 3.0f * _t2;
        float _t7 = _t1 - 3.0f * _t2;
        dest[destOffset] = (p2X - p1X) * _t3 + ((p2X - src[srcOffset]) * _t7 + (p3X - p1X) * _t6);
        dest[destOffset + 1] = (p2Y - p1Y) * _t3 + ((p2Y - _selfy) * _t7 + (p3Y - p1Y) * _t6);
        dest[destOffset + 2] = (p2Z - p1Z) * _t3 + ((p2Z - _selfz) * _t7 + (p3Z - p1Z) * _t6);
        dest[destOffset + 3] = (p2W - p1W) * _t3 + ((p2W - _selfw) * _t7 + (p3W - p1W) * _t6);
        return dest;
    }

    public static float[] catmullRomTangent_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] p1, int p1Offset, float[] p2, int p2Offset, float[] p3, int p3Offset, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return catmullRomTangent_scalar_fma(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        return catmullRomTangent_scalar_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
    }

    /** {@code catmullRomTangent_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] catmullRomTangent_scalar_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] p1, int p1Offset, float[] p2, int p2Offset, float[] p3, int p3Offset, float t) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _p1x = p1[p1Offset];
        float _p1y = p1[p1Offset + 1];
        float _p1z = p1[p1Offset + 2];
        float _p1w = p1[p1Offset + 3];
        float _p2x = p2[p2Offset];
        float _p2y = p2[p2Offset + 1];
        float _p2z = p2[p2Offset + 2];
        float _p2w = p2[p2Offset + 3];
        float _p3y = p3[p3Offset + 1];
        float _p3z = p3[p3Offset + 2];
        float _p3w = p3[p3Offset + 3];
        float _t1 = java.lang.Math.fma(-0.5f, t, 0.5f);
        float _t2 = t * _t1;
        float _t3 = 12.0f * _t2;
        float _t6 = java.lang.Math.fma(0.5f, t, -3.0f * _t2);
        float _t7 = java.lang.Math.fma(-3.0f, _t2, _t1);
        dest[destOffset] = java.lang.Math.fma(_p2x - _p1x, _t3, java.lang.Math.fma(_p2x - src[srcOffset], _t7, (p3[p3Offset] - _p1x) * _t6));
        dest[destOffset + 1] = java.lang.Math.fma(_p2y - _p1y, _t3, java.lang.Math.fma(_p2y - _selfy, _t7, (_p3y - _p1y) * _t6));
        dest[destOffset + 2] = java.lang.Math.fma(_p2z - _p1z, _t3, java.lang.Math.fma(_p2z - _selfz, _t7, (_p3z - _p1z) * _t6));
        dest[destOffset + 3] = java.lang.Math.fma(_p2w - _p1w, _t3, java.lang.Math.fma(_p2w - _selfw, _t7, (_p3w - _p1w) * _t6));
        return dest;
    }

    /** {@code catmullRomTangent_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] catmullRomTangent_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] p1, int p1Offset, float[] p2, int p2Offset, float[] p3, int p3Offset, float t) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _p1x = p1[p1Offset];
        float _p1y = p1[p1Offset + 1];
        float _p1z = p1[p1Offset + 2];
        float _p1w = p1[p1Offset + 3];
        float _p2x = p2[p2Offset];
        float _p2y = p2[p2Offset + 1];
        float _p2z = p2[p2Offset + 2];
        float _p2w = p2[p2Offset + 3];
        float _p3y = p3[p3Offset + 1];
        float _p3z = p3[p3Offset + 2];
        float _p3w = p3[p3Offset + 3];
        float _t1 = 0.5f * (1 - t);
        float _t2 = t * _t1;
        float _t3 = 12.0f * _t2;
        float _t6 = 0.5f * t - 3.0f * _t2;
        float _t7 = _t1 - 3.0f * _t2;
        dest[destOffset] = (_p2x - _p1x) * _t3 + ((_p2x - src[srcOffset]) * _t7 + (p3[p3Offset] - _p1x) * _t6);
        dest[destOffset + 1] = (_p2y - _p1y) * _t3 + ((_p2y - _selfy) * _t7 + (_p3y - _p1y) * _t6);
        dest[destOffset + 2] = (_p2z - _p1z) * _t3 + ((_p2z - _selfz) * _t7 + (_p3z - _p1z) * _t6);
        dest[destOffset + 3] = (_p2w - _p1w) * _t3 + ((_p2w - _selfw) * _t7 + (_p3w - _p1w) * _t6);
        return dest;
    }

    public static float[] hermite_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] t0, int t0Offset, float[] v1, int v1Offset, float[] t1, int t1Offset, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return hermite_scalar_fma(dest, destOffset, src, srcOffset, t0, t0Offset, v1, v1Offset, t1, t1Offset, t);
        return hermite_scalar_mulAdd(dest, destOffset, src, srcOffset, t0, t0Offset, v1, v1Offset, t1, t1Offset, t);
    }

    /** {@code hermite_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] hermite_scalar_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] t0, int t0Offset, float[] v1, int v1Offset, float[] t1, int t1Offset, float t) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t0y = t0[t0Offset + 1];
        float _t0z = t0[t0Offset + 2];
        float _t0w = t0[t0Offset + 3];
        float _v1y = v1[v1Offset + 1];
        float _v1z = v1[v1Offset + 2];
        float _v1w = v1[v1Offset + 3];
        float _t1y = t1[t1Offset + 1];
        float _t1z = t1[t1Offset + 2];
        float _t1w = t1[t1Offset + 3];
        float _t0 = 1.0f - t;
        float _t1 = t * _t0;
        float _t4 = t * java.lang.Math.fma(2.0f, _t1, t);
        float _t5 = java.lang.Math.fma(2.0f, _t1, _t0) * _t0;
        dest[destOffset] = java.lang.Math.fma(java.lang.Math.fma(t0[t0Offset], _t0, -t * t1[t1Offset]), _t1, java.lang.Math.fma(src[srcOffset], _t5, v1[v1Offset] * _t4));
        dest[destOffset + 1] = java.lang.Math.fma(java.lang.Math.fma(_t0y, _t0, -t * _t1y), _t1, java.lang.Math.fma(_selfy, _t5, _v1y * _t4));
        dest[destOffset + 2] = java.lang.Math.fma(java.lang.Math.fma(_t0z, _t0, -t * _t1z), _t1, java.lang.Math.fma(_selfz, _t5, _v1z * _t4));
        dest[destOffset + 3] = java.lang.Math.fma(java.lang.Math.fma(_t0w, _t0, -t * _t1w), _t1, java.lang.Math.fma(_selfw, _t5, _v1w * _t4));
        return dest;
    }

    /** {@code hermite_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] hermite_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] t0, int t0Offset, float[] v1, int v1Offset, float[] t1, int t1Offset, float t) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t0y = t0[t0Offset + 1];
        float _t0z = t0[t0Offset + 2];
        float _t0w = t0[t0Offset + 3];
        float _v1y = v1[v1Offset + 1];
        float _v1z = v1[v1Offset + 2];
        float _v1w = v1[v1Offset + 3];
        float _t1y = t1[t1Offset + 1];
        float _t1z = t1[t1Offset + 2];
        float _t1w = t1[t1Offset + 3];
        float _t0 = 1.0f - t;
        float _t1 = t * _t0;
        float _t4 = t * (2.0f * _t1 + t);
        float _t5 = (2.0f * _t1 + _t0) * _t0;
        dest[destOffset] = (t0[t0Offset] * _t0 - t * t1[t1Offset]) * _t1 + (src[srcOffset] * _t5 + v1[v1Offset] * _t4);
        dest[destOffset + 1] = (_t0y * _t0 - t * _t1y) * _t1 + (_selfy * _t5 + _v1y * _t4);
        dest[destOffset + 2] = (_t0z * _t0 - t * _t1z) * _t1 + (_selfz * _t5 + _v1z * _t4);
        dest[destOffset + 3] = (_t0w * _t0 - t * _t1w) * _t1 + (_selfw * _t5 + _v1w * _t4);
        return dest;
    }

    public static float[] hermiteTangent_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] t0, int t0Offset, float[] v1, int v1Offset, float[] t1, int t1Offset, float t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return hermiteTangent_scalar_mulAdd(dest, destOffset, src, srcOffset, t0, t0Offset, v1, v1Offset, t1, t1Offset, t);
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t0y = t0[t0Offset + 1];
        float _t0z = t0[t0Offset + 2];
        float _t0w = t0[t0Offset + 3];
        float _v1y = v1[v1Offset + 1];
        float _v1z = v1[v1Offset + 2];
        float _v1w = v1[v1Offset + 3];
        float _t1y = t1[t1Offset + 1];
        float _t1z = t1[t1Offset + 2];
        float _t1w = t1[t1Offset + 3];
        float _t0 = 1.0f - t;
        float _t1 = t * _t0;
        float _t2 = 6.0f * _t1;
        float _t3 = java.lang.Math.fma(-3.0f, _t1, t);
        float _t4 = java.lang.Math.fma(-3.0f, _t1, _t0);
        dest[destOffset] = java.lang.Math.fma(v1[v1Offset] - src[srcOffset], _t2, java.lang.Math.fma(t0[t0Offset], _t4, t1[t1Offset] * _t3));
        dest[destOffset + 1] = java.lang.Math.fma(_v1y - _selfy, _t2, java.lang.Math.fma(_t0y, _t4, _t1y * _t3));
        dest[destOffset + 2] = java.lang.Math.fma(_v1z - _selfz, _t2, java.lang.Math.fma(_t0z, _t4, _t1z * _t3));
        dest[destOffset + 3] = java.lang.Math.fma(_v1w - _selfw, _t2, java.lang.Math.fma(_t0w, _t4, _t1w * _t3));
        return dest;
    }

    /** {@code hermiteTangent_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] hermiteTangent_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] t0, int t0Offset, float[] v1, int v1Offset, float[] t1, int t1Offset, float t) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t0y = t0[t0Offset + 1];
        float _t0z = t0[t0Offset + 2];
        float _t0w = t0[t0Offset + 3];
        float _v1y = v1[v1Offset + 1];
        float _v1z = v1[v1Offset + 2];
        float _v1w = v1[v1Offset + 3];
        float _t1y = t1[t1Offset + 1];
        float _t1z = t1[t1Offset + 2];
        float _t1w = t1[t1Offset + 3];
        float _t0 = 1.0f - t;
        float _t1 = t * _t0;
        float _t2 = 6.0f * _t1;
        float _t3 = t - 3.0f * _t1;
        float _t4 = _t0 - 3.0f * _t1;
        dest[destOffset] = (v1[v1Offset] - src[srcOffset]) * _t2 + (t0[t0Offset] * _t4 + t1[t1Offset] * _t3);
        dest[destOffset + 1] = (_v1y - _selfy) * _t2 + (_t0y * _t4 + _t1y * _t3);
        dest[destOffset + 2] = (_v1z - _selfz) * _t2 + (_t0z * _t4 + _t1z * _t3);
        dest[destOffset + 3] = (_v1w - _selfw) * _t2 + (_t0w * _t4 + _t1w * _t3);
        return dest;
    }

    public static float[] lerp_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            dest[destOffset] = java.lang.Math.fma(t, otherX - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, otherY - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, otherZ - _selfz, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(t, otherW - _selfw, _selfw);
            return dest;
        } else {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            dest[destOffset] = t * (otherX - _selfx) + _selfx;
            dest[destOffset + 1] = t * (otherY - _selfy) + _selfy;
            dest[destOffset + 2] = t * (otherZ - _selfz) + _selfz;
            dest[destOffset + 3] = t * (otherW - _selfw) + _selfw;
            return dest;
        }
    }

    public static float[] lerp_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _othery = other[otherOffset + 1];
            float _otherz = other[otherOffset + 2];
            float _otherw = other[otherOffset + 3];
            dest[destOffset] = java.lang.Math.fma(t, other[otherOffset] - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, _othery - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, _otherz - _selfz, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(t, _otherw - _selfw, _selfw);
            return dest;
        } else {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _othery = other[otherOffset + 1];
            float _otherz = other[otherOffset + 2];
            float _otherw = other[otherOffset + 3];
            dest[destOffset] = t * (other[otherOffset] - _selfx) + _selfx;
            dest[destOffset + 1] = t * (_othery - _selfy) + _selfy;
            dest[destOffset + 2] = t * (_otherz - _selfz) + _selfz;
            dest[destOffset + 3] = t * (_otherw - _selfw) + _selfw;
            return dest;
        }
    }

    public static float[] lerp_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float[] t, int tOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return lerp_scalar_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t, tOffset);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        float _ty = t[tOffset + 1];
        float _tz = t[tOffset + 2];
        float _tw = t[tOffset + 3];
        dest[destOffset] = java.lang.Math.fma(t[tOffset], other[otherOffset] - _selfx, _selfx);
        dest[destOffset + 1] = java.lang.Math.fma(_ty, _othery - _selfy, _selfy);
        dest[destOffset + 2] = java.lang.Math.fma(_tz, _otherz - _selfz, _selfz);
        dest[destOffset + 3] = java.lang.Math.fma(_tw, _otherw - _selfw, _selfw);
        return dest;
    }

    /** {@code lerp_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] lerp_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float[] t, int tOffset) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        float _ty = t[tOffset + 1];
        float _tz = t[tOffset + 2];
        float _tw = t[tOffset + 3];
        dest[destOffset] = t[tOffset] * (other[otherOffset] - _selfx) + _selfx;
        dest[destOffset + 1] = _ty * (_othery - _selfy) + _selfy;
        dest[destOffset + 2] = _tz * (_otherz - _selfz) + _selfz;
        dest[destOffset + 3] = _tw * (_otherw - _selfw) + _selfw;
        return dest;
    }

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_fma(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW, t);
        return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW, t);
    }

    /** {@code slerp_degenerate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_fma(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float t) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t8 = unitScale(otherZ, otherW, Math.max(java.lang.Math.abs(otherX), java.lang.Math.abs(otherY)));
        float _t9 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t18 = otherW * _t8;
        float _t19 = otherZ * _t8;
        float _t20 = otherX * _t8;
        float _t21 = otherY * _t8;
        float _t22 = _selfw * _t9;
        float _t23 = _selfz * _t9;
        float _t24 = _selfx * _t9;
        float _t25 = _selfy * _t9;
        float _t26 = Math.min(_t9, _t8);
        float _t26_inv = 1.0f / _t26;
        float _t34 = (float) ((double) _t23 * _t18 - (double) _t22 * _t19 + 0.0);
        float _t35 = (float) ((double) _t24 * _t18 - (double) _t22 * _t20 + 0.0);
        float _t36 = (float) ((double) _t25 * _t18 - (double) _t22 * _t21 + 0.0);
        float _t37 = (float) ((double) _t24 * _t19 - (double) _t23 * _t20 + 0.0);
        float _t38 = (float) ((double) _t25 * _t19 - (double) _t23 * _t21 + 0.0);
        float _t39 = (float) ((double) _t24 * _t21 - (double) _t25 * _t20 + 0.0);
        float _t52 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t20, _t20, _t21 * _t21)));
        float _t53 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t24, _t24, _t25 * _t25)));
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t52);
        float _t58 = 1.0f / (float) java.lang.Math.sqrt(_t53);
        float _t59 = _t58 * _t25;
        float _t60 = _t58 * _t24;
        float _t61 = _t58 * _t22;
        float _t62 = _t58 * _t23;
        float _t77 = _t57 / _t53;
        float _t79 = java.lang.Math.fma((float) java.lang.Math.sqrt(_t53) * (_t26 / _t9), 1.0f - t, t * (float) java.lang.Math.sqrt(_t52) * (_t26 / _t8));
        float _t80 = java.lang.Math.fma(_t18, _t22, java.lang.Math.fma(_t19, _t23, java.lang.Math.fma(_t20, _t24, _t21 * _t25))) * _t57 * _t58;
        float _t81 = java.lang.Math.fma(_t23, _t34, java.lang.Math.fma(_t24, _t35, _t25 * _t36)) * _t77;
        float _t82 = java.lang.Math.fma(-_t22, _t34, java.lang.Math.fma(_t24, _t37, _t25 * _t38)) * _t77;
        float _t83 = java.lang.Math.fma(-_t22, _t36, java.lang.Math.fma(_t24, _t39, -_t23 * _t38)) * _t77;
        float _t84 = java.lang.Math.fma(-_t22, _t35, java.lang.Math.fma(-_t23, _t37, -(_t25 * _t39))) * _t77;
        float _t89 = unitScale(_t82, _t81, Math.max(java.lang.Math.abs(_t84), java.lang.Math.abs(_t83)));
        float _t94 = _t81 * _t89;
        float _t96 = _t82 * _t89;
        float _t99 = _t83 * _t89;
        float _t100 = _t84 * _t89;
        float _t106 = java.lang.Math.fma(_t94, _t94, java.lang.Math.fma(_t96, _t96, java.lang.Math.fma(_t100, _t100, _t99 * _t99)));
        float _t108 = 1.0f / (float) java.lang.Math.sqrt(_t106);
        float _t110 = t * Math.atan2((float) java.lang.Math.sqrt(_t106), _t80 * _t89);
        float _t117 = _t79 * Math.sinWithCos(_t110);
        float _t118 = _t79 * Math.cosWithSin(_t110);
        float _t119, _t120, _t121, _t122;
        if (_t106 > 0.0f) {
            _t119 = _t108 * _t94;
            _t120 = _t108 * _t99;
            _t121 = _t108 * _t96;
            _t122 = _t108 * _t100;
        } else {
            _t119 = _t62;
            _t120 = _t60;
            _t121 = -_t61;
            _t122 = -_t59;
        }
        if (_t52 * _t53 > 0.0f) {
            if (_t80 < 0.0f) {
                if (java.lang.Math.fma(_t81, _t81, java.lang.Math.fma(_t82, _t82, java.lang.Math.fma(_t84, _t84, _t83 * _t83))) <= 1.4551915E-11f) {
                    dest[destOffset] = java.lang.Math.fma(_t117, -_t59, _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t117, _t60, _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t117, -_t61, _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = java.lang.Math.fma(_t117, _t62, _t118 * _t61) * _t26_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t117, _t122, _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t117, _t120, _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t117, _t121, _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = java.lang.Math.fma(_t117, _t119, _t118 * _t61) * _t26_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t117, _t122, _t118 * _t60) * _t26_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t117, _t120, _t118 * _t59) * _t26_inv;
                dest[destOffset + 2] = java.lang.Math.fma(_t117, _t121, _t118 * _t62) * _t26_inv;
                dest[destOffset + 3] = java.lang.Math.fma(_t117, _t119, _t118 * _t61) * _t26_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, otherX - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, otherY - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, otherZ - _selfz, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(t, otherW - _selfw, _selfw);
        }
        return dest;
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float t) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t8 = unitScale(otherZ, otherW, Math.max(java.lang.Math.abs(otherX), java.lang.Math.abs(otherY)));
        float _t9 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t18 = otherW * _t8;
        float _t19 = otherZ * _t8;
        float _t20 = otherX * _t8;
        float _t21 = otherY * _t8;
        float _t22 = _selfw * _t9;
        float _t23 = _selfz * _t9;
        float _t24 = _selfx * _t9;
        float _t25 = _selfy * _t9;
        float _t26 = Math.min(_t9, _t8);
        float _t26_inv = 1.0f / _t26;
        float _t34 = (float) ((double) _t23 * _t18 - (double) _t22 * _t19 + 0.0);
        float _t35 = (float) ((double) _t24 * _t18 - (double) _t22 * _t20 + 0.0);
        float _t36 = (float) ((double) _t25 * _t18 - (double) _t22 * _t21 + 0.0);
        float _t37 = (float) ((double) _t24 * _t19 - (double) _t23 * _t20 + 0.0);
        float _t38 = (float) ((double) _t25 * _t19 - (double) _t23 * _t21 + 0.0);
        float _t39 = (float) ((double) _t24 * _t21 - (double) _t25 * _t20 + 0.0);
        float _t52 = _t18 * _t18 + (_t19 * _t19 + (_t20 * _t20 + _t21 * _t21));
        float _t53 = _t22 * _t22 + (_t23 * _t23 + (_t24 * _t24 + _t25 * _t25));
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t52);
        float _t58 = 1.0f / (float) java.lang.Math.sqrt(_t53);
        float _t59 = _t58 * _t25;
        float _t60 = _t58 * _t24;
        float _t61 = _t58 * _t22;
        float _t62 = _t58 * _t23;
        float _t77 = _t57 / _t53;
        float _t79 = (float) java.lang.Math.sqrt(_t53) * (_t26 / _t9) * (1.0f - t) + t * (float) java.lang.Math.sqrt(_t52) * (_t26 / _t8);
        float _t80 = (_t18 * _t22 + (_t19 * _t23 + (_t20 * _t24 + _t21 * _t25))) * _t57 * _t58;
        float _t81 = (_t23 * _t34 + (_t24 * _t35 + _t25 * _t36)) * _t77;
        float _t82 = (_t24 * _t37 + _t25 * _t38 - _t22 * _t34) * _t77;
        float _t83 = (_t24 * _t39 - _t23 * _t38 - _t22 * _t36) * _t77;
        float _t84 = (-_t23 * _t37 - _t25 * _t39 - _t22 * _t35) * _t77;
        float _t89 = unitScale(_t82, _t81, Math.max(java.lang.Math.abs(_t84), java.lang.Math.abs(_t83)));
        float _t94 = _t81 * _t89;
        float _t96 = _t82 * _t89;
        float _t99 = _t83 * _t89;
        float _t100 = _t84 * _t89;
        float _t106 = _t94 * _t94 + (_t96 * _t96 + (_t100 * _t100 + _t99 * _t99));
        float _t108 = 1.0f / (float) java.lang.Math.sqrt(_t106);
        float _t110 = t * Math.atan2((float) java.lang.Math.sqrt(_t106), _t80 * _t89);
        float _t117 = _t79 * Math.sinWithCos(_t110);
        float _t118 = _t79 * Math.cosWithSin(_t110);
        float _t119, _t120, _t121, _t122;
        if (_t106 > 0.0f) {
            _t119 = _t108 * _t94;
            _t120 = _t108 * _t99;
            _t121 = _t108 * _t96;
            _t122 = _t108 * _t100;
        } else {
            _t119 = _t62;
            _t120 = _t60;
            _t121 = -_t61;
            _t122 = -_t59;
        }
        if (_t52 * _t53 > 0.0f) {
            if (_t80 < 0.0f) {
                if (_t81 * _t81 + (_t82 * _t82 + (_t84 * _t84 + _t83 * _t83)) <= 1.4551915E-11f) {
                    dest[destOffset] = (_t118 * _t60 - _t117 * _t59) * _t26_inv;
                    dest[destOffset + 1] = (_t117 * _t60 + _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = (_t118 * _t62 - _t117 * _t61) * _t26_inv;
                    dest[destOffset + 3] = (_t117 * _t62 + _t118 * _t61) * _t26_inv;
                } else {
                    dest[destOffset] = (_t117 * _t122 + _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = (_t117 * _t120 + _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = (_t117 * _t121 + _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = (_t117 * _t119 + _t118 * _t61) * _t26_inv;
                }
            } else {
                dest[destOffset] = (_t117 * _t122 + _t118 * _t60) * _t26_inv;
                dest[destOffset + 1] = (_t117 * _t120 + _t118 * _t59) * _t26_inv;
                dest[destOffset + 2] = (_t117 * _t121 + _t118 * _t62) * _t26_inv;
                dest[destOffset + 3] = (_t117 * _t119 + _t118 * _t61) * _t26_inv;
            }
        } else {
            dest[destOffset] = t * (otherX - _selfx) + _selfx;
            dest[destOffset + 1] = t * (otherY - _selfy) + _selfy;
            dest[destOffset + 2] = t * (otherZ - _selfz) + _selfz;
            dest[destOffset + 3] = t * (otherW - _selfw) + _selfw;
        }
        return dest;
    }

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_fma(dest, destOffset, src, srcOffset, other, otherOffset, t);
        return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t);
    }

    /** {@code slerp_degenerate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        float _t8 = unitScale(_otherz, _otherw, Math.max(java.lang.Math.abs(_otherx), java.lang.Math.abs(_othery)));
        float _t9 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t18 = _otherw * _t8;
        float _t19 = _otherz * _t8;
        float _t20 = _otherx * _t8;
        float _t21 = _othery * _t8;
        float _t22 = _selfw * _t9;
        float _t23 = _selfz * _t9;
        float _t24 = _selfx * _t9;
        float _t25 = _selfy * _t9;
        float _t26 = Math.min(_t9, _t8);
        float _t26_inv = 1.0f / _t26;
        float _t34 = (float) ((double) _t23 * _t18 - (double) _t22 * _t19 + 0.0);
        float _t35 = (float) ((double) _t24 * _t18 - (double) _t22 * _t20 + 0.0);
        float _t36 = (float) ((double) _t25 * _t18 - (double) _t22 * _t21 + 0.0);
        float _t37 = (float) ((double) _t24 * _t19 - (double) _t23 * _t20 + 0.0);
        float _t38 = (float) ((double) _t25 * _t19 - (double) _t23 * _t21 + 0.0);
        float _t39 = (float) ((double) _t24 * _t21 - (double) _t25 * _t20 + 0.0);
        float _t52 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t20, _t20, _t21 * _t21)));
        float _t53 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t24, _t24, _t25 * _t25)));
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t52);
        float _t58 = 1.0f / (float) java.lang.Math.sqrt(_t53);
        float _t59 = _t58 * _t25;
        float _t60 = _t58 * _t24;
        float _t61 = _t58 * _t22;
        float _t62 = _t58 * _t23;
        float _t77 = _t57 / _t53;
        float _t79 = java.lang.Math.fma((float) java.lang.Math.sqrt(_t53) * (_t26 / _t9), 1.0f - t, t * (float) java.lang.Math.sqrt(_t52) * (_t26 / _t8));
        float _t80 = java.lang.Math.fma(_t18, _t22, java.lang.Math.fma(_t19, _t23, java.lang.Math.fma(_t20, _t24, _t21 * _t25))) * _t57 * _t58;
        float _t81 = java.lang.Math.fma(_t23, _t34, java.lang.Math.fma(_t24, _t35, _t25 * _t36)) * _t77;
        float _t82 = java.lang.Math.fma(-_t22, _t34, java.lang.Math.fma(_t24, _t37, _t25 * _t38)) * _t77;
        float _t83 = java.lang.Math.fma(-_t22, _t36, java.lang.Math.fma(_t24, _t39, -_t23 * _t38)) * _t77;
        float _t84 = java.lang.Math.fma(-_t22, _t35, java.lang.Math.fma(-_t23, _t37, -(_t25 * _t39))) * _t77;
        float _t89 = unitScale(_t82, _t81, Math.max(java.lang.Math.abs(_t84), java.lang.Math.abs(_t83)));
        float _t94 = _t81 * _t89;
        float _t96 = _t82 * _t89;
        float _t99 = _t83 * _t89;
        float _t100 = _t84 * _t89;
        float _t106 = java.lang.Math.fma(_t94, _t94, java.lang.Math.fma(_t96, _t96, java.lang.Math.fma(_t100, _t100, _t99 * _t99)));
        float _t108 = 1.0f / (float) java.lang.Math.sqrt(_t106);
        float _t110 = t * Math.atan2((float) java.lang.Math.sqrt(_t106), _t80 * _t89);
        float _t117 = _t79 * Math.sinWithCos(_t110);
        float _t118 = _t79 * Math.cosWithSin(_t110);
        float _t119, _t120, _t121, _t122;
        if (_t106 > 0.0f) {
            _t119 = _t108 * _t94;
            _t120 = _t108 * _t99;
            _t121 = _t108 * _t96;
            _t122 = _t108 * _t100;
        } else {
            _t119 = _t62;
            _t120 = _t60;
            _t121 = -_t61;
            _t122 = -_t59;
        }
        if (_t52 * _t53 > 0.0f) {
            if (_t80 < 0.0f) {
                if (java.lang.Math.fma(_t81, _t81, java.lang.Math.fma(_t82, _t82, java.lang.Math.fma(_t84, _t84, _t83 * _t83))) <= 1.4551915E-11f) {
                    dest[destOffset] = java.lang.Math.fma(_t117, -_t59, _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t117, _t60, _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t117, -_t61, _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = java.lang.Math.fma(_t117, _t62, _t118 * _t61) * _t26_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t117, _t122, _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t117, _t120, _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t117, _t121, _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = java.lang.Math.fma(_t117, _t119, _t118 * _t61) * _t26_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t117, _t122, _t118 * _t60) * _t26_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t117, _t120, _t118 * _t59) * _t26_inv;
                dest[destOffset + 2] = java.lang.Math.fma(_t117, _t121, _t118 * _t62) * _t26_inv;
                dest[destOffset + 3] = java.lang.Math.fma(_t117, _t119, _t118 * _t61) * _t26_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, _otherx - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, _othery - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, _otherz - _selfz, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(t, _otherw - _selfw, _selfw);
        }
        return dest;
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        float _t8 = unitScale(_otherz, _otherw, Math.max(java.lang.Math.abs(_otherx), java.lang.Math.abs(_othery)));
        float _t9 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t18 = _otherw * _t8;
        float _t19 = _otherz * _t8;
        float _t20 = _otherx * _t8;
        float _t21 = _othery * _t8;
        float _t22 = _selfw * _t9;
        float _t23 = _selfz * _t9;
        float _t24 = _selfx * _t9;
        float _t25 = _selfy * _t9;
        float _t26 = Math.min(_t9, _t8);
        float _t26_inv = 1.0f / _t26;
        float _t34 = (float) ((double) _t23 * _t18 - (double) _t22 * _t19 + 0.0);
        float _t35 = (float) ((double) _t24 * _t18 - (double) _t22 * _t20 + 0.0);
        float _t36 = (float) ((double) _t25 * _t18 - (double) _t22 * _t21 + 0.0);
        float _t37 = (float) ((double) _t24 * _t19 - (double) _t23 * _t20 + 0.0);
        float _t38 = (float) ((double) _t25 * _t19 - (double) _t23 * _t21 + 0.0);
        float _t39 = (float) ((double) _t24 * _t21 - (double) _t25 * _t20 + 0.0);
        float _t52 = _t18 * _t18 + (_t19 * _t19 + (_t20 * _t20 + _t21 * _t21));
        float _t53 = _t22 * _t22 + (_t23 * _t23 + (_t24 * _t24 + _t25 * _t25));
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t52);
        float _t58 = 1.0f / (float) java.lang.Math.sqrt(_t53);
        float _t59 = _t58 * _t25;
        float _t60 = _t58 * _t24;
        float _t61 = _t58 * _t22;
        float _t62 = _t58 * _t23;
        float _t77 = _t57 / _t53;
        float _t79 = (float) java.lang.Math.sqrt(_t53) * (_t26 / _t9) * (1.0f - t) + t * (float) java.lang.Math.sqrt(_t52) * (_t26 / _t8);
        float _t80 = (_t18 * _t22 + (_t19 * _t23 + (_t20 * _t24 + _t21 * _t25))) * _t57 * _t58;
        float _t81 = (_t23 * _t34 + (_t24 * _t35 + _t25 * _t36)) * _t77;
        float _t82 = (_t24 * _t37 + _t25 * _t38 - _t22 * _t34) * _t77;
        float _t83 = (_t24 * _t39 - _t23 * _t38 - _t22 * _t36) * _t77;
        float _t84 = (-_t23 * _t37 - _t25 * _t39 - _t22 * _t35) * _t77;
        float _t89 = unitScale(_t82, _t81, Math.max(java.lang.Math.abs(_t84), java.lang.Math.abs(_t83)));
        float _t94 = _t81 * _t89;
        float _t96 = _t82 * _t89;
        float _t99 = _t83 * _t89;
        float _t100 = _t84 * _t89;
        float _t106 = _t94 * _t94 + (_t96 * _t96 + (_t100 * _t100 + _t99 * _t99));
        float _t108 = 1.0f / (float) java.lang.Math.sqrt(_t106);
        float _t110 = t * Math.atan2((float) java.lang.Math.sqrt(_t106), _t80 * _t89);
        float _t117 = _t79 * Math.sinWithCos(_t110);
        float _t118 = _t79 * Math.cosWithSin(_t110);
        float _t119, _t120, _t121, _t122;
        if (_t106 > 0.0f) {
            _t119 = _t108 * _t94;
            _t120 = _t108 * _t99;
            _t121 = _t108 * _t96;
            _t122 = _t108 * _t100;
        } else {
            _t119 = _t62;
            _t120 = _t60;
            _t121 = -_t61;
            _t122 = -_t59;
        }
        if (_t52 * _t53 > 0.0f) {
            if (_t80 < 0.0f) {
                if (_t81 * _t81 + (_t82 * _t82 + (_t84 * _t84 + _t83 * _t83)) <= 1.4551915E-11f) {
                    dest[destOffset] = (_t118 * _t60 - _t117 * _t59) * _t26_inv;
                    dest[destOffset + 1] = (_t117 * _t60 + _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = (_t118 * _t62 - _t117 * _t61) * _t26_inv;
                    dest[destOffset + 3] = (_t117 * _t62 + _t118 * _t61) * _t26_inv;
                } else {
                    dest[destOffset] = (_t117 * _t122 + _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = (_t117 * _t120 + _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = (_t117 * _t121 + _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = (_t117 * _t119 + _t118 * _t61) * _t26_inv;
                }
            } else {
                dest[destOffset] = (_t117 * _t122 + _t118 * _t60) * _t26_inv;
                dest[destOffset + 1] = (_t117 * _t120 + _t118 * _t59) * _t26_inv;
                dest[destOffset + 2] = (_t117 * _t121 + _t118 * _t62) * _t26_inv;
                dest[destOffset + 3] = (_t117 * _t119 + _t118 * _t61) * _t26_inv;
            }
        } else {
            dest[destOffset] = t * (_otherx - _selfx) + _selfx;
            dest[destOffset + 1] = t * (_othery - _selfy) + _selfy;
            dest[destOffset + 2] = t * (_otherz - _selfz) + _selfz;
            dest[destOffset + 3] = t * (_otherw - _selfw) + _selfw;
        }
        return dest;
    }

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float t, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_fma(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW, t, epsilon);
        return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, otherZ, otherW, t, epsilon);
    }

    /** {@code slerp_degenerate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_fma(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float t, float epsilon) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t8 = unitScale(otherZ, otherW, Math.max(java.lang.Math.abs(otherX), java.lang.Math.abs(otherY)));
        float _t9 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t18 = otherW * _t8;
        float _t19 = otherZ * _t8;
        float _t20 = otherX * _t8;
        float _t21 = otherY * _t8;
        float _t22 = _selfw * _t9;
        float _t23 = _selfz * _t9;
        float _t24 = _selfx * _t9;
        float _t25 = _selfy * _t9;
        float _t26 = Math.min(_t9, _t8);
        float _t26_inv = 1.0f / _t26;
        float _t34 = (float) ((double) _t23 * _t18 - (double) _t22 * _t19 + 0.0);
        float _t35 = (float) ((double) _t24 * _t18 - (double) _t22 * _t20 + 0.0);
        float _t36 = (float) ((double) _t25 * _t18 - (double) _t22 * _t21 + 0.0);
        float _t37 = (float) ((double) _t24 * _t19 - (double) _t23 * _t20 + 0.0);
        float _t38 = (float) ((double) _t25 * _t19 - (double) _t23 * _t21 + 0.0);
        float _t39 = (float) ((double) _t24 * _t21 - (double) _t25 * _t20 + 0.0);
        float _t52 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t20, _t20, _t21 * _t21)));
        float _t53 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t24, _t24, _t25 * _t25)));
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t52);
        float _t58 = 1.0f / (float) java.lang.Math.sqrt(_t53);
        float _t59 = _t58 * _t25;
        float _t60 = _t58 * _t24;
        float _t61 = _t58 * _t22;
        float _t62 = _t58 * _t23;
        float _t77 = _t57 / _t53;
        float _t79 = java.lang.Math.fma((float) java.lang.Math.sqrt(_t53) * (_t26 / _t9), 1.0f - t, t * (float) java.lang.Math.sqrt(_t52) * (_t26 / _t8));
        float _t80 = java.lang.Math.fma(_t18, _t22, java.lang.Math.fma(_t19, _t23, java.lang.Math.fma(_t20, _t24, _t21 * _t25))) * _t57 * _t58;
        float _t81 = java.lang.Math.fma(_t23, _t34, java.lang.Math.fma(_t24, _t35, _t25 * _t36)) * _t77;
        float _t82 = java.lang.Math.fma(-_t22, _t34, java.lang.Math.fma(_t24, _t37, _t25 * _t38)) * _t77;
        float _t83 = java.lang.Math.fma(-_t22, _t36, java.lang.Math.fma(_t24, _t39, -_t23 * _t38)) * _t77;
        float _t84 = java.lang.Math.fma(-_t22, _t35, java.lang.Math.fma(-_t23, _t37, -(_t25 * _t39))) * _t77;
        float _t89 = unitScale(_t82, _t81, Math.max(java.lang.Math.abs(_t84), java.lang.Math.abs(_t83)));
        float _t94 = _t81 * _t89;
        float _t96 = _t82 * _t89;
        float _t99 = _t83 * _t89;
        float _t100 = _t84 * _t89;
        float _t106 = java.lang.Math.fma(_t94, _t94, java.lang.Math.fma(_t96, _t96, java.lang.Math.fma(_t100, _t100, _t99 * _t99)));
        float _t108 = 1.0f / (float) java.lang.Math.sqrt(_t106);
        float _t110 = t * Math.atan2((float) java.lang.Math.sqrt(_t106), _t80 * _t89);
        float _t117 = _t79 * Math.sinWithCos(_t110);
        float _t118 = _t79 * Math.cosWithSin(_t110);
        float _t120, _t121, _t122, _t123;
        if (_t106 > 0.0f) {
            _t120 = _t108 * _t94;
            _t121 = _t108 * _t99;
            _t122 = _t108 * _t96;
            _t123 = _t108 * _t100;
        } else {
            _t120 = _t62;
            _t121 = _t60;
            _t122 = -_t61;
            _t123 = -_t59;
        }
        if (_t52 * _t53 > 0.0f) {
            if (_t80 < 0.0f) {
                if ((epsilon == 0.0f ? _t106 : java.lang.Math.fma(_t81, _t81, java.lang.Math.fma(_t82, _t82, java.lang.Math.fma(_t84, _t84, _t83 * _t83)))) <= epsilon) {
                    dest[destOffset] = java.lang.Math.fma(_t117, -_t59, _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t117, _t60, _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t117, -_t61, _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = java.lang.Math.fma(_t117, _t62, _t118 * _t61) * _t26_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t117, _t123, _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t117, _t121, _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t117, _t122, _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = java.lang.Math.fma(_t117, _t120, _t118 * _t61) * _t26_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t117, _t123, _t118 * _t60) * _t26_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t117, _t121, _t118 * _t59) * _t26_inv;
                dest[destOffset + 2] = java.lang.Math.fma(_t117, _t122, _t118 * _t62) * _t26_inv;
                dest[destOffset + 3] = java.lang.Math.fma(_t117, _t120, _t118 * _t61) * _t26_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, otherX - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, otherY - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, otherZ - _selfz, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(t, otherW - _selfw, _selfw);
        }
        return dest;
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW, float t, float epsilon) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t8 = unitScale(otherZ, otherW, Math.max(java.lang.Math.abs(otherX), java.lang.Math.abs(otherY)));
        float _t9 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t18 = otherW * _t8;
        float _t19 = otherZ * _t8;
        float _t20 = otherX * _t8;
        float _t21 = otherY * _t8;
        float _t22 = _selfw * _t9;
        float _t23 = _selfz * _t9;
        float _t24 = _selfx * _t9;
        float _t25 = _selfy * _t9;
        float _t26 = Math.min(_t9, _t8);
        float _t26_inv = 1.0f / _t26;
        float _t34 = (float) ((double) _t23 * _t18 - (double) _t22 * _t19 + 0.0);
        float _t35 = (float) ((double) _t24 * _t18 - (double) _t22 * _t20 + 0.0);
        float _t36 = (float) ((double) _t25 * _t18 - (double) _t22 * _t21 + 0.0);
        float _t37 = (float) ((double) _t24 * _t19 - (double) _t23 * _t20 + 0.0);
        float _t38 = (float) ((double) _t25 * _t19 - (double) _t23 * _t21 + 0.0);
        float _t39 = (float) ((double) _t24 * _t21 - (double) _t25 * _t20 + 0.0);
        float _t52 = _t18 * _t18 + (_t19 * _t19 + (_t20 * _t20 + _t21 * _t21));
        float _t53 = _t22 * _t22 + (_t23 * _t23 + (_t24 * _t24 + _t25 * _t25));
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t52);
        float _t58 = 1.0f / (float) java.lang.Math.sqrt(_t53);
        float _t59 = _t58 * _t25;
        float _t60 = _t58 * _t24;
        float _t61 = _t58 * _t22;
        float _t62 = _t58 * _t23;
        float _t77 = _t57 / _t53;
        float _t79 = (float) java.lang.Math.sqrt(_t53) * (_t26 / _t9) * (1.0f - t) + t * (float) java.lang.Math.sqrt(_t52) * (_t26 / _t8);
        float _t80 = (_t18 * _t22 + (_t19 * _t23 + (_t20 * _t24 + _t21 * _t25))) * _t57 * _t58;
        float _t81 = (_t23 * _t34 + (_t24 * _t35 + _t25 * _t36)) * _t77;
        float _t82 = (_t24 * _t37 + _t25 * _t38 - _t22 * _t34) * _t77;
        float _t83 = (_t24 * _t39 - _t23 * _t38 - _t22 * _t36) * _t77;
        float _t84 = (-_t23 * _t37 - _t25 * _t39 - _t22 * _t35) * _t77;
        float _t89 = unitScale(_t82, _t81, Math.max(java.lang.Math.abs(_t84), java.lang.Math.abs(_t83)));
        float _t94 = _t81 * _t89;
        float _t96 = _t82 * _t89;
        float _t99 = _t83 * _t89;
        float _t100 = _t84 * _t89;
        float _t106 = _t94 * _t94 + (_t96 * _t96 + (_t100 * _t100 + _t99 * _t99));
        float _t108 = 1.0f / (float) java.lang.Math.sqrt(_t106);
        float _t110 = t * Math.atan2((float) java.lang.Math.sqrt(_t106), _t80 * _t89);
        float _t117 = _t79 * Math.sinWithCos(_t110);
        float _t118 = _t79 * Math.cosWithSin(_t110);
        float _t120, _t121, _t122, _t123;
        if (_t106 > 0.0f) {
            _t120 = _t108 * _t94;
            _t121 = _t108 * _t99;
            _t122 = _t108 * _t96;
            _t123 = _t108 * _t100;
        } else {
            _t120 = _t62;
            _t121 = _t60;
            _t122 = -_t61;
            _t123 = -_t59;
        }
        if (_t52 * _t53 > 0.0f) {
            if (_t80 < 0.0f) {
                if ((epsilon == 0.0f ? _t106 : _t81 * _t81 + (_t82 * _t82 + (_t84 * _t84 + _t83 * _t83))) <= epsilon) {
                    dest[destOffset] = (_t118 * _t60 - _t117 * _t59) * _t26_inv;
                    dest[destOffset + 1] = (_t117 * _t60 + _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = (_t118 * _t62 - _t117 * _t61) * _t26_inv;
                    dest[destOffset + 3] = (_t117 * _t62 + _t118 * _t61) * _t26_inv;
                } else {
                    dest[destOffset] = (_t117 * _t123 + _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = (_t117 * _t121 + _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = (_t117 * _t122 + _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = (_t117 * _t120 + _t118 * _t61) * _t26_inv;
                }
            } else {
                dest[destOffset] = (_t117 * _t123 + _t118 * _t60) * _t26_inv;
                dest[destOffset + 1] = (_t117 * _t121 + _t118 * _t59) * _t26_inv;
                dest[destOffset + 2] = (_t117 * _t122 + _t118 * _t62) * _t26_inv;
                dest[destOffset + 3] = (_t117 * _t120 + _t118 * _t61) * _t26_inv;
            }
        } else {
            dest[destOffset] = t * (otherX - _selfx) + _selfx;
            dest[destOffset + 1] = t * (otherY - _selfy) + _selfy;
            dest[destOffset + 2] = t * (otherZ - _selfz) + _selfz;
            dest[destOffset + 3] = t * (otherW - _selfw) + _selfw;
        }
        return dest;
    }

    public static float[] slerp_degenerate(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_fma(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        return slerp_degenerate_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
    }

    /** {@code slerp_degenerate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t, float epsilon) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        float _t8 = unitScale(_otherz, _otherw, Math.max(java.lang.Math.abs(_otherx), java.lang.Math.abs(_othery)));
        float _t9 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t18 = _otherw * _t8;
        float _t19 = _otherz * _t8;
        float _t20 = _otherx * _t8;
        float _t21 = _othery * _t8;
        float _t22 = _selfw * _t9;
        float _t23 = _selfz * _t9;
        float _t24 = _selfx * _t9;
        float _t25 = _selfy * _t9;
        float _t26 = Math.min(_t9, _t8);
        float _t26_inv = 1.0f / _t26;
        float _t34 = (float) ((double) _t23 * _t18 - (double) _t22 * _t19 + 0.0);
        float _t35 = (float) ((double) _t24 * _t18 - (double) _t22 * _t20 + 0.0);
        float _t36 = (float) ((double) _t25 * _t18 - (double) _t22 * _t21 + 0.0);
        float _t37 = (float) ((double) _t24 * _t19 - (double) _t23 * _t20 + 0.0);
        float _t38 = (float) ((double) _t25 * _t19 - (double) _t23 * _t21 + 0.0);
        float _t39 = (float) ((double) _t24 * _t21 - (double) _t25 * _t20 + 0.0);
        float _t52 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t20, _t20, _t21 * _t21)));
        float _t53 = java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t24, _t24, _t25 * _t25)));
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t52);
        float _t58 = 1.0f / (float) java.lang.Math.sqrt(_t53);
        float _t59 = _t58 * _t25;
        float _t60 = _t58 * _t24;
        float _t61 = _t58 * _t22;
        float _t62 = _t58 * _t23;
        float _t77 = _t57 / _t53;
        float _t79 = java.lang.Math.fma((float) java.lang.Math.sqrt(_t53) * (_t26 / _t9), 1.0f - t, t * (float) java.lang.Math.sqrt(_t52) * (_t26 / _t8));
        float _t80 = java.lang.Math.fma(_t18, _t22, java.lang.Math.fma(_t19, _t23, java.lang.Math.fma(_t20, _t24, _t21 * _t25))) * _t57 * _t58;
        float _t81 = java.lang.Math.fma(_t23, _t34, java.lang.Math.fma(_t24, _t35, _t25 * _t36)) * _t77;
        float _t82 = java.lang.Math.fma(-_t22, _t34, java.lang.Math.fma(_t24, _t37, _t25 * _t38)) * _t77;
        float _t83 = java.lang.Math.fma(-_t22, _t36, java.lang.Math.fma(_t24, _t39, -_t23 * _t38)) * _t77;
        float _t84 = java.lang.Math.fma(-_t22, _t35, java.lang.Math.fma(-_t23, _t37, -(_t25 * _t39))) * _t77;
        float _t89 = unitScale(_t82, _t81, Math.max(java.lang.Math.abs(_t84), java.lang.Math.abs(_t83)));
        float _t94 = _t81 * _t89;
        float _t96 = _t82 * _t89;
        float _t99 = _t83 * _t89;
        float _t100 = _t84 * _t89;
        float _t106 = java.lang.Math.fma(_t94, _t94, java.lang.Math.fma(_t96, _t96, java.lang.Math.fma(_t100, _t100, _t99 * _t99)));
        float _t108 = 1.0f / (float) java.lang.Math.sqrt(_t106);
        float _t110 = t * Math.atan2((float) java.lang.Math.sqrt(_t106), _t80 * _t89);
        float _t117 = _t79 * Math.sinWithCos(_t110);
        float _t118 = _t79 * Math.cosWithSin(_t110);
        float _t120, _t121, _t122, _t123;
        if (_t106 > 0.0f) {
            _t120 = _t108 * _t94;
            _t121 = _t108 * _t99;
            _t122 = _t108 * _t96;
            _t123 = _t108 * _t100;
        } else {
            _t120 = _t62;
            _t121 = _t60;
            _t122 = -_t61;
            _t123 = -_t59;
        }
        if (_t52 * _t53 > 0.0f) {
            if (_t80 < 0.0f) {
                if ((epsilon == 0.0f ? _t106 : java.lang.Math.fma(_t81, _t81, java.lang.Math.fma(_t82, _t82, java.lang.Math.fma(_t84, _t84, _t83 * _t83)))) <= epsilon) {
                    dest[destOffset] = java.lang.Math.fma(_t117, -_t59, _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t117, _t60, _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t117, -_t61, _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = java.lang.Math.fma(_t117, _t62, _t118 * _t61) * _t26_inv;
                } else {
                    dest[destOffset] = java.lang.Math.fma(_t117, _t123, _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = java.lang.Math.fma(_t117, _t121, _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = java.lang.Math.fma(_t117, _t122, _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = java.lang.Math.fma(_t117, _t120, _t118 * _t61) * _t26_inv;
                }
            } else {
                dest[destOffset] = java.lang.Math.fma(_t117, _t123, _t118 * _t60) * _t26_inv;
                dest[destOffset + 1] = java.lang.Math.fma(_t117, _t121, _t118 * _t59) * _t26_inv;
                dest[destOffset + 2] = java.lang.Math.fma(_t117, _t122, _t118 * _t62) * _t26_inv;
                dest[destOffset + 3] = java.lang.Math.fma(_t117, _t120, _t118 * _t61) * _t26_inv;
            }
        } else {
            dest[destOffset] = java.lang.Math.fma(t, _otherx - _selfx, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(t, _othery - _selfy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(t, _otherz - _selfz, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(t, _otherw - _selfw, _selfw);
        }
        return dest;
    }

    /** {@code slerp_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] slerp_degenerate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t, float epsilon) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        float _t8 = unitScale(_otherz, _otherw, Math.max(java.lang.Math.abs(_otherx), java.lang.Math.abs(_othery)));
        float _t9 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t18 = _otherw * _t8;
        float _t19 = _otherz * _t8;
        float _t20 = _otherx * _t8;
        float _t21 = _othery * _t8;
        float _t22 = _selfw * _t9;
        float _t23 = _selfz * _t9;
        float _t24 = _selfx * _t9;
        float _t25 = _selfy * _t9;
        float _t26 = Math.min(_t9, _t8);
        float _t26_inv = 1.0f / _t26;
        float _t34 = (float) ((double) _t23 * _t18 - (double) _t22 * _t19 + 0.0);
        float _t35 = (float) ((double) _t24 * _t18 - (double) _t22 * _t20 + 0.0);
        float _t36 = (float) ((double) _t25 * _t18 - (double) _t22 * _t21 + 0.0);
        float _t37 = (float) ((double) _t24 * _t19 - (double) _t23 * _t20 + 0.0);
        float _t38 = (float) ((double) _t25 * _t19 - (double) _t23 * _t21 + 0.0);
        float _t39 = (float) ((double) _t24 * _t21 - (double) _t25 * _t20 + 0.0);
        float _t52 = _t18 * _t18 + (_t19 * _t19 + (_t20 * _t20 + _t21 * _t21));
        float _t53 = _t22 * _t22 + (_t23 * _t23 + (_t24 * _t24 + _t25 * _t25));
        float _t57 = 1.0f / (float) java.lang.Math.sqrt(_t52);
        float _t58 = 1.0f / (float) java.lang.Math.sqrt(_t53);
        float _t59 = _t58 * _t25;
        float _t60 = _t58 * _t24;
        float _t61 = _t58 * _t22;
        float _t62 = _t58 * _t23;
        float _t77 = _t57 / _t53;
        float _t79 = (float) java.lang.Math.sqrt(_t53) * (_t26 / _t9) * (1.0f - t) + t * (float) java.lang.Math.sqrt(_t52) * (_t26 / _t8);
        float _t80 = (_t18 * _t22 + (_t19 * _t23 + (_t20 * _t24 + _t21 * _t25))) * _t57 * _t58;
        float _t81 = (_t23 * _t34 + (_t24 * _t35 + _t25 * _t36)) * _t77;
        float _t82 = (_t24 * _t37 + _t25 * _t38 - _t22 * _t34) * _t77;
        float _t83 = (_t24 * _t39 - _t23 * _t38 - _t22 * _t36) * _t77;
        float _t84 = (-_t23 * _t37 - _t25 * _t39 - _t22 * _t35) * _t77;
        float _t89 = unitScale(_t82, _t81, Math.max(java.lang.Math.abs(_t84), java.lang.Math.abs(_t83)));
        float _t94 = _t81 * _t89;
        float _t96 = _t82 * _t89;
        float _t99 = _t83 * _t89;
        float _t100 = _t84 * _t89;
        float _t106 = _t94 * _t94 + (_t96 * _t96 + (_t100 * _t100 + _t99 * _t99));
        float _t108 = 1.0f / (float) java.lang.Math.sqrt(_t106);
        float _t110 = t * Math.atan2((float) java.lang.Math.sqrt(_t106), _t80 * _t89);
        float _t117 = _t79 * Math.sinWithCos(_t110);
        float _t118 = _t79 * Math.cosWithSin(_t110);
        float _t120, _t121, _t122, _t123;
        if (_t106 > 0.0f) {
            _t120 = _t108 * _t94;
            _t121 = _t108 * _t99;
            _t122 = _t108 * _t96;
            _t123 = _t108 * _t100;
        } else {
            _t120 = _t62;
            _t121 = _t60;
            _t122 = -_t61;
            _t123 = -_t59;
        }
        if (_t52 * _t53 > 0.0f) {
            if (_t80 < 0.0f) {
                if ((epsilon == 0.0f ? _t106 : _t81 * _t81 + (_t82 * _t82 + (_t84 * _t84 + _t83 * _t83))) <= epsilon) {
                    dest[destOffset] = (_t118 * _t60 - _t117 * _t59) * _t26_inv;
                    dest[destOffset + 1] = (_t117 * _t60 + _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = (_t118 * _t62 - _t117 * _t61) * _t26_inv;
                    dest[destOffset + 3] = (_t117 * _t62 + _t118 * _t61) * _t26_inv;
                } else {
                    dest[destOffset] = (_t117 * _t123 + _t118 * _t60) * _t26_inv;
                    dest[destOffset + 1] = (_t117 * _t121 + _t118 * _t59) * _t26_inv;
                    dest[destOffset + 2] = (_t117 * _t122 + _t118 * _t62) * _t26_inv;
                    dest[destOffset + 3] = (_t117 * _t120 + _t118 * _t61) * _t26_inv;
                }
            } else {
                dest[destOffset] = (_t117 * _t123 + _t118 * _t60) * _t26_inv;
                dest[destOffset + 1] = (_t117 * _t121 + _t118 * _t59) * _t26_inv;
                dest[destOffset + 2] = (_t117 * _t122 + _t118 * _t62) * _t26_inv;
                dest[destOffset + 3] = (_t117 * _t120 + _t118 * _t61) * _t26_inv;
            }
        } else {
            dest[destOffset] = t * (_otherx - _selfx) + _selfx;
            dest[destOffset + 1] = t * (_othery - _selfy) + _selfy;
            dest[destOffset + 2] = t * (_otherz - _selfz) + _selfz;
            dest[destOffset + 3] = t * (_otherw - _selfw) + _selfw;
        }
        return dest;
    }

    public static float[] absolute_scalar(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = java.lang.Math.abs(src[srcOffset]);
        dest[destOffset + 1] = java.lang.Math.abs(_selfy);
        dest[destOffset + 2] = java.lang.Math.abs(_selfz);
        dest[destOffset + 3] = java.lang.Math.abs(_selfw);
        return dest;
    }

    public static float[] addScaled_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float bX, float bY, float bZ, float bW, float scalar) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            dest[destOffset] = java.lang.Math.fma(scalar, bX, src[srcOffset]);
            dest[destOffset + 1] = java.lang.Math.fma(scalar, bY, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(scalar, bZ, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(scalar, bW, _selfw);
            return dest;
        } else {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            dest[destOffset] = scalar * bX + src[srcOffset];
            dest[destOffset + 1] = scalar * bY + _selfy;
            dest[destOffset + 2] = scalar * bZ + _selfz;
            dest[destOffset + 3] = scalar * bW + _selfw;
            return dest;
        }
    }

    public static float[] addScaled_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] b, int bOffset, float scalar) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _by = b[bOffset + 1];
            float _bz = b[bOffset + 2];
            float _bw = b[bOffset + 3];
            dest[destOffset] = java.lang.Math.fma(scalar, b[bOffset], src[srcOffset]);
            dest[destOffset + 1] = java.lang.Math.fma(scalar, _by, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(scalar, _bz, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(scalar, _bw, _selfw);
            return dest;
        } else {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _by = b[bOffset + 1];
            float _bz = b[bOffset + 2];
            float _bw = b[bOffset + 3];
            dest[destOffset] = scalar * b[bOffset] + src[srcOffset];
            dest[destOffset + 1] = scalar * _by + _selfy;
            dest[destOffset + 2] = scalar * _bz + _selfz;
            dest[destOffset + 3] = scalar * _bw + _selfw;
            return dest;
        }
    }

    public static float[] addScaled_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] b, int bOffset, float[] c, int cOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _by = b[bOffset + 1];
            float _bz = b[bOffset + 2];
            float _bw = b[bOffset + 3];
            float _cy = c[cOffset + 1];
            float _cz = c[cOffset + 2];
            float _cw = c[cOffset + 3];
            dest[destOffset] = java.lang.Math.fma(b[bOffset], c[cOffset], src[srcOffset]);
            dest[destOffset + 1] = java.lang.Math.fma(_by, _cy, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(_bz, _cz, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(_bw, _cw, _selfw);
            return dest;
        } else {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _by = b[bOffset + 1];
            float _bz = b[bOffset + 2];
            float _bw = b[bOffset + 3];
            float _cy = c[cOffset + 1];
            float _cz = c[cOffset + 2];
            float _cw = c[cOffset + 3];
            dest[destOffset] = b[bOffset] * c[cOffset] + src[srcOffset];
            dest[destOffset + 1] = _by * _cy + _selfy;
            dest[destOffset + 2] = _bz * _cz + _selfz;
            dest[destOffset + 3] = _bw * _cw + _selfw;
            return dest;
        }
    }

    public static float angleBetween_degenerate(float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleBetween_degenerate_mulAdd(src, srcOffset, otherX, otherY, otherZ, otherW);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t6 = unitScale(otherZ, otherW, Math.max(java.lang.Math.abs(otherX), java.lang.Math.abs(otherY)));
        float _t7 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t16 = otherW * _t6;
        float _t17 = _selfz * _t7;
        float _t18 = otherZ * _t6;
        float _t19 = _selfw * _t7;
        float _t20 = otherY * _t6;
        float _t21 = _selfx * _t7;
        float _t22 = otherX * _t6;
        float _t23 = _selfy * _t7;
        float _t30 = _t18 * -_t19;
        float _t31 = -_t22 * _t23;
        float _t32 = -_t22 * _t17;
        float _t33 = _t22 * -_t19;
        float _t34 = -(_t20 * _t17);
        return angleBetween_degenerate_s7acb3cff_1_fma(_t16, _t17, _t18, _t19, _t20, _t21, _t22, _t23, _t20 * -_t19, java.lang.Math.fma(_t16, _t17, _t30) - java.lang.Math.fma(_t18, _t19, _t30), java.lang.Math.fma(_t20, _t21, _t31) - java.lang.Math.fma(_t22, _t23, _t31), java.lang.Math.fma(_t18, _t21, _t32) - java.lang.Math.fma(_t22, _t17, _t32), java.lang.Math.fma(_t16, _t21, _t33) - java.lang.Math.fma(_t22, _t19, _t33), java.lang.Math.fma(_t18, _t23, _t34) - java.lang.Math.fma(_t20, _t17, _t34));
    }

    /** {@code angleBetween_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float angleBetween_degenerate_mulAdd(float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t6 = unitScale(otherZ, otherW, Math.max(java.lang.Math.abs(otherX), java.lang.Math.abs(otherY)));
        float _t7 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t16 = otherW * _t6;
        float _t17 = _selfz * _t7;
        float _t18 = otherZ * _t6;
        float _t19 = _selfw * _t7;
        float _t20 = otherY * _t6;
        float _t21 = _selfx * _t7;
        float _t22 = otherX * _t6;
        float _t23 = _selfy * _t7;
        return angleBetween_degenerate_s7acb3cff_1_mulAdd(_t16, _t17, _t18, _t19, _t20, _t21, _t22, _t23, _t16 * _t17 - _t18 * _t19, _t20 * _t21 - _t22 * _t23, _t18 * _t21 - _t22 * _t17, _t16 * _t21 - _t22 * _t19, _t18 * _t23 - _t20 * _t17);
    }

    /** Piece 2 of {@code angleBetween_degenerate}, split to fit the inline budget; reached only through it. */
    private static float angleBetween_degenerate_s7acb3cff_1_fma(float _t16, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t35, float _t48, float _t49, float _t50, float _t51, float _t52) {
        float _t53 = java.lang.Math.fma(_t16, _t23, _t35) - java.lang.Math.fma(_t20, _t19, _t35);
        float _t63 = unitScale(Math.max(java.lang.Math.abs(_t49), java.lang.Math.abs(_t50)), Math.max(java.lang.Math.abs(_t51), java.lang.Math.abs(_t52)), Math.max(java.lang.Math.abs(_t53), java.lang.Math.abs(_t48)));
        float _t70 = _t48 * _t63;
        float _t71 = _t53 * _t63;
        float _t72 = _t52 * _t63;
        float _t73 = _t51 * _t63;
        float _t74 = _t49 * _t63;
        float _t75 = _t50 * _t63;
        return Math.atan2((float) java.lang.Math.sqrt(java.lang.Math.fma(_t70, _t70, java.lang.Math.fma(_t71, _t71, java.lang.Math.fma(_t72, _t72, java.lang.Math.fma(_t73, _t73, java.lang.Math.fma(_t74, _t74, _t75 * _t75)))))), java.lang.Math.fma(_t16, _t19, java.lang.Math.fma(_t18, _t17, java.lang.Math.fma(_t22, _t21, _t20 * _t23))) * _t63);
    }

    /** Piece 2 of {@code angleBetween_degenerate}, split to fit the inline budget; reached only through it. */
    private static float angleBetween_degenerate_s7acb3cff_1_mulAdd(float _t16, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t48, float _t49, float _t50, float _t51, float _t52) {
        float _t53 = _t16 * _t23 - _t20 * _t19;
        float _t63 = unitScale(Math.max(java.lang.Math.abs(_t49), java.lang.Math.abs(_t50)), Math.max(java.lang.Math.abs(_t51), java.lang.Math.abs(_t52)), Math.max(java.lang.Math.abs(_t53), java.lang.Math.abs(_t48)));
        float _t70 = _t48 * _t63;
        float _t71 = _t53 * _t63;
        float _t72 = _t52 * _t63;
        float _t73 = _t51 * _t63;
        float _t74 = _t49 * _t63;
        float _t75 = _t50 * _t63;
        return Math.atan2((float) java.lang.Math.sqrt(_t70 * _t70 + (_t71 * _t71 + (_t72 * _t72 + (_t73 * _t73 + (_t74 * _t74 + _t75 * _t75))))), (_t16 * _t19 + (_t18 * _t17 + (_t22 * _t21 + _t20 * _t23))) * _t63);
    }

    public static float angleBetween_degenerate(float[] src, int srcOffset, float[] other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleBetween_degenerate_mulAdd(src, srcOffset, other, otherOffset);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        float _t6 = unitScale(_otherz, _otherw, Math.max(java.lang.Math.abs(_otherx), java.lang.Math.abs(_othery)));
        float _t7 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t16 = _otherw * _t6;
        float _t17 = _selfz * _t7;
        float _t18 = _otherz * _t6;
        float _t19 = _selfw * _t7;
        float _t20 = _othery * _t6;
        float _t21 = _selfx * _t7;
        float _t22 = _otherx * _t6;
        float _t23 = _selfy * _t7;
        float _t30 = _t18 * -_t19;
        float _t31 = -_t22 * _t23;
        float _t32 = -_t22 * _t17;
        float _t33 = _t22 * -_t19;
        return angleBetween_degenerate_sbffa6adf_1_fma(_t16, _t17, _t18, _t19, _t20, _t21, _t22, _t23, -(_t20 * _t17), _t20 * -_t19, java.lang.Math.fma(_t16, _t17, _t30) - java.lang.Math.fma(_t18, _t19, _t30), java.lang.Math.fma(_t20, _t21, _t31) - java.lang.Math.fma(_t22, _t23, _t31), java.lang.Math.fma(_t18, _t21, _t32) - java.lang.Math.fma(_t22, _t17, _t32), java.lang.Math.fma(_t16, _t21, _t33) - java.lang.Math.fma(_t22, _t19, _t33));
    }

    /** {@code angleBetween_degenerate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float angleBetween_degenerate_mulAdd(float[] src, int srcOffset, float[] other, int otherOffset) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _otherx = other[otherOffset];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        float _t6 = unitScale(_otherz, _otherw, Math.max(java.lang.Math.abs(_otherx), java.lang.Math.abs(_othery)));
        float _t7 = unitScale(_selfz, _selfw, Math.max(java.lang.Math.abs(_selfx), java.lang.Math.abs(_selfy)));
        float _t16 = _otherw * _t6;
        float _t17 = _selfz * _t7;
        float _t18 = _otherz * _t6;
        float _t19 = _selfw * _t7;
        float _t20 = _othery * _t6;
        float _t21 = _selfx * _t7;
        float _t22 = _otherx * _t6;
        float _t23 = _selfy * _t7;
        return angleBetween_degenerate_sbffa6adf_1_mulAdd(_t16, _t17, _t18, _t19, _t20, _t21, _t22, _t23, _t16 * _t17 - _t18 * _t19, _t20 * _t21 - _t22 * _t23, _t18 * _t21 - _t22 * _t17, _t16 * _t21 - _t22 * _t19);
    }

    /** Piece 2 of {@code angleBetween_degenerate}, split to fit the inline budget; reached only through it. */
    private static float angleBetween_degenerate_sbffa6adf_1_fma(float _t16, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t34, float _t35, float _t48, float _t49, float _t50, float _t51) {
        float _t52 = java.lang.Math.fma(_t18, _t23, _t34) - java.lang.Math.fma(_t20, _t17, _t34);
        float _t53 = java.lang.Math.fma(_t16, _t23, _t35) - java.lang.Math.fma(_t20, _t19, _t35);
        float _t63 = unitScale(Math.max(java.lang.Math.abs(_t49), java.lang.Math.abs(_t50)), Math.max(java.lang.Math.abs(_t51), java.lang.Math.abs(_t52)), Math.max(java.lang.Math.abs(_t53), java.lang.Math.abs(_t48)));
        float _t70 = _t48 * _t63;
        float _t71 = _t53 * _t63;
        float _t72 = _t52 * _t63;
        float _t73 = _t51 * _t63;
        float _t74 = _t49 * _t63;
        float _t75 = _t50 * _t63;
        return Math.atan2((float) java.lang.Math.sqrt(java.lang.Math.fma(_t70, _t70, java.lang.Math.fma(_t71, _t71, java.lang.Math.fma(_t72, _t72, java.lang.Math.fma(_t73, _t73, java.lang.Math.fma(_t74, _t74, _t75 * _t75)))))), java.lang.Math.fma(_t16, _t19, java.lang.Math.fma(_t18, _t17, java.lang.Math.fma(_t22, _t21, _t20 * _t23))) * _t63);
    }

    /** Piece 2 of {@code angleBetween_degenerate}, split to fit the inline budget; reached only through it. */
    private static float angleBetween_degenerate_sbffa6adf_1_mulAdd(float _t16, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t48, float _t49, float _t50, float _t51) {
        float _t52 = _t18 * _t23 - _t20 * _t17;
        float _t53 = _t16 * _t23 - _t20 * _t19;
        float _t63 = unitScale(Math.max(java.lang.Math.abs(_t49), java.lang.Math.abs(_t50)), Math.max(java.lang.Math.abs(_t51), java.lang.Math.abs(_t52)), Math.max(java.lang.Math.abs(_t53), java.lang.Math.abs(_t48)));
        float _t70 = _t48 * _t63;
        float _t71 = _t53 * _t63;
        float _t72 = _t52 * _t63;
        float _t73 = _t51 * _t63;
        float _t74 = _t49 * _t63;
        float _t75 = _t50 * _t63;
        return Math.atan2((float) java.lang.Math.sqrt(_t70 * _t70 + (_t71 * _t71 + (_t72 * _t72 + (_t73 * _t73 + (_t74 * _t74 + _t75 * _t75))))), (_t16 * _t19 + (_t18 * _t17 + (_t22 * _t21 + _t20 * _t23))) * _t63);
    }

    public static float[] clamp_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float min, float max) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = Math.min(Math.max(src[srcOffset], min), max);
        dest[destOffset + 1] = Math.min(Math.max(_selfy, min), max);
        dest[destOffset + 2] = Math.min(Math.max(_selfz, min), max);
        dest[destOffset + 3] = Math.min(Math.max(_selfw, min), max);
        return dest;
    }

    public static float[] clamp_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] min, int minOffset, float[] max, int maxOffset) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _miny = min[minOffset + 1];
        float _minz = min[minOffset + 2];
        float _minw = min[minOffset + 3];
        float _maxy = max[maxOffset + 1];
        float _maxz = max[maxOffset + 2];
        float _maxw = max[maxOffset + 3];
        dest[destOffset] = Math.min(Math.max(src[srcOffset], min[minOffset]), max[maxOffset]);
        dest[destOffset + 1] = Math.min(Math.max(_selfy, _miny), _maxy);
        dest[destOffset + 2] = Math.min(Math.max(_selfz, _minz), _maxz);
        dest[destOffset + 3] = Math.min(Math.max(_selfw, _minw), _maxw);
        return dest;
    }

    public static float[] faceforward_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float IX, float IY, float IZ, float IW, float NrefX, float NrefY, float NrefZ, float NrefW) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _t4 = java.lang.Math.fma(IW, NrefW, java.lang.Math.fma(IZ, NrefZ, java.lang.Math.fma(IX, NrefX, IY * NrefY))) < 0.0f ? 1.0f : -1.0f;
            dest[destOffset] = src[srcOffset] * _t4;
            dest[destOffset + 1] = _selfy * _t4;
            dest[destOffset + 2] = _selfz * _t4;
            dest[destOffset + 3] = _selfw * _t4;
            return dest;
        } else {
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _t4 = IW * NrefW + (IZ * NrefZ + (IX * NrefX + IY * NrefY)) < 0.0f ? 1.0f : -1.0f;
            dest[destOffset] = src[srcOffset] * _t4;
            dest[destOffset + 1] = _selfy * _t4;
            dest[destOffset + 2] = _selfz * _t4;
            dest[destOffset + 3] = _selfw * _t4;
            return dest;
        }
    }

    public static float[] faceforward_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] I, int IOffset, float[] Nref, int NrefOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return faceforward_scalar_mulAdd(dest, destOffset, src, srcOffset, I, IOffset, Nref, NrefOffset);
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t4 = java.lang.Math.fma(I[IOffset + 3], Nref[NrefOffset + 3], java.lang.Math.fma(I[IOffset + 2], Nref[NrefOffset + 2], java.lang.Math.fma(I[IOffset], Nref[NrefOffset], I[IOffset + 1] * Nref[NrefOffset + 1]))) < 0.0f ? 1.0f : -1.0f;
        dest[destOffset] = src[srcOffset] * _t4;
        dest[destOffset + 1] = _selfy * _t4;
        dest[destOffset + 2] = _selfz * _t4;
        dest[destOffset + 3] = _selfw * _t4;
        return dest;
    }

    /** {@code faceforward_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] faceforward_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] I, int IOffset, float[] Nref, int NrefOffset) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t4 = I[IOffset + 3] * Nref[NrefOffset + 3] + (I[IOffset + 2] * Nref[NrefOffset + 2] + (I[IOffset] * Nref[NrefOffset] + I[IOffset + 1] * Nref[NrefOffset + 1])) < 0.0f ? 1.0f : -1.0f;
        dest[destOffset] = src[srcOffset] * _t4;
        dest[destOffset + 1] = _selfy * _t4;
        dest[destOffset + 2] = _selfz * _t4;
        dest[destOffset + 3] = _selfw * _t4;
        return dest;
    }

    public static float[] inverse_scalar(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = 1.0f / src[srcOffset];
        dest[destOffset + 1] = 1.0f / _selfy;
        dest[destOffset + 2] = 1.0f / _selfz;
        dest[destOffset + 3] = 1.0f / _selfw;
        return dest;
    }

    public static float[] max_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float scalar) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = Math.max(src[srcOffset], scalar);
        dest[destOffset + 1] = Math.max(_selfy, scalar);
        dest[destOffset + 2] = Math.max(_selfz, scalar);
        dest[destOffset + 3] = Math.max(_selfw, scalar);
        return dest;
    }

    public static float[] max_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = Math.max(src[srcOffset], otherX);
        dest[destOffset + 1] = Math.max(_selfy, otherY);
        dest[destOffset + 2] = Math.max(_selfz, otherZ);
        dest[destOffset + 3] = Math.max(_selfw, otherW);
        return dest;
    }

    public static float[] max_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        dest[destOffset] = Math.max(src[srcOffset], other[otherOffset]);
        dest[destOffset + 1] = Math.max(_selfy, _othery);
        dest[destOffset + 2] = Math.max(_selfz, _otherz);
        dest[destOffset + 3] = Math.max(_selfw, _otherw);
        return dest;
    }

    public static float[] min_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float scalar) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = Math.min(src[srcOffset], scalar);
        dest[destOffset + 1] = Math.min(_selfy, scalar);
        dest[destOffset + 2] = Math.min(_selfz, scalar);
        dest[destOffset + 3] = Math.min(_selfw, scalar);
        return dest;
    }

    public static float[] min_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float otherX, float otherY, float otherZ, float otherW) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = Math.min(src[srcOffset], otherX);
        dest[destOffset + 1] = Math.min(_selfy, otherY);
        dest[destOffset + 2] = Math.min(_selfz, otherZ);
        dest[destOffset + 3] = Math.min(_selfw, otherW);
        return dest;
    }

    public static float[] min_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _othery = other[otherOffset + 1];
        float _otherz = other[otherOffset + 2];
        float _otherw = other[otherOffset + 3];
        dest[destOffset] = Math.min(src[srcOffset], other[otherOffset]);
        dest[destOffset + 1] = Math.min(_selfy, _othery);
        dest[destOffset + 2] = Math.min(_selfz, _otherz);
        dest[destOffset + 3] = Math.min(_selfw, _otherw);
        return dest;
    }

    public static float[] normalize_scalar(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _t3 = java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
            float _t4 = 1.0f / (float) java.lang.Math.sqrt(_t3);
            if (_t3 != 0.0f) {
                dest[destOffset] = _selfx * _t4;
                dest[destOffset + 1] = _selfy * _t4;
                dest[destOffset + 2] = _selfz * _t4;
                dest[destOffset + 3] = _selfw * _t4;
            } else {
                dest[destOffset] = 0.0f;
                dest[destOffset + 1] = 0.0f;
                dest[destOffset + 2] = 0.0f;
                dest[destOffset + 3] = 0.0f;
            }
            return dest;
        } else {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _t3 = _selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy));
            float _t4 = 1.0f / (float) java.lang.Math.sqrt(_t3);
            if (_t3 != 0.0f) {
                dest[destOffset] = _selfx * _t4;
                dest[destOffset + 1] = _selfy * _t4;
                dest[destOffset + 2] = _selfz * _t4;
                dest[destOffset + 3] = _selfw * _t4;
            } else {
                dest[destOffset] = 0.0f;
                dest[destOffset + 1] = 0.0f;
                dest[destOffset + 2] = 0.0f;
                dest[destOffset + 3] = 0.0f;
            }
            return dest;
        }
    }

    public static float[] normalizeMul_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float length) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _t3 = java.lang.Math.fma(_selfw, _selfw, java.lang.Math.fma(_selfz, _selfz, java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy)));
            float _t5 = length / (float) java.lang.Math.sqrt(_t3);
            if (_t3 != 0.0f) {
                dest[destOffset] = _selfx * _t5;
                dest[destOffset + 1] = _selfy * _t5;
                dest[destOffset + 2] = _selfz * _t5;
                dest[destOffset + 3] = _selfw * _t5;
            } else {
                dest[destOffset] = 0.0f;
                dest[destOffset + 1] = 0.0f;
                dest[destOffset + 2] = 0.0f;
                dest[destOffset + 3] = 0.0f;
            }
            return dest;
        } else {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _t3 = _selfw * _selfw + (_selfz * _selfz + (_selfx * _selfx + _selfy * _selfy));
            float _t5 = length / (float) java.lang.Math.sqrt(_t3);
            if (_t3 != 0.0f) {
                dest[destOffset] = _selfx * _t5;
                dest[destOffset + 1] = _selfy * _t5;
                dest[destOffset + 2] = _selfz * _t5;
                dest[destOffset + 3] = _selfw * _t5;
            } else {
                dest[destOffset] = 0.0f;
                dest[destOffset + 1] = 0.0f;
                dest[destOffset + 2] = 0.0f;
                dest[destOffset + 3] = 0.0f;
            }
            return dest;
        }
    }

    public static float[] outerProduct_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float rowX, float rowY, float rowZ, float rowW) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = rowX * _selfx;
        dest[destOffset + 1] = rowX * _selfy;
        dest[destOffset + 2] = rowX * _selfz;
        dest[destOffset + 3] = rowX * _selfw;
        dest[destOffset + 4] = rowY * _selfx;
        dest[destOffset + 5] = rowY * _selfy;
        dest[destOffset + 6] = rowY * _selfz;
        dest[destOffset + 7] = rowY * _selfw;
        dest[destOffset + 8] = rowZ * _selfx;
        dest[destOffset + 9] = rowZ * _selfy;
        dest[destOffset + 10] = rowZ * _selfz;
        dest[destOffset + 11] = rowZ * _selfw;
        dest[destOffset + 12] = rowW * _selfx;
        dest[destOffset + 13] = rowW * _selfy;
        dest[destOffset + 14] = rowW * _selfz;
        dest[destOffset + 15] = rowW * _selfw;
        return dest;
    }

    public static float[] outerProduct_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] row, int rowOffset) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _rowx = row[rowOffset];
        float _rowy = row[rowOffset + 1];
        float _rowz = row[rowOffset + 2];
        float _roww = row[rowOffset + 3];
        dest[destOffset] = _rowx * _selfx;
        dest[destOffset + 1] = _rowx * _selfy;
        dest[destOffset + 2] = _rowx * _selfz;
        dest[destOffset + 3] = _rowx * _selfw;
        dest[destOffset + 4] = _rowy * _selfx;
        dest[destOffset + 5] = _rowy * _selfy;
        dest[destOffset + 6] = _rowy * _selfz;
        dest[destOffset + 7] = _rowy * _selfw;
        dest[destOffset + 8] = _rowz * _selfx;
        dest[destOffset + 9] = _rowz * _selfy;
        dest[destOffset + 10] = _rowz * _selfz;
        dest[destOffset + 11] = _rowz * _selfw;
        dest[destOffset + 12] = _roww * _selfx;
        dest[destOffset + 13] = _roww * _selfy;
        dest[destOffset + 14] = _roww * _selfz;
        dest[destOffset + 15] = _roww * _selfw;
        return dest;
    }

    public static float[] project_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] onto, int ontoOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return project_scalar_mulAdd(dest, destOffset, src, srcOffset, onto, ontoOffset);
        float _ontox = onto[ontoOffset];
        float _ontoy = onto[ontoOffset + 1];
        float _ontoz = onto[ontoOffset + 2];
        float _ontow = onto[ontoOffset + 3];
        float _t9 = java.lang.Math.fma(_ontow, src[srcOffset + 3], java.lang.Math.fma(_ontoz, src[srcOffset + 2], java.lang.Math.fma(_ontox, src[srcOffset], _ontoy * src[srcOffset + 1]))) / java.lang.Math.fma(_ontow, _ontow, java.lang.Math.fma(_ontoz, _ontoz, java.lang.Math.fma(_ontox, _ontox, _ontoy * _ontoy)));
        dest[destOffset] = _ontox * _t9;
        dest[destOffset + 1] = _ontoy * _t9;
        dest[destOffset + 2] = _ontoz * _t9;
        dest[destOffset + 3] = _ontow * _t9;
        return dest;
    }

    /** {@code project_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] project_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] onto, int ontoOffset) {
        float _ontox = onto[ontoOffset];
        float _ontoy = onto[ontoOffset + 1];
        float _ontoz = onto[ontoOffset + 2];
        float _ontow = onto[ontoOffset + 3];
        float _t9 = (_ontow * src[srcOffset + 3] + (_ontoz * src[srcOffset + 2] + (_ontox * src[srcOffset] + _ontoy * src[srcOffset + 1]))) / (_ontow * _ontow + (_ontoz * _ontoz + (_ontox * _ontox + _ontoy * _ontoy)));
        dest[destOffset] = _ontox * _t9;
        dest[destOffset + 1] = _ontoy * _t9;
        dest[destOffset + 2] = _ontoz * _t9;
        dest[destOffset + 3] = _ontow * _t9;
        return dest;
    }

    public static float[] projectOnPlane_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] normal, int normalOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _normalx = normal[normalOffset];
            float _normaly = normal[normalOffset + 1];
            float _normalz = normal[normalOffset + 2];
            float _normalw = normal[normalOffset + 3];
            float _t3 = java.lang.Math.fma(_normalw, _selfw, java.lang.Math.fma(_normalz, _selfz, java.lang.Math.fma(_normalx, _selfx, _normaly * _selfy)));
            dest[destOffset] = java.lang.Math.fma(-_normalx, _t3, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(-_normaly, _t3, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(-_normalz, _t3, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(-_normalw, _t3, _selfw);
            return dest;
        } else {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _normalx = normal[normalOffset];
            float _normaly = normal[normalOffset + 1];
            float _normalz = normal[normalOffset + 2];
            float _normalw = normal[normalOffset + 3];
            float _t3 = _normalw * _selfw + (_normalz * _selfz + (_normalx * _selfx + _normaly * _selfy));
            dest[destOffset] = _selfx - _normalx * _t3;
            dest[destOffset + 1] = _selfy - _normaly * _t3;
            dest[destOffset + 2] = _selfz - _normalz * _t3;
            dest[destOffset + 3] = _selfw - _normalw * _t3;
            return dest;
        }
    }

    public static float[] reflect_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] normal, int normalOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _normalx = normal[normalOffset];
            float _normaly = normal[normalOffset + 1];
            float _normalz = normal[normalOffset + 2];
            float _normalw = normal[normalOffset + 3];
            float _t4 = 2.0f * java.lang.Math.fma(_normalw, _selfw, java.lang.Math.fma(_normalz, _selfz, java.lang.Math.fma(_normalx, _selfx, _normaly * _selfy)));
            dest[destOffset] = java.lang.Math.fma(-_normalx, _t4, _selfx);
            dest[destOffset + 1] = java.lang.Math.fma(-_normaly, _t4, _selfy);
            dest[destOffset + 2] = java.lang.Math.fma(-_normalz, _t4, _selfz);
            dest[destOffset + 3] = java.lang.Math.fma(-_normalw, _t4, _selfw);
            return dest;
        } else {
            float _selfx = src[srcOffset];
            float _selfy = src[srcOffset + 1];
            float _selfz = src[srcOffset + 2];
            float _selfw = src[srcOffset + 3];
            float _normalx = normal[normalOffset];
            float _normaly = normal[normalOffset + 1];
            float _normalz = normal[normalOffset + 2];
            float _normalw = normal[normalOffset + 3];
            float _t4 = 2.0f * (_normalw * _selfw + (_normalz * _selfz + (_normalx * _selfx + _normaly * _selfy)));
            dest[destOffset] = _selfx - _normalx * _t4;
            dest[destOffset + 1] = _selfy - _normaly * _t4;
            dest[destOffset + 2] = _selfz - _normalz * _t4;
            dest[destOffset + 3] = _selfw - _normalw * _t4;
            return dest;
        }
    }

    public static float[] refract_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float normalX, float normalY, float normalZ, float normalW, float eta) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return refract_scalar_mulAdd(dest, destOffset, src, srcOffset, normalX, normalY, normalZ, normalW, eta);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t4 = java.lang.Math.fma(normalW, _selfw, java.lang.Math.fma(normalZ, _selfz, java.lang.Math.fma(normalX, _selfx, normalY * _selfy)));
        float _t7 = java.lang.Math.fma(java.lang.Math.fma(_t4, _t4, -1.0f), eta * eta, 1.0f);
        float _t9 = java.lang.Math.fma(eta, _t4, (float) java.lang.Math.sqrt(_t7));
        if (_t7 >= 0.0f) {
            dest[destOffset] = java.lang.Math.fma(eta, _selfx, -(normalX * _t9));
            dest[destOffset + 1] = java.lang.Math.fma(eta, _selfy, -(normalY * _t9));
            dest[destOffset + 2] = java.lang.Math.fma(eta, _selfz, -(normalZ * _t9));
            dest[destOffset + 3] = java.lang.Math.fma(eta, _selfw, -(normalW * _t9));
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
            dest[destOffset + 3] = 0.0f;
        }
        return dest;
    }

    /** {@code refract_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] refract_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float normalX, float normalY, float normalZ, float normalW, float eta) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _t4 = normalW * _selfw + (normalZ * _selfz + (normalX * _selfx + normalY * _selfy));
        float _t7 = (_t4 * _t4 - 1.0f) * (eta * eta) + 1.0f;
        float _t9 = eta * _t4 + (float) java.lang.Math.sqrt(_t7);
        if (_t7 >= 0.0f) {
            dest[destOffset] = eta * _selfx - normalX * _t9;
            dest[destOffset + 1] = eta * _selfy - normalY * _t9;
            dest[destOffset + 2] = eta * _selfz - normalZ * _t9;
            dest[destOffset + 3] = eta * _selfw - normalW * _t9;
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
            dest[destOffset + 3] = 0.0f;
        }
        return dest;
    }

    public static float[] refract_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] normal, int normalOffset, float eta) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return refract_scalar_mulAdd(dest, destOffset, src, srcOffset, normal, normalOffset, eta);
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _normalx = normal[normalOffset];
        float _normaly = normal[normalOffset + 1];
        float _normalz = normal[normalOffset + 2];
        float _normalw = normal[normalOffset + 3];
        float _t4 = java.lang.Math.fma(_normalw, _selfw, java.lang.Math.fma(_normalz, _selfz, java.lang.Math.fma(_normalx, _selfx, _normaly * _selfy)));
        float _t7 = java.lang.Math.fma(java.lang.Math.fma(_t4, _t4, -1.0f), eta * eta, 1.0f);
        float _t9 = java.lang.Math.fma(eta, _t4, (float) java.lang.Math.sqrt(_t7));
        if (_t7 >= 0.0f) {
            dest[destOffset] = java.lang.Math.fma(eta, _selfx, -(_normalx * _t9));
            dest[destOffset + 1] = java.lang.Math.fma(eta, _selfy, -(_normaly * _t9));
            dest[destOffset + 2] = java.lang.Math.fma(eta, _selfz, -(_normalz * _t9));
            dest[destOffset + 3] = java.lang.Math.fma(eta, _selfw, -(_normalw * _t9));
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
            dest[destOffset + 3] = 0.0f;
        }
        return dest;
    }

    /** {@code refract_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] refract_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] normal, int normalOffset, float eta) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _normalx = normal[normalOffset];
        float _normaly = normal[normalOffset + 1];
        float _normalz = normal[normalOffset + 2];
        float _normalw = normal[normalOffset + 3];
        float _t4 = _normalw * _selfw + (_normalz * _selfz + (_normalx * _selfx + _normaly * _selfy));
        float _t7 = (_t4 * _t4 - 1.0f) * (eta * eta) + 1.0f;
        float _t9 = eta * _t4 + (float) java.lang.Math.sqrt(_t7);
        if (_t7 >= 0.0f) {
            dest[destOffset] = eta * _selfx - _normalx * _t9;
            dest[destOffset + 1] = eta * _selfy - _normaly * _t9;
            dest[destOffset + 2] = eta * _selfz - _normalz * _t9;
            dest[destOffset + 3] = eta * _selfw - _normalw * _t9;
        } else {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = 0.0f;
            dest[destOffset + 3] = 0.0f;
        }
        return dest;
    }

    public static float[] smoothstep_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float edge0, float edge1) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return smoothstep_scalar_mulAdd(dest, destOffset, src, srcOffset, edge0, edge1);
        float _t0_inv = 1.0f / (edge1 - edge0);
        float _t13 = Math.max(0.0f, Math.min(1.0f, (src[srcOffset] - edge0) * _t0_inv));
        float _t14 = Math.max(0.0f, Math.min(1.0f, (src[srcOffset + 1] - edge0) * _t0_inv));
        float _t15 = Math.max(0.0f, Math.min(1.0f, (src[srcOffset + 2] - edge0) * _t0_inv));
        float _t16 = Math.max(0.0f, Math.min(1.0f, (src[srcOffset + 3] - edge0) * _t0_inv));
        dest[destOffset] = java.lang.Math.fma(-2.0f, _t13, 3.0f) * _t13 * _t13;
        dest[destOffset + 1] = java.lang.Math.fma(-2.0f, _t14, 3.0f) * _t14 * _t14;
        dest[destOffset + 2] = java.lang.Math.fma(-2.0f, _t15, 3.0f) * _t15 * _t15;
        dest[destOffset + 3] = java.lang.Math.fma(-2.0f, _t16, 3.0f) * _t16 * _t16;
        return dest;
    }

    /** {@code smoothstep_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] smoothstep_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float edge0, float edge1) {
        float _t0_inv = 1.0f / (edge1 - edge0);
        float _t13 = Math.max(0.0f, Math.min(1.0f, (src[srcOffset] - edge0) * _t0_inv));
        float _t14 = Math.max(0.0f, Math.min(1.0f, (src[srcOffset + 1] - edge0) * _t0_inv));
        float _t15 = Math.max(0.0f, Math.min(1.0f, (src[srcOffset + 2] - edge0) * _t0_inv));
        float _t16 = Math.max(0.0f, Math.min(1.0f, (src[srcOffset + 3] - edge0) * _t0_inv));
        dest[destOffset] = (3.0f - 2.0f * _t13) * _t13 * _t13;
        dest[destOffset + 1] = (3.0f - 2.0f * _t14) * _t14 * _t14;
        dest[destOffset + 2] = (3.0f - 2.0f * _t15) * _t15 * _t15;
        dest[destOffset + 3] = (3.0f - 2.0f * _t16) * _t16 * _t16;
        return dest;
    }

    public static float[] smoothstep_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] edge0, int edge0Offset, float[] edge1, int edge1Offset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return smoothstep_scalar_mulAdd(dest, destOffset, src, srcOffset, edge0, edge0Offset, edge1, edge1Offset);
        float _edge0x = edge0[edge0Offset];
        float _edge0y = edge0[edge0Offset + 1];
        float _edge0z = edge0[edge0Offset + 2];
        float _edge0w = edge0[edge0Offset + 3];
        float _t16 = Math.max(0.0f, Math.min(1.0f, (src[srcOffset] - _edge0x) / (edge1[edge1Offset] - _edge0x)));
        float _t17 = Math.max(0.0f, Math.min(1.0f, (src[srcOffset + 1] - _edge0y) / (edge1[edge1Offset + 1] - _edge0y)));
        float _t18 = Math.max(0.0f, Math.min(1.0f, (src[srcOffset + 2] - _edge0z) / (edge1[edge1Offset + 2] - _edge0z)));
        float _t19 = Math.max(0.0f, Math.min(1.0f, (src[srcOffset + 3] - _edge0w) / (edge1[edge1Offset + 3] - _edge0w)));
        dest[destOffset] = java.lang.Math.fma(-2.0f, _t16, 3.0f) * _t16 * _t16;
        dest[destOffset + 1] = java.lang.Math.fma(-2.0f, _t17, 3.0f) * _t17 * _t17;
        dest[destOffset + 2] = java.lang.Math.fma(-2.0f, _t18, 3.0f) * _t18 * _t18;
        dest[destOffset + 3] = java.lang.Math.fma(-2.0f, _t19, 3.0f) * _t19 * _t19;
        return dest;
    }

    /** {@code smoothstep_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] smoothstep_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] edge0, int edge0Offset, float[] edge1, int edge1Offset) {
        float _edge0x = edge0[edge0Offset];
        float _edge0y = edge0[edge0Offset + 1];
        float _edge0z = edge0[edge0Offset + 2];
        float _edge0w = edge0[edge0Offset + 3];
        float _t16 = Math.max(0.0f, Math.min(1.0f, (src[srcOffset] - _edge0x) / (edge1[edge1Offset] - _edge0x)));
        float _t17 = Math.max(0.0f, Math.min(1.0f, (src[srcOffset + 1] - _edge0y) / (edge1[edge1Offset + 1] - _edge0y)));
        float _t18 = Math.max(0.0f, Math.min(1.0f, (src[srcOffset + 2] - _edge0z) / (edge1[edge1Offset + 2] - _edge0z)));
        float _t19 = Math.max(0.0f, Math.min(1.0f, (src[srcOffset + 3] - _edge0w) / (edge1[edge1Offset + 3] - _edge0w)));
        dest[destOffset] = (3.0f - 2.0f * _t16) * _t16 * _t16;
        dest[destOffset + 1] = (3.0f - 2.0f * _t17) * _t17 * _t17;
        dest[destOffset + 2] = (3.0f - 2.0f * _t18) * _t18 * _t18;
        dest[destOffset + 3] = (3.0f - 2.0f * _t19) * _t19 * _t19;
        return dest;
    }

    public static float[] sqrt_scalar(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        dest[destOffset] = (float) java.lang.Math.sqrt(src[srcOffset]);
        dest[destOffset + 1] = (float) java.lang.Math.sqrt(_selfy);
        dest[destOffset + 2] = (float) java.lang.Math.sqrt(_selfz);
        dest[destOffset + 3] = (float) java.lang.Math.sqrt(_selfw);
        return dest;
    }

    public static float[] preMul_scalar(float[] dest, int destOffset, float[] src, int srcOffset, float[] mat, int matOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preMul_scalar_fma(dest, destOffset, src, srcOffset, mat, matOffset);
        return preMul_scalar_mulAdd(dest, destOffset, src, srcOffset, mat, matOffset);
    }

    /** {@code preMul_scalar} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] preMul_scalar_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] mat, int matOffset) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _mat10 = mat[matOffset + 1];
        float _mat20 = mat[matOffset + 2];
        float _mat30 = mat[matOffset + 3];
        float _mat11 = mat[matOffset + 5];
        float _mat21 = mat[matOffset + 6];
        float _mat31 = mat[matOffset + 7];
        float _mat12 = mat[matOffset + 9];
        float _mat22 = mat[matOffset + 10];
        float _mat32 = mat[matOffset + 11];
        float _mat13 = mat[matOffset + 13];
        float _mat23 = mat[matOffset + 14];
        float _mat33 = mat[matOffset + 15];
        dest[destOffset] = java.lang.Math.fma(mat[matOffset + 12], _selfw, java.lang.Math.fma(mat[matOffset + 8], _selfz, java.lang.Math.fma(mat[matOffset], _selfx, mat[matOffset + 4] * _selfy)));
        dest[destOffset + 1] = java.lang.Math.fma(_mat13, _selfw, java.lang.Math.fma(_mat12, _selfz, java.lang.Math.fma(_mat10, _selfx, _mat11 * _selfy)));
        dest[destOffset + 2] = java.lang.Math.fma(_mat23, _selfw, java.lang.Math.fma(_mat22, _selfz, java.lang.Math.fma(_mat20, _selfx, _mat21 * _selfy)));
        dest[destOffset + 3] = java.lang.Math.fma(_mat33, _selfw, java.lang.Math.fma(_mat32, _selfz, java.lang.Math.fma(_mat30, _selfx, _mat31 * _selfy)));
        return dest;
    }

    /** {@code preMul_scalar} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] preMul_scalar_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] mat, int matOffset) {
        float _selfx = src[srcOffset];
        float _selfy = src[srcOffset + 1];
        float _selfz = src[srcOffset + 2];
        float _selfw = src[srcOffset + 3];
        float _mat10 = mat[matOffset + 1];
        float _mat20 = mat[matOffset + 2];
        float _mat30 = mat[matOffset + 3];
        float _mat11 = mat[matOffset + 5];
        float _mat21 = mat[matOffset + 6];
        float _mat31 = mat[matOffset + 7];
        float _mat12 = mat[matOffset + 9];
        float _mat22 = mat[matOffset + 10];
        float _mat32 = mat[matOffset + 11];
        float _mat13 = mat[matOffset + 13];
        float _mat23 = mat[matOffset + 14];
        float _mat33 = mat[matOffset + 15];
        dest[destOffset] = mat[matOffset + 12] * _selfw + (mat[matOffset + 8] * _selfz + (mat[matOffset] * _selfx + mat[matOffset + 4] * _selfy));
        dest[destOffset + 1] = _mat13 * _selfw + (_mat12 * _selfz + (_mat10 * _selfx + _mat11 * _selfy));
        dest[destOffset + 2] = _mat23 * _selfw + (_mat22 * _selfz + (_mat20 * _selfx + _mat21 * _selfy));
        dest[destOffset + 3] = _mat33 * _selfw + (_mat32 * _selfz + (_mat30 * _selfx + _mat31 * _selfy));
        return dest;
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
}
