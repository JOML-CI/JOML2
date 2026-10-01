// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2;

/**
 * An intersection code and the components of a {@link Double2} result.
 * Use {@link #hit()} for a yes or no answer and {@link #code()} for the details.
 * A method that only tests for a hit uses 1 for a hit and 0 for a miss.
 * Triangle queries return a {@code POINT_ON_TRIANGLE_*} code. Segment queries use
 * {@code ONE_INTERSECTION}, {@code TWO_INTERSECTION} or {@code INSIDE}. The two
 * sets of constants share the values 1 through 3.
 *
 * @param code the classification, or 0 for a miss
 * @param x the {@code x} component of the result
 * @param y the {@code y} component of the result
 */
public record DoubleHit2(int code, double x, double y) {
    /** A miss has code zero and all components set to zero. */
    public static final DoubleHit2 MISS = new DoubleHit2(0, 0, 0);

    /**
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @return {@code true} if {@link #code()} is nonzero
     */
    public boolean hit() {
        return code != 0;
    }

    /** {@return whether any result component is NaN} <p>Valid input: any value, including NaN and infinities. */
    public boolean isNaN() {
        return Double.isNaN(x) || Double.isNaN(y);
    }

    /**
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @return the result as a {@link Double2}
     */
    public Double2 value() {
        return Joml.double2(x, y);
    }
}
