// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2;

/**
 * An intersection code and the components of a {@link Double4} result.
 * Use {@link #hit()} for a yes or no answer and {@link #code()} for the details.
 * A method that only tests for a hit uses 1 for a hit and 0 for a miss.
 *
 * @param code the classification, or 0 for a miss
 * @param x the {@code x} component of the result
 * @param y the {@code y} component of the result
 * @param z the {@code z} component of the result
 * @param w the {@code w} component of the result
 */
public record DoubleHit4(int code, double x, double y, double z, double w) {
    /** A miss has code zero and all components set to zero. */
    public static final DoubleHit4 MISS = new DoubleHit4(0, 0, 0, 0, 0);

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
        return Double.isNaN(x) || Double.isNaN(y) || Double.isNaN(z) || Double.isNaN(w);
    }

    /**
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @return the result as a {@link Double4}
     */
    public Double4 value() {
        return Joml.double4(x, y, z, w);
    }
}
