// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2;

/** Easing functions map {@code t = 0} to 0 and {@code t = 1} to 1. */
public final class Easing {
    private Easing() {
    }

    private static final float HALF_PI    = (float) (Math.PI * 0.5);
    private static final float ELASTIC_C4 = (float) (2.0 * Math.PI / 3.0);
    private static final float ELASTIC_C5 = (float) (2.0 * Math.PI / 4.5);
    private static final float BOUNCE_N1  = 7.5625f;
    private static final float BOUNCE_D1  = 2.75f;

    /**
     * Evaluate the quadratic ease-in curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float quadIn(float t)    { return t * t; }
    /**
     * Evaluate the quadratic ease-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float quadOut(float t)   { float u = 1f - t; return 1f - u * u; }
    /**
     * Evaluate the quadratic ease-in-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float quadInOut(float t) {
        if (t < 0.5f) return 2f * t * t;
        float u = -2f * t + 2f;
        return 1f - u * u * 0.5f;
    }

    /**
     * Evaluate the cubic ease-in curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float cubicIn(float t)    { return t * t * t; }
    /**
     * Evaluate the cubic ease-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float cubicOut(float t)   { float u = 1f - t; return 1f - u * u * u; }
    /**
     * Evaluate the cubic ease-in-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float cubicInOut(float t) {
        if (t < 0.5f) return 4f * t * t * t;
        float u = -2f * t + 2f;
        return 1f - u * u * u * 0.5f;
    }

    /**
     * Evaluate the quartic ease-in curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float quartIn(float t)    { return t * t * t * t; }
    /**
     * Evaluate the quartic ease-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float quartOut(float t)   { float u = 1f - t; return 1f - u * u * u * u; }
    /**
     * Evaluate the quartic ease-in-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float quartInOut(float t) {
        if (t < 0.5f) return 8f * t * t * t * t;
        float u = -2f * t + 2f;
        return 1f - u * u * u * u * 0.5f;
    }

    /**
     * Evaluate the quintic ease-in curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float quintIn(float t)    { return t * t * t * t * t; }
    /**
     * Evaluate the quintic ease-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float quintOut(float t)   { float u = 1f - t; return 1f - u * u * u * u * u; }
    /**
     * Evaluate the quintic ease-in-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float quintInOut(float t) {
        if (t < 0.5f) return 16f * t * t * t * t * t;
        float u = -2f * t + 2f;
        return 1f - u * u * u * u * u * 0.5f;
    }

    /**
     * Evaluate the sine ease-in curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float sineIn(float t) {
        // 1 - cos(x) = 2 sin²(x/2). Near zero the cosine rounds to one.
        if (t == 1f) return 1f;
        float s = Math.sin(t * Math.PI_OVER_4_f);
        return 2f * s * s;
    }
    /**
     * Evaluate the sine ease-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float sineOut(float t)   { return (float) Math.sin(t * HALF_PI); }
    /**
     * Evaluate the sine ease-in-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float sineInOut(float t) {
        float s = Math.sin(t * HALF_PI);
        return s * s;
    }

    /**
     * Evaluate the exponential ease-in curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float expoIn(float t) {
        return t == 0f ? 0f : (float) Math.pow(2.0, 10.0 * t - 10.0);
    }
    /**
     * Evaluate the exponential ease-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float expoOut(float t) {
        return t == 1f ? 1f : 1f - (float) Math.pow(2.0, -10.0 * t);
    }
    /**
     * Evaluate the exponential ease-in-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float expoInOut(float t) {
        if (t == 0f) return 0f;
        if (t == 1f) return 1f;
        return t < 0.5f
                ? (float) Math.pow(2.0, 20.0 * t - 10.0) * 0.5f
                : (2f - (float) Math.pow(2.0, -20.0 * t + 10.0)) * 0.5f;
    }

    /**
     * Evaluate the elastic ease-in curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float elasticIn(float t) {
        if (t == 0f) return 0f;
        if (t == 1f) return 1f;
        return -(float) Math.pow(2.0, 10.0 * t - 10.0)
                * (float) Math.sin((t * 10.0 - 10.75) * ELASTIC_C4);
    }
    /**
     * Evaluate the elastic ease-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float elasticOut(float t) {
        if (t == 0f) return 0f;
        if (t == 1f) return 1f;
        return (float) Math.pow(2.0, -10.0 * t)
                * (float) Math.sin((t * 10.0 - 0.75) * ELASTIC_C4) + 1f;
    }
    /**
     * Evaluate the elastic ease-in-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float elasticInOut(float t) {
        if (t == 0f) return 0f;
        if (t == 1f) return 1f;
        if (t < 0.5f) {
            return -0.5f * (float) Math.pow(2.0, 20.0 * t - 10.0)
                    * (float) Math.sin((20.0 * t - 11.125) * ELASTIC_C5);
        }
        return 0.5f * (float) Math.pow(2.0, -20.0 * t + 10.0)
                * (float) Math.sin((20.0 * t - 11.125) * ELASTIC_C5) + 1f;
    }

    /**
     * Evaluate the bounce ease-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float bounceOut(float t) {
        if (t < 1f / BOUNCE_D1) {
            return BOUNCE_N1 * t * t;
        } else if (t < 2f / BOUNCE_D1) {
            float u = t - 1.5f / BOUNCE_D1;
            return BOUNCE_N1 * u * u + 0.75f;
        } else if (t < 2.5f / BOUNCE_D1) {
            float u = t - 2.25f / BOUNCE_D1;
            return BOUNCE_N1 * u * u + 0.9375f;
        }
        float u = t - 2.625f / BOUNCE_D1;
        return BOUNCE_N1 * u * u + 0.984375f;
    }
    /**
     * Evaluate the bounce ease-in curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float bounceIn(float t) {
        return 1f - bounceOut(1f - t);
    }
    /**
     * Evaluate the bounce ease-in-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float bounceInOut(float t) {
        return t < 0.5f
                ? (1f - bounceOut(1f - 2f * t)) * 0.5f
                : (1f + bounceOut(2f * t - 1f)) * 0.5f;
    }
}
