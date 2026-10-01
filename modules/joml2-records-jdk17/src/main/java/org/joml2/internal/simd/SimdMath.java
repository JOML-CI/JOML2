// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.simd;

import jdk.incubator.vector.DoubleVector;
import jdk.incubator.vector.FloatVector;

/**
 * Compute {@code a*b + c} with a vector FMA, or with separate {@code mul} and {@code add}
 * operations if {@link org.joml2.Math#setUseFma} or {@code -Djoml.useFma=false} disables FMA. The
 * JIT folds the {@code static final} flag.
 * <p>The {@code *Ops} classes read {@code USE_FMA} once per call and choose either {@code _fma}
 * or {@code _mulAdd}. Both call the vector operations directly. When the JIT fails to inline
 * {@link #fma}, the vector arguments escape and must be boxed. That costs about 960 bytes per
 * Mat4 multiply.
 */
public final class SimdMath {
    public static final boolean USE_FMA = SimdSupport.USE_FMA;
    /**
     * Cache {@link org.joml2.Math#strictMath()}. Strict math uses {@link #sumInOrder} so warm-up
     * cannot change a squared length or a normalized vector. With {@code reduceLanes(ADD)}, the
     * interpreter may add lanes in sequence while the JIT adds them in pairs. Kernels call
     * {@code reduceLanes} directly in that case to avoid boxing the vector.
     */
    public static final boolean STRICT = org.joml2.Math.strictMath();
    private SimdMath() {}
    /** The lanes of {@code v} added one by one, in lane order (see {@link #STRICT}). */
    public static float sumInOrder(FloatVector v) {
        float s = v.lane(0);
        for (int i = 1, n = v.length(); i < n; i++) s += v.lane(i);
        return s;
    }
    /** The lanes of {@code v} added one by one, in lane order (see {@link #STRICT}). */
    public static double sumInOrder(DoubleVector v) {
        double s = v.lane(0);
        for (int i = 1, n = v.length(); i < n; i++) s += v.lane(i);
        return s;
    }
    public static FloatVector fma(FloatVector a, FloatVector b, FloatVector c) {
        if (USE_FMA) return a.fma(b, c);
        return a.mul(b).add(c);
    }
    public static DoubleVector fma(DoubleVector a, DoubleVector b, DoubleVector c) {
        if (USE_FMA) return a.fma(b, c);
        return a.mul(b).add(c);
    }
}
