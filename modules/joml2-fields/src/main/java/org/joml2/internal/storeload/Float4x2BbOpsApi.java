// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.storeload;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.internal.types.*;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;

public final class Float4x2BbOpsApi extends Float4x2BbOps {
    public FloatBuffer storeCMAbsolute(Float4x2Impl self, int index, FloatBuffer buf) {
        buf.put(index, self.m00);
        buf.put(index + 1, self.m10);
        buf.put(index + 2, self.m20);
        buf.put(index + 3, self.m30);
        buf.put(index + 4, self.m01);
        buf.put(index + 5, self.m11);
        buf.put(index + 6, self.m21);
        buf.put(index + 7, self.m31);
        return buf;
    }

    public Float4x2 loadCMAbsolute(Float4x2Impl self, int index, FloatBuffer buf) {
        self.m00 = buf.get(index);
        self.m10 = buf.get(index + 1);
        self.m20 = buf.get(index + 2);
        self.m30 = buf.get(index + 3);
        self.m01 = buf.get(index + 4);
        self.m11 = buf.get(index + 5);
        self.m21 = buf.get(index + 6);
        self.m31 = buf.get(index + 7);
        self.properties = self.determineProperties();
        return self;
    }

    public ByteBuffer storeCMAbsolute(Float4x2Impl self, int index, ByteBuffer buf) {
        buf.putFloat(index, self.m00);
        buf.putFloat(index + 4, self.m10);
        buf.putFloat(index + 8, self.m20);
        buf.putFloat(index + 12, self.m30);
        buf.putFloat(index + 16, self.m01);
        buf.putFloat(index + 20, self.m11);
        buf.putFloat(index + 24, self.m21);
        buf.putFloat(index + 28, self.m31);
        return buf;
    }

    public Float4x2 loadCMAbsolute(Float4x2Impl self, int index, ByteBuffer buf) {
        self.m00 = buf.getFloat(index);
        self.m10 = buf.getFloat(index + 4);
        self.m20 = buf.getFloat(index + 8);
        self.m30 = buf.getFloat(index + 12);
        self.m01 = buf.getFloat(index + 16);
        self.m11 = buf.getFloat(index + 20);
        self.m21 = buf.getFloat(index + 24);
        self.m31 = buf.getFloat(index + 28);
        self.properties = self.determineProperties();
        return self;
    }

    public DoubleBuffer storeCMAbsolute(Float4x2Impl self, int index, DoubleBuffer buf) {
        buf.put(index, self.m00);
        buf.put(index + 1, self.m10);
        buf.put(index + 2, self.m20);
        buf.put(index + 3, self.m30);
        buf.put(index + 4, self.m01);
        buf.put(index + 5, self.m11);
        buf.put(index + 6, self.m21);
        buf.put(index + 7, self.m31);
        return buf;
    }

    public Float4x2 loadCMAbsolute(Float4x2Impl self, int index, DoubleBuffer buf) {
        self.m00 = (float) buf.get(index);
        self.m10 = (float) buf.get(index + 1);
        self.m20 = (float) buf.get(index + 2);
        self.m30 = (float) buf.get(index + 3);
        self.m01 = (float) buf.get(index + 4);
        self.m11 = (float) buf.get(index + 5);
        self.m21 = (float) buf.get(index + 6);
        self.m31 = (float) buf.get(index + 7);
        self.properties = self.determineProperties();
        return self;
    }

    public ByteBuffer storeCMDoubleAbsolute(Float4x2Impl self, int index, ByteBuffer buf) {
        buf.putDouble(index, self.m00);
        buf.putDouble(index + 8, self.m10);
        buf.putDouble(index + 16, self.m20);
        buf.putDouble(index + 24, self.m30);
        buf.putDouble(index + 32, self.m01);
        buf.putDouble(index + 40, self.m11);
        buf.putDouble(index + 48, self.m21);
        buf.putDouble(index + 56, self.m31);
        return buf;
    }

    public Float4x2 loadCMDoubleAbsolute(Float4x2Impl self, int index, ByteBuffer buf) {
        self.m00 = (float) buf.getDouble(index);
        self.m10 = (float) buf.getDouble(index + 8);
        self.m20 = (float) buf.getDouble(index + 16);
        self.m30 = (float) buf.getDouble(index + 24);
        self.m01 = (float) buf.getDouble(index + 32);
        self.m11 = (float) buf.getDouble(index + 40);
        self.m21 = (float) buf.getDouble(index + 48);
        self.m31 = (float) buf.getDouble(index + 56);
        self.properties = self.determineProperties();
        return self;
    }

    public FloatBuffer storeRMAbsolute(Float4x2Impl self, int index, FloatBuffer buf) {
        buf.put(index, self.m00);
        buf.put(index + 1, self.m01);
        buf.put(index + 2, self.m10);
        buf.put(index + 3, self.m11);
        buf.put(index + 4, self.m20);
        buf.put(index + 5, self.m21);
        buf.put(index + 6, self.m30);
        buf.put(index + 7, self.m31);
        return buf;
    }

    public Float4x2 loadRMAbsolute(Float4x2Impl self, int index, FloatBuffer buf) {
        self.m00 = buf.get(index);
        self.m01 = buf.get(index + 1);
        self.m10 = buf.get(index + 2);
        self.m11 = buf.get(index + 3);
        self.m20 = buf.get(index + 4);
        self.m21 = buf.get(index + 5);
        self.m30 = buf.get(index + 6);
        self.m31 = buf.get(index + 7);
        self.properties = self.determineProperties();
        return self;
    }

    public ByteBuffer storeRMAbsolute(Float4x2Impl self, int index, ByteBuffer buf) {
        buf.putFloat(index, self.m00);
        buf.putFloat(index + 4, self.m01);
        buf.putFloat(index + 8, self.m10);
        buf.putFloat(index + 12, self.m11);
        buf.putFloat(index + 16, self.m20);
        buf.putFloat(index + 20, self.m21);
        buf.putFloat(index + 24, self.m30);
        buf.putFloat(index + 28, self.m31);
        return buf;
    }

    public Float4x2 loadRMAbsolute(Float4x2Impl self, int index, ByteBuffer buf) {
        self.m00 = buf.getFloat(index);
        self.m01 = buf.getFloat(index + 4);
        self.m10 = buf.getFloat(index + 8);
        self.m11 = buf.getFloat(index + 12);
        self.m20 = buf.getFloat(index + 16);
        self.m21 = buf.getFloat(index + 20);
        self.m30 = buf.getFloat(index + 24);
        self.m31 = buf.getFloat(index + 28);
        self.properties = self.determineProperties();
        return self;
    }

    public DoubleBuffer storeRMAbsolute(Float4x2Impl self, int index, DoubleBuffer buf) {
        buf.put(index, self.m00);
        buf.put(index + 1, self.m01);
        buf.put(index + 2, self.m10);
        buf.put(index + 3, self.m11);
        buf.put(index + 4, self.m20);
        buf.put(index + 5, self.m21);
        buf.put(index + 6, self.m30);
        buf.put(index + 7, self.m31);
        return buf;
    }

    public Float4x2 loadRMAbsolute(Float4x2Impl self, int index, DoubleBuffer buf) {
        self.m00 = (float) buf.get(index);
        self.m01 = (float) buf.get(index + 1);
        self.m10 = (float) buf.get(index + 2);
        self.m11 = (float) buf.get(index + 3);
        self.m20 = (float) buf.get(index + 4);
        self.m21 = (float) buf.get(index + 5);
        self.m30 = (float) buf.get(index + 6);
        self.m31 = (float) buf.get(index + 7);
        self.properties = self.determineProperties();
        return self;
    }

    public ByteBuffer storeRMDoubleAbsolute(Float4x2Impl self, int index, ByteBuffer buf) {
        buf.putDouble(index, self.m00);
        buf.putDouble(index + 8, self.m01);
        buf.putDouble(index + 16, self.m10);
        buf.putDouble(index + 24, self.m11);
        buf.putDouble(index + 32, self.m20);
        buf.putDouble(index + 40, self.m21);
        buf.putDouble(index + 48, self.m30);
        buf.putDouble(index + 56, self.m31);
        return buf;
    }

    public Float4x2 loadRMDoubleAbsolute(Float4x2Impl self, int index, ByteBuffer buf) {
        self.m00 = (float) buf.getDouble(index);
        self.m01 = (float) buf.getDouble(index + 8);
        self.m10 = (float) buf.getDouble(index + 16);
        self.m11 = (float) buf.getDouble(index + 24);
        self.m20 = (float) buf.getDouble(index + 32);
        self.m21 = (float) buf.getDouble(index + 40);
        self.m30 = (float) buf.getDouble(index + 48);
        self.m31 = (float) buf.getDouble(index + 56);
        self.properties = self.determineProperties();
        return self;
    }

    public FloatBuffer storeCMAbsolute(Float4x2Impl self, int index, FloatBuffer buf, int stride) {
        int _p1 = index + stride;
        buf.put(index, self.m00);
        buf.put(index + 1, self.m10);
        buf.put(index + 2, self.m20);
        buf.put(index + 3, self.m30);
        buf.put(_p1, self.m01);
        buf.put(_p1 + 1, self.m11);
        buf.put(_p1 + 2, self.m21);
        buf.put(_p1 + 3, self.m31);
        return buf;
    }

    public Float4x2 loadCMAbsolute(Float4x2Impl self, int index, FloatBuffer buf, int stride) {
        int _p1 = index + stride;
        self.m00 = buf.get(index);
        self.m10 = buf.get(index + 1);
        self.m20 = buf.get(index + 2);
        self.m30 = buf.get(index + 3);
        self.m01 = buf.get(_p1);
        self.m11 = buf.get(_p1 + 1);
        self.m21 = buf.get(_p1 + 2);
        self.m31 = buf.get(_p1 + 3);
        self.properties = self.determineProperties();
        return self;
    }

    public ByteBuffer storeCMAbsolute(Float4x2Impl self, int index, ByteBuffer buf, int stride) {
        int _ps = stride * 4;
        int _p1 = index + _ps;
        buf.putFloat(index, self.m00);
        buf.putFloat(index + 4, self.m10);
        buf.putFloat(index + 8, self.m20);
        buf.putFloat(index + 12, self.m30);
        buf.putFloat(_p1, self.m01);
        buf.putFloat(_p1 + 4, self.m11);
        buf.putFloat(_p1 + 8, self.m21);
        buf.putFloat(_p1 + 12, self.m31);
        return buf;
    }

    public Float4x2 loadCMAbsolute(Float4x2Impl self, int index, ByteBuffer buf, int stride) {
        int _ps = stride * 4;
        int _p1 = index + _ps;
        self.m00 = buf.getFloat(index);
        self.m10 = buf.getFloat(index + 4);
        self.m20 = buf.getFloat(index + 8);
        self.m30 = buf.getFloat(index + 12);
        self.m01 = buf.getFloat(_p1);
        self.m11 = buf.getFloat(_p1 + 4);
        self.m21 = buf.getFloat(_p1 + 8);
        self.m31 = buf.getFloat(_p1 + 12);
        self.properties = self.determineProperties();
        return self;
    }

    public DoubleBuffer storeCMAbsolute(Float4x2Impl self, int index, DoubleBuffer buf, int stride) {
        int _p1 = index + stride;
        buf.put(index, self.m00);
        buf.put(index + 1, self.m10);
        buf.put(index + 2, self.m20);
        buf.put(index + 3, self.m30);
        buf.put(_p1, self.m01);
        buf.put(_p1 + 1, self.m11);
        buf.put(_p1 + 2, self.m21);
        buf.put(_p1 + 3, self.m31);
        return buf;
    }

    public Float4x2 loadCMAbsolute(Float4x2Impl self, int index, DoubleBuffer buf, int stride) {
        int _p1 = index + stride;
        self.m00 = (float) buf.get(index);
        self.m10 = (float) buf.get(index + 1);
        self.m20 = (float) buf.get(index + 2);
        self.m30 = (float) buf.get(index + 3);
        self.m01 = (float) buf.get(_p1);
        self.m11 = (float) buf.get(_p1 + 1);
        self.m21 = (float) buf.get(_p1 + 2);
        self.m31 = (float) buf.get(_p1 + 3);
        self.properties = self.determineProperties();
        return self;
    }

    public ByteBuffer storeCMDoubleAbsolute(Float4x2Impl self, int index, ByteBuffer buf, int stride) {
        int _ps = stride * 8;
        int _p1 = index + _ps;
        buf.putDouble(index, self.m00);
        buf.putDouble(index + 8, self.m10);
        buf.putDouble(index + 16, self.m20);
        buf.putDouble(index + 24, self.m30);
        buf.putDouble(_p1, self.m01);
        buf.putDouble(_p1 + 8, self.m11);
        buf.putDouble(_p1 + 16, self.m21);
        buf.putDouble(_p1 + 24, self.m31);
        return buf;
    }

    public Float4x2 loadCMDoubleAbsolute(Float4x2Impl self, int index, ByteBuffer buf, int stride) {
        int _ps = stride * 8;
        int _p1 = index + _ps;
        self.m00 = (float) buf.getDouble(index);
        self.m10 = (float) buf.getDouble(index + 8);
        self.m20 = (float) buf.getDouble(index + 16);
        self.m30 = (float) buf.getDouble(index + 24);
        self.m01 = (float) buf.getDouble(_p1);
        self.m11 = (float) buf.getDouble(_p1 + 8);
        self.m21 = (float) buf.getDouble(_p1 + 16);
        self.m31 = (float) buf.getDouble(_p1 + 24);
        self.properties = self.determineProperties();
        return self;
    }

    public FloatBuffer storeRMAbsolute(Float4x2Impl self, int index, FloatBuffer buf, int stride) {
        int _p1 = index + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        buf.put(index, self.m00);
        buf.put(index + 1, self.m01);
        buf.put(_p1, self.m10);
        buf.put(_p1 + 1, self.m11);
        buf.put(_p2, self.m20);
        buf.put(_p2 + 1, self.m21);
        buf.put(_p3, self.m30);
        buf.put(_p3 + 1, self.m31);
        return buf;
    }

    public Float4x2 loadRMAbsolute(Float4x2Impl self, int index, FloatBuffer buf, int stride) {
        int _p1 = index + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        self.m00 = buf.get(index);
        self.m01 = buf.get(index + 1);
        self.m10 = buf.get(_p1);
        self.m11 = buf.get(_p1 + 1);
        self.m20 = buf.get(_p2);
        self.m21 = buf.get(_p2 + 1);
        self.m30 = buf.get(_p3);
        self.m31 = buf.get(_p3 + 1);
        self.properties = self.determineProperties();
        return self;
    }

    public ByteBuffer storeRMAbsolute(Float4x2Impl self, int index, ByteBuffer buf, int stride) {
        int _ps = stride * 4;
        int _p1 = index + _ps;
        int _p2 = _p1 + _ps;
        int _p3 = _p2 + _ps;
        buf.putFloat(index, self.m00);
        buf.putFloat(index + 4, self.m01);
        buf.putFloat(_p1, self.m10);
        buf.putFloat(_p1 + 4, self.m11);
        buf.putFloat(_p2, self.m20);
        buf.putFloat(_p2 + 4, self.m21);
        buf.putFloat(_p3, self.m30);
        buf.putFloat(_p3 + 4, self.m31);
        return buf;
    }

    public Float4x2 loadRMAbsolute(Float4x2Impl self, int index, ByteBuffer buf, int stride) {
        int _ps = stride * 4;
        int _p1 = index + _ps;
        int _p2 = _p1 + _ps;
        int _p3 = _p2 + _ps;
        self.m00 = buf.getFloat(index);
        self.m01 = buf.getFloat(index + 4);
        self.m10 = buf.getFloat(_p1);
        self.m11 = buf.getFloat(_p1 + 4);
        self.m20 = buf.getFloat(_p2);
        self.m21 = buf.getFloat(_p2 + 4);
        self.m30 = buf.getFloat(_p3);
        self.m31 = buf.getFloat(_p3 + 4);
        self.properties = self.determineProperties();
        return self;
    }

    public DoubleBuffer storeRMAbsolute(Float4x2Impl self, int index, DoubleBuffer buf, int stride) {
        int _p1 = index + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        buf.put(index, self.m00);
        buf.put(index + 1, self.m01);
        buf.put(_p1, self.m10);
        buf.put(_p1 + 1, self.m11);
        buf.put(_p2, self.m20);
        buf.put(_p2 + 1, self.m21);
        buf.put(_p3, self.m30);
        buf.put(_p3 + 1, self.m31);
        return buf;
    }

    public Float4x2 loadRMAbsolute(Float4x2Impl self, int index, DoubleBuffer buf, int stride) {
        int _p1 = index + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        self.m00 = (float) buf.get(index);
        self.m01 = (float) buf.get(index + 1);
        self.m10 = (float) buf.get(_p1);
        self.m11 = (float) buf.get(_p1 + 1);
        self.m20 = (float) buf.get(_p2);
        self.m21 = (float) buf.get(_p2 + 1);
        self.m30 = (float) buf.get(_p3);
        self.m31 = (float) buf.get(_p3 + 1);
        self.properties = self.determineProperties();
        return self;
    }

    public ByteBuffer storeRMDoubleAbsolute(Float4x2Impl self, int index, ByteBuffer buf, int stride) {
        int _ps = stride * 8;
        int _p1 = index + _ps;
        int _p2 = _p1 + _ps;
        int _p3 = _p2 + _ps;
        buf.putDouble(index, self.m00);
        buf.putDouble(index + 8, self.m01);
        buf.putDouble(_p1, self.m10);
        buf.putDouble(_p1 + 8, self.m11);
        buf.putDouble(_p2, self.m20);
        buf.putDouble(_p2 + 8, self.m21);
        buf.putDouble(_p3, self.m30);
        buf.putDouble(_p3 + 8, self.m31);
        return buf;
    }

    public Float4x2 loadRMDoubleAbsolute(Float4x2Impl self, int index, ByteBuffer buf, int stride) {
        int _ps = stride * 8;
        int _p1 = index + _ps;
        int _p2 = _p1 + _ps;
        int _p3 = _p2 + _ps;
        self.m00 = (float) buf.getDouble(index);
        self.m01 = (float) buf.getDouble(index + 8);
        self.m10 = (float) buf.getDouble(_p1);
        self.m11 = (float) buf.getDouble(_p1 + 8);
        self.m20 = (float) buf.getDouble(_p2);
        self.m21 = (float) buf.getDouble(_p2 + 8);
        self.m30 = (float) buf.getDouble(_p3);
        self.m31 = (float) buf.getDouble(_p3 + 8);
        self.properties = self.determineProperties();
        return self;
    }
}
