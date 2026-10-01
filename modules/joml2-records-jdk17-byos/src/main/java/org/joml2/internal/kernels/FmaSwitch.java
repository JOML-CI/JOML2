// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

/**
 * The {@code *Ops} kernels check {@code joml.useFma} once per call to choose fused or separate
 * operations. C2 can fold the flag into the caller. You can change it with
 * {@link org.joml2.Math#setUseFma} until the first read.
 */
public final class FmaSwitch {
    /** {@link org.joml2.Math#useFma()}, resolved once. */
    public static final boolean ON = org.joml2.Math.useFma();
    /**
     * True when strict math and {@link #ON} are both enabled. In this mode, bulk {@code lerp}
     * uses {@code fma(t, b - a, a)} for every element, just like scalar {@code lerp}. Otherwise
     * the vector loop can fuse the multiply and add while the scalar loop rounds twice. The last
     * bit can then depend on the batch size and vector width.
     */
    public static final boolean STRICT = ON && org.joml2.Math.strictMath();

    private FmaSwitch() {}
}
