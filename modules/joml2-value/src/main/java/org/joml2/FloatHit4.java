// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2;

/**
 * An intersection code and the components of a {@link Float4} result.
 * Use {@link #hit()} for a yes or no answer and {@link #code()} for the details.
 * A method that only tests for a hit uses 1 for a hit and 0 for a miss.
 *
 * @param code the classification, or 0 for a miss
 * @param x the {@code x} component of the result
 * @param y the {@code y} component of the result
 * @param z the {@code z} component of the result
 * @param w the {@code w} component of the result
 */
public record FloatHit4(int code, float x, float y, float z, float w) {
    /** A miss has code zero and all components set to zero. */
    public static final FloatHit4 MISS = new FloatHit4(0, 0, 0, 0, 0);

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
        return Float.isNaN(x) || Float.isNaN(y) || Float.isNaN(z) || Float.isNaN(w);
    }

    /**
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @return the result as a {@link Float4}
     */
    public Float4 value() {
        return Joml.float4(x, y, z, w);
    }
}
