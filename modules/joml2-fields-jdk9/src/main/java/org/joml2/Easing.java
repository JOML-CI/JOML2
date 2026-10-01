// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2;

/** Easing functions map {@code t = 0} to 0 and {@code t = 1} to 1. */
public final class Easing {
    private Easing() {
    }

    private static final float HALF_PI    = (float) (Math.PI * 0.5);
    private static final float BOUNCE_N1  = 7.5625f;
    private static final float BOUNCE_D1  = 2.75f;
    // 2^x is exp(x ln 2), which costs a fraction of pow and gives the same float.
    private static final double LN_2      = 0.6931471805599453;

    /**
     * Evaluate the quadratic ease-in curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float quadIn(float t)    { return t * t; }

    // The ease-out powers are 1 - (1 - t)^n. For n = 2 this is t (2 - t). They are computed in
    // double, because the first steps are small differences of numbers near 1.
    /**
     * Evaluate the quadratic ease-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float quadOut(float t)   { return (float) (t * (2.0 - t)); }
    /**
     * Evaluate the quadratic ease-in-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float quadInOut(float t) {
        if (t < 0.5f) return 2f * t * t;
        float u = 1f - t;
        return 1f - 2f * u * u;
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
    public static float cubicOut(float t)   { double u = 1.0 - t; return (float) (1.0 - u * u * u); }
    /**
     * Evaluate the cubic ease-in-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float cubicInOut(float t) {
        if (t < 0.5f) return 4f * t * t * t;
        float u = 1f - t;
        return 1f - 4f * u * u * u;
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
    public static float quartOut(float t)   { double u = 1.0 - t, v = u * u; return (float) (1.0 - v * v); }
    /**
     * Evaluate the quartic ease-in-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float quartInOut(float t) {
        if (t < 0.5f) return 8f * t * t * t * t;
        float u = 1f - t;
        return 1f - 8f * u * u * u * u;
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
    public static float quintOut(float t)   { double u = 1.0 - t, v = u * u; return (float) (1.0 - v * v * u); }
    /**
     * Evaluate the quintic ease-in-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float quintInOut(float t) {
        if (t < 0.5f) return 16f * t * t * t * t * t;
        float u = 1f - t;
        return 1f - 16f * u * u * u * u * u;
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
        return t == 0f ? 0f : (float) Math.exp((t - 1.0) * (10 * LN_2));
    }
    /**
     * Evaluate the exponential ease-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float expoOut(float t) {
        return t == 1f ? 1f : (float) (1.0 - Math.exp(t * (-10 * LN_2)));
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
                ? (float) Math.exp(t * (20 * LN_2) - 11 * LN_2)
                : (float) (1.0 - Math.exp(9 * LN_2 - t * (20 * LN_2)));
    }

    // The elastic curves are usually written with a sine and an offset, the ease-out curve with
    // sin((10 t - 0.75) 2 pi/3). The offset is a quarter period: it is a cosine without an offset.
    /**
     * Evaluate the elastic ease-in curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float elasticIn(float t) {
        if (t == 0f) return 0f;
        double u = 1.0 - t;
        return (float) (Math.exp(u * (-10 * LN_2)) * Math.cos(u * (20 * Math.PI / 3)));
    }
    /**
     * Evaluate the elastic ease-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float elasticOut(float t) {
        if (t == 1f) return 1f;
        return (float) (1.0 - Math.exp(t * (-10 * LN_2)) * Math.cos(t * (20 * Math.PI / 3)));
    }
    /**
     * Evaluate the elastic ease-in-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float elasticInOut(float t) {
        if (t == 0f) return 0f;
        if (t == 1f) return 1f;
        // the two halves mirror each other at t = 1/2
        double u = java.lang.Math.abs(t - 0.5);
        double p = 0.5 * Math.exp(u * (-20 * LN_2)) * Math.cos(u * (80 * Math.PI / 9));
        return (float) (t < 0.5f ? p : 1.0 - p);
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
        // 1 - bounceOut(1 - t): a parabola between each two points where the curve touches zero
        if (t < 1.0 / 11) return (float) (t * (1.0 / 11 - t) * BOUNCE_N1);
        if (t < 3.0 / 11) return (float) ((t - 1.0 / 11) * (3.0 / 11 - t) * BOUNCE_N1);
        if (t < 7.0 / 11) return (float) ((t - 3.0 / 11) * (7.0 / 11 - t) * BOUNCE_N1);
        double u = 1.0 - t;
        return (float) (1.0 - u * u * BOUNCE_N1);
    }
    /**
     * Evaluate the bounce ease-in-out curve at {@code t}.
     * <p>
     * Valid input: {@code t} must lie in {@code [0, 1]}.
     */
    public static float bounceInOut(float t) {
        return t < 0.5f
                ? bounceIn(2f * t) * 0.5f
                : (1f + bounceOut(2f * t - 1f)) * 0.5f;
    }
}
