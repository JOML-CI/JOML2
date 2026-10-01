// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
/**
 * Vectors, matrices, quaternions, dual quaternions and rigid transforms for 2D and 3D
 * graphics. This package also provides shapes and intersection tests for boxes, spheres,
 * rays, planes and rectangles.
 *
 * <h2>Mutable and immutable variants</h2>
 * <p>Choose one variant. Both APIs use names such as {@code Float3}, {@code Float4x4}
 * and {@code FloatQuat}.
 * <ul>
 *   <li>In {@code joml2-records}, {@code joml2-records-jdk17} and {@code joml2-value},
 *   operations return new values. Use the public record constructors or a convenience
 *   factory such as {@code Joml.float3(...)}. Records have no setters, read-only views
 *   or destination parameters.</li>
 *   <li>In {@code joml2-fields}, {@code joml2-fields-jdk9} and {@code joml2-simd},
 *   create objects with {@link org.joml2.Joml}. Each type has two interfaces.
 *   {@code Float3R} lets you read components, run queries, store values and write
 *   results to a destination. {@code Float3} adds setters, loads and in-place operations.
 *   {@code @Mutated} marks the object a method updates.</li>
 * </ul>
 * <p>Pass library instances to the mutable API, including for read-only parameters.
 * The implementation reads internal data directly, so it cannot use custom implementations
 * of interfaces such as {@code Float3R}.
 *
 * <h2>Valid input</h2>
 * <p>These defaults apply to scalar arguments and to every component of the receiver and
 * its arguments. Floating-point inputs must be finite. Each must be zero or have
 * a magnitude between <b>{@code 1e-6} and {@code 1e6}</b> for {@code float} and
 * <b>{@code 1e-50} and {@code 1e50}</b> for {@code double}. Integer inputs may use
 * the full range of their type. Unless a method specifies saturation, integer overflow
 * wraps as in Java, including {@code abs} and {@code negate} of {@code MIN_VALUE}.
 * <p>A method's <i>Valid input:</i> paragraph lists exceptions. For example, a method
 * may require a nonzero divisor, unit vector or invertible matrix. Others allow an
 * infinite far plane or a wider range for sums of squares.
 * <p>Allow for rounding near degenerate cases. For example, a determinant, a plane
 * equation evaluated at a point or a projected {@code w} may need to be nonzero.
 * For a sum of products, add up the absolute values of the individual products.
 * The magnitude of the sum must exceed that total times <b>{@code 1e-5}</b> for
 * {@code float} or <b>{@code 1e-14}</b> for {@code double}.
 * For directions, matrix columns and edges between points, apply the margin to the sine
 * of the angle between them, or between one and the plane of the others. Closer to
 * degeneracy, the result can lose all precision, become infinite or be NaN.
 * <p>For valid inputs, methods throw only the exceptions listed in {@code @throws}.
 * Results can overflow to infinity. Methods that accept any value can return NaN,
 * for example when reading a component that contains NaN. Other methods never return
 * NaN for valid inputs. Outside the documented range, results are undefined and may
 * differ between variants.
 * <p>Some methods also list a <i>Result range</i> for valid inputs. Brackets include an
 * endpoint and parentheses exclude it. For example, {@code [0, Infinity)} means a finite,
 * nonnegative result. Read bounds such as {@code PI} in the return type's precision.
 * <p>The sign of a zero result is unspecified. Simplifying {@code 0 + x} to {@code x}
 * or {@code -(a - b)} to {@code b - a} can change that sign.
 *
 * <h2>Accuracy</h2>
 * <p>We measure the largest absolute component error in units in the last
 * place (ulps) of the result's magnitude. We use the larger of the largest absolute
 * component and the typical magnitude of the result. This keeps a component close to
 * zero through cancellation from setting the scale for the entire result.
 * <p>Rounding the inputs can also change the exact result. Call this change
 * {@code s}, measured in ulps, when each input moves by one ulp. It can be large
 * for a nearly singular inverse, Euler angles near gimbal lock or spherical
 * interpolation between nearly opposite quaternions.
 * <p>Tests sample random valid inputs for matrix and quaternion methods with the
 * default settings. They compare float results with double results and double results
 * with exact reference calculations. The figures below summarize those samples.
 * Except for 4x4 {@code invertProduct}, 99% of the samples have an error of at most 4 (1 + s)
 * ulps for each method. For 98% of methods the bound is 2 (1 + s) ulps. Methods that
 * trade accuracy for speed document the difference.
 * <p>Setting {@code joml.useFma=false} rounds each multiply-add twice, which can
 * change results by about one ulp. Variants can also round differently.
 *
 * <h2>Global configuration</h2>
 * <p>Set system properties or call the corresponding setters before the first use
 * of each setting. After that, JOML ignores changes to the system property and
 * the setter throws {@link IllegalStateException}.
 * <ul>
 *   <li>{@code joml.returnNew} or {@code JomlConfig.setReturnNew} makes mutable
 *   operations such as {@code v.add(other)} return a new object. Setters still
 *   modify the receiver.</li>
 *   <li>{@code joml.storeLoadBackend} or {@code JomlConfig.setStoreLoadBackend}
 *   selects {@code api} or {@code unsafe} for native memory access, including
 *   {@code org.joml2.ops}. The default is {@code unsafe} when available.
 *   JOML checks for Unsafe on first access to native storage. To query the
 *   backend, call {@code Joml.storeLoadBackend()}.</li>
 *   <li>Set {@code joml.vectorApi} or {@code JomlConfig.setVectorApi} to
 *   {@code false} to use scalar implementations of SIMD {@code *Ops} methods.</li>
 *   <li>{@code joml.useFma} or {@link org.joml2.Math#setUseFma} controls fused
 *   multiply-add. The default is {@code true}. Disable it on CPUs without hardware
 *   FMA to avoid expensive software emulation.</li>
 *   <li>{@code joml.fastmath}, {@code joml.sinLookup} and {@code joml.sinLookup.bits}
 *   control trigonometric approximations. See {@link org.joml2.Math#setFastmath},
 *   {@link org.joml2.Math#setSinLookup} and {@link org.joml2.Math#setSinLookupBits}.</li>
 *   <li>{@code joml.strictMath} or {@link org.joml2.Math#setStrictMath} selects
 *   {@code StrictMath} for reproducible transcendental functions.</li>
 * </ul>
 */
@NullMarked
package org.joml2;

import org.jspecify.annotations.NullMarked;
