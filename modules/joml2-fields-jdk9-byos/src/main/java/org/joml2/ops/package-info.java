// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
/**
 * Static operations on arrays, buffers, memory segments and native addresses.
 * These methods work directly on your storage without allocating math objects.
 *
 * <p>Each supported type has a matching class, such as {@code Float3Ops} for
 * {@code Float3}. These classes cover float and double vectors, square matrices,
 * affine 2x3 and 3x4 matrices, and quaternions. Use the storage order documented
 * on each class. For example, 4x4 matrices use column-major order and 3x4 matrices
 * use row-major order.
 *
 * <p>Add the {@code -byos} artifact for your variant, such as
 * {@code joml2-records-byos} for {@code joml2-records}. The {@code org.joml2.byos}
 * module uses the core {@code org.joml2} module's enums, {@link org.joml2.Joml}
 * configuration and storage backend.
 *
 * <h2>Offsets</h2>
 * <ul>
 *   <li>For primitive arrays and typed NIO buffers such as {@code FloatBuffer},
 *   pass an {@code int} element index.</li>
 *   <li>For {@code ByteBuffer}, pass an {@code int} byte offset.</li>
 *   <li>For {@code java.lang.foreign.MemorySegment}, where available, pass a
 *   {@code long} byte offset from the start of the segment.</li>
 *   <li>For native memory, pass the {@code long} address of the first element.
 *   Neither backend checks raw addresses.</li>
 * </ul>
 * <p>Buffer indices and offsets are absolute. The current position has no effect.
 * Use the same storage type for all operands in a call. Only {@code copy} converts
 * between storage types.
 *
 * <h2>Memory safety</h2>
 * <p>The default {@code unsafe} backend accesses native-order direct buffers and
 * native memory segments <b>without bounds or liveness checks</b>. Invalid offsets
 * can read or corrupt arbitrary memory. Heap buffers, read-only buffers and
 * buffers in non-native byte order use checked NIO access. Set
 * {@code joml.storeLoadBackend=api} to use checked NIO and FFM access.
 *
 * <p>The {@link org.joml2 org.joml2} input limits apply to scalar arguments and
 * stored elements. Check the corresponding math method's <i>Valid input:</i>
 * paragraph for exceptions.
 */
@NullMarked
package org.joml2.ops;

import org.jspecify.annotations.NullMarked;
