// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.storeload;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.internal.types.*;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

public final class Double4x2SegOpsMS extends Double4x2SegOps {
    public MemorySegment storeCMFloat(Double4x2Impl self, long offset, MemorySegment dest) {
        java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
        dest.set(_JAVA_FLOAT_UNALIGNED, offset, (float) self.data[0]);
        dest.set(_JAVA_FLOAT_UNALIGNED, offset + 4L, (float) self.data[1]);
        dest.set(_JAVA_FLOAT_UNALIGNED, offset + 8L, (float) self.data[2]);
        dest.set(_JAVA_FLOAT_UNALIGNED, offset + 12L, (float) self.data[3]);
        dest.set(_JAVA_FLOAT_UNALIGNED, offset + 16L, (float) self.data[4]);
        dest.set(_JAVA_FLOAT_UNALIGNED, offset + 20L, (float) self.data[5]);
        dest.set(_JAVA_FLOAT_UNALIGNED, offset + 24L, (float) self.data[6]);
        dest.set(_JAVA_FLOAT_UNALIGNED, offset + 28L, (float) self.data[7]);
        return dest;
    }

    public Double4x2 loadCMFloat(Double4x2Impl self, long offset, MemorySegment src) {
        java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
        self.data[0] = src.get(_JAVA_FLOAT_UNALIGNED, offset);
        self.data[1] = src.get(_JAVA_FLOAT_UNALIGNED, offset + 4L);
        self.data[2] = src.get(_JAVA_FLOAT_UNALIGNED, offset + 8L);
        self.data[3] = src.get(_JAVA_FLOAT_UNALIGNED, offset + 12L);
        self.data[4] = src.get(_JAVA_FLOAT_UNALIGNED, offset + 16L);
        self.data[5] = src.get(_JAVA_FLOAT_UNALIGNED, offset + 20L);
        self.data[6] = src.get(_JAVA_FLOAT_UNALIGNED, offset + 24L);
        self.data[7] = src.get(_JAVA_FLOAT_UNALIGNED, offset + 28L);
        self.properties = self.determineProperties();
        return self;
    }

    public MemorySegment storeRM(Double4x2Impl self, long offset, MemorySegment dest) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset, self.data[0]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 8L, self.data[4]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 16L, self.data[1]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 24L, self.data[5]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 32L, self.data[2]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 40L, self.data[6]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 48L, self.data[3]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 56L, self.data[7]);
        return dest;
    }

    public Double4x2 loadRM(Double4x2Impl self, long offset, MemorySegment src) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
        self.data[0] = src.get(_JAVA_DOUBLE_UNALIGNED, offset);
        self.data[4] = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 8L);
        self.data[1] = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 16L);
        self.data[5] = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 24L);
        self.data[2] = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 32L);
        self.data[6] = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 40L);
        self.data[3] = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 48L);
        self.data[7] = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 56L);
        self.properties = self.determineProperties();
        return self;
    }

    public MemorySegment storeRMFloat(Double4x2Impl self, long offset, MemorySegment dest) {
        java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
        dest.set(_JAVA_FLOAT_UNALIGNED, offset, (float) self.data[0]);
        dest.set(_JAVA_FLOAT_UNALIGNED, offset + 4L, (float) self.data[4]);
        dest.set(_JAVA_FLOAT_UNALIGNED, offset + 8L, (float) self.data[1]);
        dest.set(_JAVA_FLOAT_UNALIGNED, offset + 12L, (float) self.data[5]);
        dest.set(_JAVA_FLOAT_UNALIGNED, offset + 16L, (float) self.data[2]);
        dest.set(_JAVA_FLOAT_UNALIGNED, offset + 20L, (float) self.data[6]);
        dest.set(_JAVA_FLOAT_UNALIGNED, offset + 24L, (float) self.data[3]);
        dest.set(_JAVA_FLOAT_UNALIGNED, offset + 28L, (float) self.data[7]);
        return dest;
    }

    public Double4x2 loadRMFloat(Double4x2Impl self, long offset, MemorySegment src) {
        java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
        self.data[0] = src.get(_JAVA_FLOAT_UNALIGNED, offset);
        self.data[4] = src.get(_JAVA_FLOAT_UNALIGNED, offset + 4L);
        self.data[1] = src.get(_JAVA_FLOAT_UNALIGNED, offset + 8L);
        self.data[5] = src.get(_JAVA_FLOAT_UNALIGNED, offset + 12L);
        self.data[2] = src.get(_JAVA_FLOAT_UNALIGNED, offset + 16L);
        self.data[6] = src.get(_JAVA_FLOAT_UNALIGNED, offset + 20L);
        self.data[3] = src.get(_JAVA_FLOAT_UNALIGNED, offset + 24L);
        self.data[7] = src.get(_JAVA_FLOAT_UNALIGNED, offset + 28L);
        self.properties = self.determineProperties();
        return self;
    }

    public MemorySegment storeCM(Double4x2Impl self, long offset, MemorySegment dest, int stride) {
        long _ps = stride * 8L;
        long _p1 = offset + _ps;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset, self.data[0]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 8, self.data[1]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 16, self.data[2]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 24, self.data[3]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, _p1, self.data[4]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, _p1 + 8, self.data[5]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, _p1 + 16, self.data[6]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, _p1 + 24, self.data[7]);
        return dest;
    }

    public Double4x2 loadCM(Double4x2Impl self, long offset, MemorySegment src, int stride) {
        long _ps = stride * 8L;
        long _p1 = offset + _ps;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
        self.data[0] = src.get(_JAVA_DOUBLE_UNALIGNED, offset);
        self.data[1] = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 8);
        self.data[2] = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 16);
        self.data[3] = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 24);
        self.data[4] = src.get(_JAVA_DOUBLE_UNALIGNED, _p1);
        self.data[5] = src.get(_JAVA_DOUBLE_UNALIGNED, _p1 + 8);
        self.data[6] = src.get(_JAVA_DOUBLE_UNALIGNED, _p1 + 16);
        self.data[7] = src.get(_JAVA_DOUBLE_UNALIGNED, _p1 + 24);
        self.properties = self.determineProperties();
        return self;
    }

    public MemorySegment storeCMFloat(Double4x2Impl self, long offset, MemorySegment dest, int stride) {
        long _ps = stride * 4L;
        long _p1 = offset + _ps;
        java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
        dest.set(_JAVA_FLOAT_UNALIGNED, offset, (float) self.data[0]);
        dest.set(_JAVA_FLOAT_UNALIGNED, offset + 4, (float) self.data[1]);
        dest.set(_JAVA_FLOAT_UNALIGNED, offset + 8, (float) self.data[2]);
        dest.set(_JAVA_FLOAT_UNALIGNED, offset + 12, (float) self.data[3]);
        dest.set(_JAVA_FLOAT_UNALIGNED, _p1, (float) self.data[4]);
        dest.set(_JAVA_FLOAT_UNALIGNED, _p1 + 4, (float) self.data[5]);
        dest.set(_JAVA_FLOAT_UNALIGNED, _p1 + 8, (float) self.data[6]);
        dest.set(_JAVA_FLOAT_UNALIGNED, _p1 + 12, (float) self.data[7]);
        return dest;
    }

    public Double4x2 loadCMFloat(Double4x2Impl self, long offset, MemorySegment src, int stride) {
        long _ps = stride * 4L;
        long _p1 = offset + _ps;
        java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
        self.data[0] = src.get(_JAVA_FLOAT_UNALIGNED, offset);
        self.data[1] = src.get(_JAVA_FLOAT_UNALIGNED, offset + 4);
        self.data[2] = src.get(_JAVA_FLOAT_UNALIGNED, offset + 8);
        self.data[3] = src.get(_JAVA_FLOAT_UNALIGNED, offset + 12);
        self.data[4] = src.get(_JAVA_FLOAT_UNALIGNED, _p1);
        self.data[5] = src.get(_JAVA_FLOAT_UNALIGNED, _p1 + 4);
        self.data[6] = src.get(_JAVA_FLOAT_UNALIGNED, _p1 + 8);
        self.data[7] = src.get(_JAVA_FLOAT_UNALIGNED, _p1 + 12);
        self.properties = self.determineProperties();
        return self;
    }

    public MemorySegment storeRM(Double4x2Impl self, long offset, MemorySegment dest, int stride) {
        long _ps = stride * 8L;
        long _p1 = offset + _ps;
        long _p2 = _p1 + _ps;
        long _p3 = _p2 + _ps;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset, self.data[0]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 8, self.data[4]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, _p1, self.data[1]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, _p1 + 8, self.data[5]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, _p2, self.data[2]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, _p2 + 8, self.data[6]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, _p3, self.data[3]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, _p3 + 8, self.data[7]);
        return dest;
    }

    public Double4x2 loadRM(Double4x2Impl self, long offset, MemorySegment src, int stride) {
        long _ps = stride * 8L;
        long _p1 = offset + _ps;
        long _p2 = _p1 + _ps;
        long _p3 = _p2 + _ps;
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
        self.data[0] = src.get(_JAVA_DOUBLE_UNALIGNED, offset);
        self.data[4] = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 8);
        self.data[1] = src.get(_JAVA_DOUBLE_UNALIGNED, _p1);
        self.data[5] = src.get(_JAVA_DOUBLE_UNALIGNED, _p1 + 8);
        self.data[2] = src.get(_JAVA_DOUBLE_UNALIGNED, _p2);
        self.data[6] = src.get(_JAVA_DOUBLE_UNALIGNED, _p2 + 8);
        self.data[3] = src.get(_JAVA_DOUBLE_UNALIGNED, _p3);
        self.data[7] = src.get(_JAVA_DOUBLE_UNALIGNED, _p3 + 8);
        self.properties = self.determineProperties();
        return self;
    }

    public MemorySegment storeRMFloat(Double4x2Impl self, long offset, MemorySegment dest, int stride) {
        long _ps = stride * 4L;
        long _p1 = offset + _ps;
        long _p2 = _p1 + _ps;
        long _p3 = _p2 + _ps;
        java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
        dest.set(_JAVA_FLOAT_UNALIGNED, offset, (float) self.data[0]);
        dest.set(_JAVA_FLOAT_UNALIGNED, offset + 4, (float) self.data[4]);
        dest.set(_JAVA_FLOAT_UNALIGNED, _p1, (float) self.data[1]);
        dest.set(_JAVA_FLOAT_UNALIGNED, _p1 + 4, (float) self.data[5]);
        dest.set(_JAVA_FLOAT_UNALIGNED, _p2, (float) self.data[2]);
        dest.set(_JAVA_FLOAT_UNALIGNED, _p2 + 4, (float) self.data[6]);
        dest.set(_JAVA_FLOAT_UNALIGNED, _p3, (float) self.data[3]);
        dest.set(_JAVA_FLOAT_UNALIGNED, _p3 + 4, (float) self.data[7]);
        return dest;
    }

    public Double4x2 loadRMFloat(Double4x2Impl self, long offset, MemorySegment src, int stride) {
        long _ps = stride * 4L;
        long _p1 = offset + _ps;
        long _p2 = _p1 + _ps;
        long _p3 = _p2 + _ps;
        java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
        self.data[0] = src.get(_JAVA_FLOAT_UNALIGNED, offset);
        self.data[4] = src.get(_JAVA_FLOAT_UNALIGNED, offset + 4);
        self.data[1] = src.get(_JAVA_FLOAT_UNALIGNED, _p1);
        self.data[5] = src.get(_JAVA_FLOAT_UNALIGNED, _p1 + 4);
        self.data[2] = src.get(_JAVA_FLOAT_UNALIGNED, _p2);
        self.data[6] = src.get(_JAVA_FLOAT_UNALIGNED, _p2 + 4);
        self.data[3] = src.get(_JAVA_FLOAT_UNALIGNED, _p3);
        self.data[7] = src.get(_JAVA_FLOAT_UNALIGNED, _p3 + 4);
        self.properties = self.determineProperties();
        return self;
    }

    public MemorySegment storeCM(Double4x2Impl self, long offset, MemorySegment dest) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset, self.data[0]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 8L, self.data[1]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 16L, self.data[2]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 24L, self.data[3]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 32L, self.data[4]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 40L, self.data[5]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 48L, self.data[6]);
        dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 56L, self.data[7]);
        return dest;
    }

    public Double4x2 loadCM(Double4x2Impl self, long offset, MemorySegment src) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
        self.data[0] = src.get(_JAVA_DOUBLE_UNALIGNED, offset);
        self.data[1] = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 8L);
        self.data[2] = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 16L);
        self.data[3] = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 24L);
        self.data[4] = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 32L);
        self.data[5] = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 40L);
        self.data[6] = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 48L);
        self.data[7] = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 56L);
        self.properties = self.determineProperties();
        return self;
    }
}
