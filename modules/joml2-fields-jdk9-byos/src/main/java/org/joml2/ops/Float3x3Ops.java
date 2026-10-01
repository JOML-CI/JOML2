// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.ops;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.internal.kernels.*;
import org.joml2.internal.unsafe.*;

/**
 * Static operations on raw storage holding a {@link Float3x3}.
 *
 * <p>Each method takes one or more buffers ({@code float[]},
 * {@link java.nio.FloatBuffer}, or {@link java.nio.ByteBuffer})
 * plus an element/byte offset, or raw native {@code long} addresses (with no offset), and operates
 * directly on that storage. No {@link Float3x3} instance is allocated.</p>
 *
 * <p>Direct NIO buffers in native byte order take the fast paths; any other byte order
 * (the {@code ByteBuffer} default is big-endian) is honoured through the slower
 * API path. Writing into a read-only buffer throws
 * {@link java.nio.ReadOnlyBufferException}, as NIO's own {@code put} does.</p>
 *
 * <p>With the UNSAFE backend, offsets into direct buffers are not bounds-checked; the API
 * backend goes through the buffers' own {@code get}/{@code put} methods and performs the
 * standard checks. Heap arrays are bounds-checked on every backend
 * ({@link IndexOutOfBoundsException}). The UNSAFE backend uses {@code jdk.internal.misc.Unsafe}
 * where the JVM exports {@code jdk.internal.misc} to the library (see
 * {@link StoreLoadBackend#UNSAFE}), else {@code sun.misc.Unsafe}, whose first memory access prints
 * a warning on JDK 24+ (JEP 498) unless the JVM runs with
 * {@code --sun-misc-unsafe-memory-access=allow}; {@code -Djoml.storeLoadBackend=api} avoids it.</p>
 *
 * <p>Edge cases, per backend: a read-only {@code dest} buffer never takes the Unsafe path
 * and is rejected by the API path ({@link java.nio.ReadOnlyBufferException} from the buffer
 * {@code put}). Buffer offsets are absolute indices counted from index 0, regardless of
 * the buffer's position; the API path uses the buffer's absolute {@code get}/{@code put}, so
 * an access beyond the {@code limit} throws {@link IndexOutOfBoundsException}, whereas the
 * UNSAFE path addresses a direct buffer by its base address and ignores position, limit and
 * capacity. A negative {@code count} performs no reads or writes on the API and SIMD paths;
 * the UNSAFE {@code copy} fast path rejects it ({@link IndexOutOfBoundsException} for an
 * array end, {@link IllegalArgumentException} from {@code Unsafe.copyMemory} otherwise).</p>
 *
 * <p>All buffer parameters in a single call must use the same storage backing,
 * except the {@code copy} methods, which translate between any two backings.
 * Element layout is column-major: what {@code storeCM}/{@code loadCM} and the bare
 * {@code store}/{@code load} of Float3x3 write and read.</p>
 *
 * <p>The raw-address overloads take every storage operand as a {@code long}, and many sit
 * next to an overload that takes its last operand as a {@code float} instead. An
 * {@code int} argument converts to {@code long} before it converts to {@code float}:
 * a scalar written as the literal {@code 2} selects the all-address overload, which reads its
 * operand from the address 2. Write a scalar next to raw addresses as {@code 2f}.</p>
 *
 * <p>This class has no static state. Each call freezes only the settings it reads. All {@code copy}
 * overloads and single-value buffer and raw-address overloads read {@code Joml.storeLoadBackend()}.
 * This initializes {@link Joml} and fixes the {@link JomlConfig} settings ({@code returnNew},
 * {@code storeLoadBackend}, {@code vectorApi}). Other bulk {@code count} overloads use the buffer
 * API directly. Only bulk {@code fma} and batched matrix transforms read {@code Math.useFma()} and
 * freeze the {@code Math} settings. Array overloads freeze the {@code Math} settings
 * ({@code useFma}, {@code fastmath}, {@code sinLookup}, {@code strictMath}) only when they read
 * {@code Math.useFma()} for a fused multiply-add or call a transcendental function such as
 * {@code sin}, {@code cos} or {@code atan2}.</p>
 *
 * <p>Each method summary below is the one the {@link Float3x3} API carries, so
 * the two can never describe the same operation differently: "this matrix" there is the
 * matrix held in {@code src} at {@code srcOffset} (for the {@code make*} setters, which
 * take no {@code src}, the one written), and the result is written to
 * {@code dest} at {@code destOffset}. The full text sits on the {@code float[]} overload of
 * each method; the other storage overloads point at it, differing from it in
 * storage alone.</p>
 */
public final class Float3x3Ops {
    private Float3x3Ops() {}

    /**
     * Get the column at the given index of this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param col the column index
     * @return {@code dest}
     * @throws IndexOutOfBoundsException if {@code col} is not in {@code [0, 3)}
     */
    public static float[] getColumn(float[] dest, int destOffset, float[] src, int srcOffset, int col) {
        float _idxSw0;
        float _idxSw1;
        float _idxSw2;
        switch (col) {
            case 0: _idxSw0 = src[srcOffset]; _idxSw1 = src[srcOffset + 1]; _idxSw2 = src[srcOffset + 2]; break;
            case 1: _idxSw0 = src[srcOffset + 3]; _idxSw1 = src[srcOffset + 4]; _idxSw2 = src[srcOffset + 5]; break;
            case 2: _idxSw0 = src[srcOffset + 6]; _idxSw1 = src[srcOffset + 7]; _idxSw2 = src[srcOffset + 8]; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        dest[destOffset] = _idxSw0;
        dest[destOffset + 1] = _idxSw1;
        dest[destOffset + 2] = _idxSw2;
        return dest;
    }

    /** {@link #getColumn(float[], int, float[], int, int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer getColumn(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, int col) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.getColumn_unsafe(dest, destOffset, src, srcOffset, col);
        return Float3x3OpsKernelsTypedBuffer.getColumn_api(dest, destOffset, src, srcOffset, col);
    }

    /** {@link #getColumn(float[], int, float[], int, int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer getColumn(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, int col) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.getColumn_unsafe(dest, destOffset, src, srcOffset, col);
        return Float3x3OpsKernelsByteBuffer.getColumn_api(dest, destOffset, src, srcOffset, col);
    }

    /** {@link #getColumn(float[], int, float[], int, int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long getColumn(long dest, long src, int col) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.getColumn_unsafe(dest, src, col);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Get the Euler angles in radians of this matrix for rotations about the X, Y and Z axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first, then Y,
     * then X) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationXYZ(e.x(), e.y(), e.z())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The angles are read from ratios of the raw elements of the upper-left 3x3, so a uniform scale
     * cancels out, but a non-uniform scale or shear yields wrong angles rather than the angles of
     * its rotation part.
     * <p>
     * Valid input: this matrix must be a rotation matrix, possibly scaled uniformly; the elements
     * accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] getEulerAnglesXYZ(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXYZ_mulAdd(dest, destOffset, src, srcOffset);
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t1 = java.lang.Math.fma(_self12, _self12, _self22 * _self22);
        if (_t1 <= java.lang.Math.fma(_self02, _self02, _t1) * 2.2737368E-13f) {
            dest[destOffset] = Math.atan2(_self21, _self11);
            dest[destOffset + 2] = 0.0f;
        } else {
            dest[destOffset] = Math.atan2(-_self12, _self22);
            dest[destOffset + 2] = Math.atan2(java.lang.Math.fma(_self10, _self22, -_self12 * _self20), java.lang.Math.fma(_self11, _self22, -_self12 * _self21));
        }
        dest[destOffset + 1] = Math.atan2(_self02, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] getEulerAnglesXYZ_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t1 = _self12 * _self12 + _self22 * _self22;
        if (_t1 <= (_self02 * _self02 + _t1) * 2.2737368E-13f) {
            dest[destOffset] = Math.atan2(_self21, _self11);
            dest[destOffset + 2] = 0.0f;
        } else {
            dest[destOffset] = Math.atan2(-_self12, _self22);
            dest[destOffset + 2] = Math.atan2(_self10 * _self22 - _self12 * _self20, _self11 * _self22 - _self12 * _self21);
        }
        dest[destOffset + 1] = Math.atan2(_self02, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@link #getEulerAnglesXYZ(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer getEulerAnglesXYZ(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.getEulerAnglesXYZ_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.getEulerAnglesXYZ_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getEulerAnglesXYZ(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer getEulerAnglesXYZ(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.getEulerAnglesXYZ_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.getEulerAnglesXYZ_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getEulerAnglesXYZ(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long getEulerAnglesXYZ(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.getEulerAnglesXYZ_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Get the Euler angles in radians of this matrix for rotations about the X, Y and Z axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first, then Y,
     * then X) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationXYZ(e.x(), e.y(), e.z())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The angles are read from ratios of the raw elements of the upper-left 3x3, so a uniform scale
     * cancels out, but a non-uniform scale or shear yields wrong angles rather than the angles of
     * its rotation part.
     * <p>
     * Valid input: this matrix must be a rotation matrix, possibly scaled uniformly;
     * {@code epsilon} must lie in {@code [0, 1)}; the elements accessed must lie within the given
     * storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @return {@code dest}
     */
    public static float[] getEulerAnglesXYZ(float[] dest, int destOffset, float[] src, int srcOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXYZ_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t1 = java.lang.Math.fma(_self12, _self12, _self22 * _self22);
        if (_t1 <= epsilon * java.lang.Math.fma(_self02, _self02, _t1)) {
            dest[destOffset] = Math.atan2(_self21, _self11);
            dest[destOffset + 2] = 0.0f;
        } else {
            dest[destOffset] = Math.atan2(-_self12, _self22);
            dest[destOffset + 2] = Math.atan2(java.lang.Math.fma(_self10, _self22, -_self12 * _self20), java.lang.Math.fma(_self11, _self22, -_self12 * _self21));
        }
        dest[destOffset + 1] = Math.atan2(_self02, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] getEulerAnglesXYZ_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float epsilon) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t1 = _self12 * _self12 + _self22 * _self22;
        if (_t1 <= epsilon * (_self02 * _self02 + _t1)) {
            dest[destOffset] = Math.atan2(_self21, _self11);
            dest[destOffset + 2] = 0.0f;
        } else {
            dest[destOffset] = Math.atan2(-_self12, _self22);
            dest[destOffset + 2] = Math.atan2(_self10 * _self22 - _self12 * _self20, _self11 * _self22 - _self12 * _self21);
        }
        dest[destOffset + 1] = Math.atan2(_self02, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@link #getEulerAnglesXYZ(float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer getEulerAnglesXYZ(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.getEulerAnglesXYZ_unsafe(dest, destOffset, src, srcOffset, epsilon);
        return Float3x3OpsKernelsTypedBuffer.getEulerAnglesXYZ_api(dest, destOffset, src, srcOffset, epsilon);
    }

    /** {@link #getEulerAnglesXYZ(float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer getEulerAnglesXYZ(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.getEulerAnglesXYZ_unsafe(dest, destOffset, src, srcOffset, epsilon);
        return Float3x3OpsKernelsByteBuffer.getEulerAnglesXYZ_api(dest, destOffset, src, srcOffset, epsilon);
    }

    /** {@link #getEulerAnglesXYZ(float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long getEulerAnglesXYZ(long dest, long src, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.getEulerAnglesXYZ_unsafe(dest, src, epsilon);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Get the Euler angles in radians of this matrix for rotations about the X, Z and Y axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first, then Z,
     * then X) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationXZY(e.x(), e.z(), e.y())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The angles are read from ratios of the raw elements of the upper-left 3x3, so a uniform scale
     * cancels out, but a non-uniform scale or shear yields wrong angles rather than the angles of
     * its rotation part.
     * <p>
     * Valid input: this matrix must be a rotation matrix, possibly scaled uniformly; the elements
     * accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] getEulerAnglesXZY(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXZY_mulAdd(dest, destOffset, src, srcOffset);
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t1 = java.lang.Math.fma(_self11, _self11, _self21 * _self21);
        if (_t1 <= java.lang.Math.fma(_self01, _self01, _t1) * 2.2737368E-13f) {
            dest[destOffset] = Math.atan2(-_self12, _self22);
            dest[destOffset + 1] = 0.0f;
        } else {
            dest[destOffset] = Math.atan2(_self21, _self11);
            dest[destOffset + 1] = Math.atan2(java.lang.Math.fma(_self10, _self21, -(_self11 * _self20)), java.lang.Math.fma(_self11, _self22, -_self12 * _self21));
        }
        dest[destOffset + 2] = Math.atan2(-_self01, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@code getEulerAnglesXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] getEulerAnglesXZY_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t1 = _self11 * _self11 + _self21 * _self21;
        if (_t1 <= (_self01 * _self01 + _t1) * 2.2737368E-13f) {
            dest[destOffset] = Math.atan2(-_self12, _self22);
            dest[destOffset + 1] = 0.0f;
        } else {
            dest[destOffset] = Math.atan2(_self21, _self11);
            dest[destOffset + 1] = Math.atan2(_self10 * _self21 - _self11 * _self20, _self11 * _self22 - _self12 * _self21);
        }
        dest[destOffset + 2] = Math.atan2(-_self01, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@link #getEulerAnglesXZY(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer getEulerAnglesXZY(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.getEulerAnglesXZY_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.getEulerAnglesXZY_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getEulerAnglesXZY(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer getEulerAnglesXZY(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.getEulerAnglesXZY_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.getEulerAnglesXZY_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getEulerAnglesXZY(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long getEulerAnglesXZY(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.getEulerAnglesXZY_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Get the Euler angles in radians of this matrix for rotations about the X, Z and Y axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first, then Z,
     * then X) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationXZY(e.x(), e.z(), e.y())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The angles are read from ratios of the raw elements of the upper-left 3x3, so a uniform scale
     * cancels out, but a non-uniform scale or shear yields wrong angles rather than the angles of
     * its rotation part.
     * <p>
     * Valid input: this matrix must be a rotation matrix, possibly scaled uniformly;
     * {@code epsilon} must lie in {@code [0, 1)}; the elements accessed must lie within the given
     * storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @return {@code dest}
     */
    public static float[] getEulerAnglesXZY(float[] dest, int destOffset, float[] src, int srcOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesXZY_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t1 = java.lang.Math.fma(_self11, _self11, _self21 * _self21);
        if (_t1 <= epsilon * java.lang.Math.fma(_self01, _self01, _t1)) {
            dest[destOffset] = Math.atan2(-_self12, _self22);
            dest[destOffset + 1] = 0.0f;
        } else {
            dest[destOffset] = Math.atan2(_self21, _self11);
            dest[destOffset + 1] = Math.atan2(java.lang.Math.fma(_self10, _self21, -(_self11 * _self20)), java.lang.Math.fma(_self11, _self22, -_self12 * _self21));
        }
        dest[destOffset + 2] = Math.atan2(-_self01, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@code getEulerAnglesXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] getEulerAnglesXZY_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float epsilon) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t1 = _self11 * _self11 + _self21 * _self21;
        if (_t1 <= epsilon * (_self01 * _self01 + _t1)) {
            dest[destOffset] = Math.atan2(-_self12, _self22);
            dest[destOffset + 1] = 0.0f;
        } else {
            dest[destOffset] = Math.atan2(_self21, _self11);
            dest[destOffset + 1] = Math.atan2(_self10 * _self21 - _self11 * _self20, _self11 * _self22 - _self12 * _self21);
        }
        dest[destOffset + 2] = Math.atan2(-_self01, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@link #getEulerAnglesXZY(float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer getEulerAnglesXZY(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.getEulerAnglesXZY_unsafe(dest, destOffset, src, srcOffset, epsilon);
        return Float3x3OpsKernelsTypedBuffer.getEulerAnglesXZY_api(dest, destOffset, src, srcOffset, epsilon);
    }

    /** {@link #getEulerAnglesXZY(float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer getEulerAnglesXZY(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.getEulerAnglesXZY_unsafe(dest, destOffset, src, srcOffset, epsilon);
        return Float3x3OpsKernelsByteBuffer.getEulerAnglesXZY_api(dest, destOffset, src, srcOffset, epsilon);
    }

    /** {@link #getEulerAnglesXZY(float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long getEulerAnglesXZY(long dest, long src, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.getEulerAnglesXZY_unsafe(dest, src, epsilon);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Get the Euler angles in radians of this matrix for rotations about the Y, X and Z axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first, then X,
     * then Y) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationYXZ(e.y(), e.x(), e.z())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The angles are read from ratios of the raw elements of the upper-left 3x3, so a uniform scale
     * cancels out, but a non-uniform scale or shear yields wrong angles rather than the angles of
     * its rotation part.
     * <p>
     * Valid input: this matrix must be a rotation matrix, possibly scaled uniformly; the elements
     * accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] getEulerAnglesYXZ(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYXZ_mulAdd(dest, destOffset, src, srcOffset);
        float _self00 = src[srcOffset];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t1 = java.lang.Math.fma(_self02, _self02, _self22 * _self22);
        if (_t1 <= java.lang.Math.fma(_self12, _self12, _t1) * 2.2737368E-13f) {
            dest[destOffset + 1] = Math.atan2(-_self20, _self00);
            dest[destOffset + 2] = 0.0f;
        } else {
            dest[destOffset + 1] = Math.atan2(_self02, _self22);
            dest[destOffset + 2] = Math.atan2(java.lang.Math.fma(_self02, _self21, -(_self01 * _self22)), java.lang.Math.fma(_self00, _self22, _self02 * -_self20));
        }
        dest[destOffset] = Math.atan2(-_self12, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@code getEulerAnglesYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] getEulerAnglesYXZ_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t1 = _self02 * _self02 + _self22 * _self22;
        if (_t1 <= (_self12 * _self12 + _t1) * 2.2737368E-13f) {
            dest[destOffset + 1] = Math.atan2(-_self20, _self00);
            dest[destOffset + 2] = 0.0f;
        } else {
            dest[destOffset + 1] = Math.atan2(_self02, _self22);
            dest[destOffset + 2] = Math.atan2(_self02 * _self21 - _self01 * _self22, _self00 * _self22 - _self02 * _self20);
        }
        dest[destOffset] = Math.atan2(-_self12, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@link #getEulerAnglesYXZ(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer getEulerAnglesYXZ(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.getEulerAnglesYXZ_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.getEulerAnglesYXZ_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getEulerAnglesYXZ(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer getEulerAnglesYXZ(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.getEulerAnglesYXZ_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.getEulerAnglesYXZ_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getEulerAnglesYXZ(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long getEulerAnglesYXZ(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.getEulerAnglesYXZ_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Get the Euler angles in radians of this matrix for rotations about the Y, X and Z axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first, then X,
     * then Y) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationYXZ(e.y(), e.x(), e.z())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The angles are read from ratios of the raw elements of the upper-left 3x3, so a uniform scale
     * cancels out, but a non-uniform scale or shear yields wrong angles rather than the angles of
     * its rotation part.
     * <p>
     * Valid input: this matrix must be a rotation matrix, possibly scaled uniformly;
     * {@code epsilon} must lie in {@code [0, 1)}; the elements accessed must lie within the given
     * storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @return {@code dest}
     */
    public static float[] getEulerAnglesYXZ(float[] dest, int destOffset, float[] src, int srcOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYXZ_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        float _self00 = src[srcOffset];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t1 = java.lang.Math.fma(_self02, _self02, _self22 * _self22);
        if (_t1 <= epsilon * java.lang.Math.fma(_self12, _self12, _t1)) {
            dest[destOffset + 1] = Math.atan2(-_self20, _self00);
            dest[destOffset + 2] = 0.0f;
        } else {
            dest[destOffset + 1] = Math.atan2(_self02, _self22);
            dest[destOffset + 2] = Math.atan2(java.lang.Math.fma(_self02, _self21, -(_self01 * _self22)), java.lang.Math.fma(_self00, _self22, _self02 * -_self20));
        }
        dest[destOffset] = Math.atan2(-_self12, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@code getEulerAnglesYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] getEulerAnglesYXZ_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float epsilon) {
        float _self00 = src[srcOffset];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t1 = _self02 * _self02 + _self22 * _self22;
        if (_t1 <= epsilon * (_self12 * _self12 + _t1)) {
            dest[destOffset + 1] = Math.atan2(-_self20, _self00);
            dest[destOffset + 2] = 0.0f;
        } else {
            dest[destOffset + 1] = Math.atan2(_self02, _self22);
            dest[destOffset + 2] = Math.atan2(_self02 * _self21 - _self01 * _self22, _self00 * _self22 - _self02 * _self20);
        }
        dest[destOffset] = Math.atan2(-_self12, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@link #getEulerAnglesYXZ(float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer getEulerAnglesYXZ(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.getEulerAnglesYXZ_unsafe(dest, destOffset, src, srcOffset, epsilon);
        return Float3x3OpsKernelsTypedBuffer.getEulerAnglesYXZ_api(dest, destOffset, src, srcOffset, epsilon);
    }

    /** {@link #getEulerAnglesYXZ(float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer getEulerAnglesYXZ(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.getEulerAnglesYXZ_unsafe(dest, destOffset, src, srcOffset, epsilon);
        return Float3x3OpsKernelsByteBuffer.getEulerAnglesYXZ_api(dest, destOffset, src, srcOffset, epsilon);
    }

    /** {@link #getEulerAnglesYXZ(float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long getEulerAnglesYXZ(long dest, long src, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.getEulerAnglesYXZ_unsafe(dest, src, epsilon);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Get the Euler angles in radians of this matrix for rotations about the Y, Z and X axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first, then Z,
     * then Y) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationYZX(e.y(), e.z(), e.x())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The angles are read from ratios of the raw elements of the upper-left 3x3, so a uniform scale
     * cancels out, but a non-uniform scale or shear yields wrong angles rather than the angles of
     * its rotation part.
     * <p>
     * Valid input: this matrix must be a rotation matrix, possibly scaled uniformly; the elements
     * accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] getEulerAnglesYZX(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYZX_mulAdd(dest, destOffset, src, srcOffset);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 8];
        float _t1 = java.lang.Math.fma(_self00, _self00, _self20 * _self20);
        if (_t1 <= java.lang.Math.fma(_self10, _self10, _t1) * 2.2737368E-13f) {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = Math.atan2(_self02, _self22);
        } else {
            dest[destOffset] = Math.atan2(java.lang.Math.fma(_self00, _self21, _self01 * -_self20), java.lang.Math.fma(_self00, _self22, _self02 * -_self20));
            dest[destOffset + 1] = Math.atan2(-_self20, _self00);
        }
        dest[destOffset + 2] = Math.atan2(_self10, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] getEulerAnglesYZX_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 8];
        float _t1 = _self00 * _self00 + _self20 * _self20;
        if (_t1 <= (_self10 * _self10 + _t1) * 2.2737368E-13f) {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = Math.atan2(_self02, _self22);
        } else {
            dest[destOffset] = Math.atan2(_self00 * _self21 - _self01 * _self20, _self00 * _self22 - _self02 * _self20);
            dest[destOffset + 1] = Math.atan2(-_self20, _self00);
        }
        dest[destOffset + 2] = Math.atan2(_self10, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@link #getEulerAnglesYZX(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer getEulerAnglesYZX(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.getEulerAnglesYZX_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.getEulerAnglesYZX_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getEulerAnglesYZX(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer getEulerAnglesYZX(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.getEulerAnglesYZX_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.getEulerAnglesYZX_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getEulerAnglesYZX(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long getEulerAnglesYZX(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.getEulerAnglesYZX_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Get the Euler angles in radians of this matrix for rotations about the Y, Z and X axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first, then Z,
     * then Y) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationYZX(e.y(), e.z(), e.x())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The angles are read from ratios of the raw elements of the upper-left 3x3, so a uniform scale
     * cancels out, but a non-uniform scale or shear yields wrong angles rather than the angles of
     * its rotation part.
     * <p>
     * Valid input: this matrix must be a rotation matrix, possibly scaled uniformly;
     * {@code epsilon} must lie in {@code [0, 1)}; the elements accessed must lie within the given
     * storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @return {@code dest}
     */
    public static float[] getEulerAnglesYZX(float[] dest, int destOffset, float[] src, int srcOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesYZX_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 8];
        float _t1 = java.lang.Math.fma(_self00, _self00, _self20 * _self20);
        if (_t1 <= epsilon * java.lang.Math.fma(_self10, _self10, _t1)) {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = Math.atan2(_self02, _self22);
        } else {
            dest[destOffset] = Math.atan2(java.lang.Math.fma(_self00, _self21, _self01 * -_self20), java.lang.Math.fma(_self00, _self22, _self02 * -_self20));
            dest[destOffset + 1] = Math.atan2(-_self20, _self00);
        }
        dest[destOffset + 2] = Math.atan2(_self10, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] getEulerAnglesYZX_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float epsilon) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self22 = src[srcOffset + 8];
        float _t1 = _self00 * _self00 + _self20 * _self20;
        if (_t1 <= epsilon * (_self10 * _self10 + _t1)) {
            dest[destOffset] = 0.0f;
            dest[destOffset + 1] = Math.atan2(_self02, _self22);
        } else {
            dest[destOffset] = Math.atan2(_self00 * _self21 - _self01 * _self20, _self00 * _self22 - _self02 * _self20);
            dest[destOffset + 1] = Math.atan2(-_self20, _self00);
        }
        dest[destOffset + 2] = Math.atan2(_self10, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@link #getEulerAnglesYZX(float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer getEulerAnglesYZX(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.getEulerAnglesYZX_unsafe(dest, destOffset, src, srcOffset, epsilon);
        return Float3x3OpsKernelsTypedBuffer.getEulerAnglesYZX_api(dest, destOffset, src, srcOffset, epsilon);
    }

    /** {@link #getEulerAnglesYZX(float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer getEulerAnglesYZX(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.getEulerAnglesYZX_unsafe(dest, destOffset, src, srcOffset, epsilon);
        return Float3x3OpsKernelsByteBuffer.getEulerAnglesYZX_api(dest, destOffset, src, srcOffset, epsilon);
    }

    /** {@link #getEulerAnglesYZX(float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long getEulerAnglesYZX(long dest, long src, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.getEulerAnglesYZX_unsafe(dest, src, epsilon);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Get the Euler angles in radians of this matrix for rotations about the Z, X and Y axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first, then X,
     * then Z) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationZXY(e.z(), e.x(), e.y())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The angles are read from ratios of the raw elements of the upper-left 3x3, so a uniform scale
     * cancels out, but a non-uniform scale or shear yields wrong angles rather than the angles of
     * its rotation part.
     * <p>
     * Valid input: this matrix must be a rotation matrix, possibly scaled uniformly; the elements
     * accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] getEulerAnglesZXY(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZXY_mulAdd(dest, destOffset, src, srcOffset);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _t1 = java.lang.Math.fma(_self01, _self01, _self11 * _self11);
        if (_t1 <= java.lang.Math.fma(_self21, _self21, _t1) * 2.2737368E-13f) {
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = Math.atan2(_self10, _self00);
        } else {
            dest[destOffset + 1] = Math.atan2(java.lang.Math.fma(_self02, _self11, -_self01 * _self12), java.lang.Math.fma(_self00, _self11, -_self01 * _self10));
            dest[destOffset + 2] = Math.atan2(-_self01, _self11);
        }
        dest[destOffset] = Math.atan2(_self21, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] getEulerAnglesZXY_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _t1 = _self01 * _self01 + _self11 * _self11;
        if (_t1 <= (_self21 * _self21 + _t1) * 2.2737368E-13f) {
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = Math.atan2(_self10, _self00);
        } else {
            dest[destOffset + 1] = Math.atan2(_self02 * _self11 - _self01 * _self12, _self00 * _self11 - _self01 * _self10);
            dest[destOffset + 2] = Math.atan2(-_self01, _self11);
        }
        dest[destOffset] = Math.atan2(_self21, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@link #getEulerAnglesZXY(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer getEulerAnglesZXY(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.getEulerAnglesZXY_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.getEulerAnglesZXY_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getEulerAnglesZXY(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer getEulerAnglesZXY(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.getEulerAnglesZXY_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.getEulerAnglesZXY_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getEulerAnglesZXY(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long getEulerAnglesZXY(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.getEulerAnglesZXY_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Get the Euler angles in radians of this matrix for rotations about the Z, X and Y axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first, then X,
     * then Z) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationZXY(e.z(), e.x(), e.y())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The angles are read from ratios of the raw elements of the upper-left 3x3, so a uniform scale
     * cancels out, but a non-uniform scale or shear yields wrong angles rather than the angles of
     * its rotation part.
     * <p>
     * Valid input: this matrix must be a rotation matrix, possibly scaled uniformly;
     * {@code epsilon} must lie in {@code [0, 1)}; the elements accessed must lie within the given
     * storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @return {@code dest}
     */
    public static float[] getEulerAnglesZXY(float[] dest, int destOffset, float[] src, int srcOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZXY_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _t1 = java.lang.Math.fma(_self01, _self01, _self11 * _self11);
        if (_t1 <= epsilon * java.lang.Math.fma(_self21, _self21, _t1)) {
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = Math.atan2(_self10, _self00);
        } else {
            dest[destOffset + 1] = Math.atan2(java.lang.Math.fma(_self02, _self11, -_self01 * _self12), java.lang.Math.fma(_self00, _self11, -_self01 * _self10));
            dest[destOffset + 2] = Math.atan2(-_self01, _self11);
        }
        dest[destOffset] = Math.atan2(_self21, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] getEulerAnglesZXY_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float epsilon) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _t1 = _self01 * _self01 + _self11 * _self11;
        if (_t1 <= epsilon * (_self21 * _self21 + _t1)) {
            dest[destOffset + 1] = 0.0f;
            dest[destOffset + 2] = Math.atan2(_self10, _self00);
        } else {
            dest[destOffset + 1] = Math.atan2(_self02 * _self11 - _self01 * _self12, _self00 * _self11 - _self01 * _self10);
            dest[destOffset + 2] = Math.atan2(-_self01, _self11);
        }
        dest[destOffset] = Math.atan2(_self21, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@link #getEulerAnglesZXY(float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer getEulerAnglesZXY(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.getEulerAnglesZXY_unsafe(dest, destOffset, src, srcOffset, epsilon);
        return Float3x3OpsKernelsTypedBuffer.getEulerAnglesZXY_api(dest, destOffset, src, srcOffset, epsilon);
    }

    /** {@link #getEulerAnglesZXY(float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer getEulerAnglesZXY(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.getEulerAnglesZXY_unsafe(dest, destOffset, src, srcOffset, epsilon);
        return Float3x3OpsKernelsByteBuffer.getEulerAnglesZXY_api(dest, destOffset, src, srcOffset, epsilon);
    }

    /** {@link #getEulerAnglesZXY(float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long getEulerAnglesZXY(long dest, long src, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.getEulerAnglesZXY_unsafe(dest, src, epsilon);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Get the Euler angles in radians of this matrix for rotations about the Z, Y and X axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first, then Y,
     * then Z) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationZYX(e.z(), e.y(), e.x())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The angles are read from ratios of the raw elements of the upper-left 3x3, so a uniform scale
     * cancels out, but a non-uniform scale or shear yields wrong angles rather than the angles of
     * its rotation part.
     * <p>
     * Valid input: this matrix must be a rotation matrix, possibly scaled uniformly; the elements
     * accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] getEulerAnglesZYX(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZYX_mulAdd(dest, destOffset, src, srcOffset);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _t1 = java.lang.Math.fma(_self00, _self00, _self10 * _self10);
        if (_t1 <= java.lang.Math.fma(_self20, _self20, _t1) * 2.2737368E-13f) {
            dest[destOffset] = 0.0f;
            dest[destOffset + 2] = Math.atan2(-_self01, _self11);
        } else {
            dest[destOffset] = Math.atan2(java.lang.Math.fma(_self02, _self10, -(_self00 * _self12)), java.lang.Math.fma(_self00, _self11, -_self01 * _self10));
            dest[destOffset + 2] = Math.atan2(_self10, _self00);
        }
        dest[destOffset + 1] = Math.atan2(-_self20, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@code getEulerAnglesZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] getEulerAnglesZYX_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _t1 = _self00 * _self00 + _self10 * _self10;
        if (_t1 <= (_self20 * _self20 + _t1) * 2.2737368E-13f) {
            dest[destOffset] = 0.0f;
            dest[destOffset + 2] = Math.atan2(-_self01, _self11);
        } else {
            dest[destOffset] = Math.atan2(_self02 * _self10 - _self00 * _self12, _self00 * _self11 - _self01 * _self10);
            dest[destOffset + 2] = Math.atan2(_self10, _self00);
        }
        dest[destOffset + 1] = Math.atan2(-_self20, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@link #getEulerAnglesZYX(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer getEulerAnglesZYX(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.getEulerAnglesZYX_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.getEulerAnglesZYX_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getEulerAnglesZYX(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer getEulerAnglesZYX(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.getEulerAnglesZYX_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.getEulerAnglesZYX_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getEulerAnglesZYX(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long getEulerAnglesZYX(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.getEulerAnglesZYX_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Get the Euler angles in radians of this matrix for rotations about the Z, Y and X axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first, then Y,
     * then Z) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationZYX(e.z(), e.y(), e.x())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The angles are read from ratios of the raw elements of the upper-left 3x3, so a uniform scale
     * cancels out, but a non-uniform scale or shear yields wrong angles rather than the angles of
     * its rotation part.
     * <p>
     * Valid input: this matrix must be a rotation matrix, possibly scaled uniformly;
     * {@code epsilon} must lie in {@code [0, 1)}; the elements accessed must lie within the given
     * storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @return {@code dest}
     */
    public static float[] getEulerAnglesZYX(float[] dest, int destOffset, float[] src, int srcOffset, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getEulerAnglesZYX_mulAdd(dest, destOffset, src, srcOffset, epsilon);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _t1 = java.lang.Math.fma(_self00, _self00, _self10 * _self10);
        if (_t1 <= epsilon * java.lang.Math.fma(_self20, _self20, _t1)) {
            dest[destOffset] = 0.0f;
            dest[destOffset + 2] = Math.atan2(-_self01, _self11);
        } else {
            dest[destOffset] = Math.atan2(java.lang.Math.fma(_self02, _self10, -(_self00 * _self12)), java.lang.Math.fma(_self00, _self11, -_self01 * _self10));
            dest[destOffset + 2] = Math.atan2(_self10, _self00);
        }
        dest[destOffset + 1] = Math.atan2(-_self20, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@code getEulerAnglesZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] getEulerAnglesZYX_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float epsilon) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _t1 = _self00 * _self00 + _self10 * _self10;
        if (_t1 <= epsilon * (_self20 * _self20 + _t1)) {
            dest[destOffset] = 0.0f;
            dest[destOffset + 2] = Math.atan2(-_self01, _self11);
        } else {
            dest[destOffset] = Math.atan2(_self02 * _self10 - _self00 * _self12, _self00 * _self11 - _self01 * _self10);
            dest[destOffset + 2] = Math.atan2(_self10, _self00);
        }
        dest[destOffset + 1] = Math.atan2(-_self20, (float) java.lang.Math.sqrt(_t1));
        return dest;
    }

    /** {@link #getEulerAnglesZYX(float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer getEulerAnglesZYX(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.getEulerAnglesZYX_unsafe(dest, destOffset, src, srcOffset, epsilon);
        return Float3x3OpsKernelsTypedBuffer.getEulerAnglesZYX_api(dest, destOffset, src, srcOffset, epsilon);
    }

    /** {@link #getEulerAnglesZYX(float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer getEulerAnglesZYX(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.getEulerAnglesZYX_unsafe(dest, destOffset, src, srcOffset, epsilon);
        return Float3x3OpsKernelsByteBuffer.getEulerAnglesZYX_api(dest, destOffset, src, srcOffset, epsilon);
    }

    /** {@link #getEulerAnglesZYX(float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long getEulerAnglesZYX(long dest, long src, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.getEulerAnglesZYX_unsafe(dest, src, epsilon);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Extract the rotation of this matrix as a quaternion, column-normalizing the linear block
     * first to strip scale (skew is not removed: a sheared block yields a quaternion that is not
     * unit length), and store the result in {@code dest}.
     * <p>
     * Valid input: nonzero magnitudes must lie between {@code 1e-19} and {@code 5e18}; this matrix
     * must be invertible; the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the quaternion starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] getNormalizedRotation(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return getNormalizedRotation_mulAdd(dest, destOffset, src, srcOffset);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t6 = java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11));
        float _t7 = java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12));
        float _t8 = java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10));
        float _t12 = _t6 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t6) : 0.0f;
        float _t13 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t22 = _self12 * _t13;
        float _t26 = _self21 * _t12;
        return getNormalizedRotation_sa0ff4dbe_1_fma(dest, destOffset, _self00, _self10, _self20, _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f, _self01 * _t12, _t22, _self02 * _t13, _self11 * _t12, _self22 * _t13, _t26, _t26 - _t22, _t22 + _t26);
    }

    /** {@code getNormalizedRotation} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] getNormalizedRotation_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t6 = _self21 * _self21 + (_self01 * _self01 + _self11 * _self11);
        float _t7 = _self22 * _self22 + (_self02 * _self02 + _self12 * _self12);
        float _t8 = _self20 * _self20 + (_self00 * _self00 + _self10 * _self10);
        float _t12 = _t6 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t6) : 0.0f;
        float _t13 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t22 = _self12 * _t13;
        float _t26 = _self21 * _t12;
        return getNormalizedRotation_sa0ff4dbe_1_mulAdd(dest, destOffset, _self00, _self10, _self20, _t8 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t8) : 0.0f, _self01 * _t12, _t22, _self02 * _t13, _self11 * _t12, _self22 * _t13, _t26, _t26 - _t22, _t22 + _t26);
    }

    /** Piece 2 of {@code getNormalizedRotation}, split to fit the inline budget; reached only through it. */
    private static float[] getNormalizedRotation_sa0ff4dbe_1_fma(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _t14, float _t21, float _t22, float _t23, float _t24, float _t25, float _t26, float _t30, float _t33) {
        float _t43 = java.lang.Math.fma(_self20, java.lang.Math.fma(_t21, _t22, -(_t23 * _t24)), java.lang.Math.fma(_self00, java.lang.Math.fma(_t24, _t25, -(_t22 * _t26)), _self10 * java.lang.Math.fma(_t23, _t26, -(_t21 * _t25)))) < 0.0f ? -_t14 : _t14;
        float _t47 = _self00 * _t43;
        float _t48 = _self10 * _t43;
        float _t49 = _self20 * _t43;
        float _t50 = _t47 + _t24;
        float _t56 = _t50 + _t25;
        float _t60 = 1.0f + _t56;
        float _t61 = 1.0f + (_t47 - (_t24 + _t25));
        float _t62 = 1.0f + (_t24 - (_t47 + _t25));
        float _t63 = 1.0f + (_t25 - _t50);
        return getNormalizedRotation_sa0ff4dbe_2(dest, destOffset, _t24, _t25, _t30, _t33, _t47, _t21 + _t48, _t23 + _t49, _t23 - _t49, _t48 - _t21, _t56, _t60, _t61, _t62, _t63, 0.5f / (float) java.lang.Math.sqrt(_t60), 0.5f / (float) java.lang.Math.sqrt(_t62), 0.5f / (float) java.lang.Math.sqrt(_t63), 0.5f / (float) java.lang.Math.sqrt(_t61));
    }

    /** Piece 2 of {@code getNormalizedRotation}, split to fit the inline budget; reached only through it. */
    private static float[] getNormalizedRotation_sa0ff4dbe_1_mulAdd(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _t14, float _t21, float _t22, float _t23, float _t24, float _t25, float _t26, float _t30, float _t33) {
        float _t43 = _self20 * (_t21 * _t22 - _t23 * _t24) + (_self00 * (_t24 * _t25 - _t22 * _t26) + _self10 * (_t23 * _t26 - _t21 * _t25)) < 0.0f ? -_t14 : _t14;
        float _t47 = _self00 * _t43;
        float _t48 = _self10 * _t43;
        float _t49 = _self20 * _t43;
        float _t50 = _t47 + _t24;
        float _t56 = _t50 + _t25;
        float _t60 = 1.0f + _t56;
        float _t61 = 1.0f + (_t47 - (_t24 + _t25));
        float _t62 = 1.0f + (_t24 - (_t47 + _t25));
        float _t63 = 1.0f + (_t25 - _t50);
        return getNormalizedRotation_sa0ff4dbe_2(dest, destOffset, _t24, _t25, _t30, _t33, _t47, _t21 + _t48, _t23 + _t49, _t23 - _t49, _t48 - _t21, _t56, _t60, _t61, _t62, _t63, 0.5f / (float) java.lang.Math.sqrt(_t60), 0.5f / (float) java.lang.Math.sqrt(_t62), 0.5f / (float) java.lang.Math.sqrt(_t63), 0.5f / (float) java.lang.Math.sqrt(_t61));
    }

    /** Piece 3 of {@code getNormalizedRotation}, split to fit the inline budget; reached only through it. */
    private static float[] getNormalizedRotation_sa0ff4dbe_2(float[] dest, int destOffset, float _t24, float _t25, float _t30, float _t33, float _t47, float _t51, float _t53, float _t54, float _t55, float _t56, float _t60, float _t61, float _t62, float _t63, float _sp0, float _sp1, float _sp2, float _sp3) {
        if (_t56 > 0.0f) {
            dest[destOffset] = _sp0 * _t30;
            dest[destOffset + 1] = _sp0 * _t54;
            dest[destOffset + 2] = _sp0 * _t55;
            dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t60);
        } else {
            if (_t47 > Math.max(_t24, _t25)) {
                dest[destOffset] = 0.5f * (float) java.lang.Math.sqrt(_t61);
                dest[destOffset + 1] = _sp3 * _t51;
                dest[destOffset + 2] = _sp3 * _t53;
                dest[destOffset + 3] = _sp3 * _t30;
            } else {
                if (_t24 > _t25) {
                    dest[destOffset] = _sp1 * _t51;
                    dest[destOffset + 1] = 0.5f * (float) java.lang.Math.sqrt(_t62);
                    dest[destOffset + 2] = _sp1 * _t33;
                    dest[destOffset + 3] = _sp1 * _t54;
                } else {
                    dest[destOffset] = _sp2 * _t53;
                    dest[destOffset + 1] = _sp2 * _t33;
                    dest[destOffset + 2] = 0.5f * (float) java.lang.Math.sqrt(_t63);
                    dest[destOffset + 3] = _sp2 * _t55;
                }
            }
        }
        return dest;
    }

    /** {@link #getNormalizedRotation(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer getNormalizedRotation(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.getNormalizedRotation_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.getNormalizedRotation_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getNormalizedRotation(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer getNormalizedRotation(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.getNormalizedRotation_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.getNormalizedRotation_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getNormalizedRotation(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long getNormalizedRotation(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.getNormalizedRotation_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Get the row at the given index of this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param row the row index
     * @return {@code dest}
     * @throws IndexOutOfBoundsException if {@code row} is not in {@code [0, 3)}
     */
    public static float[] getRow(float[] dest, int destOffset, float[] src, int srcOffset, int row) {
        float _idxSw0;
        float _idxSw1;
        float _idxSw2;
        switch (row) {
            case 0: _idxSw0 = src[srcOffset]; _idxSw1 = src[srcOffset + 3]; _idxSw2 = src[srcOffset + 6]; break;
            case 1: _idxSw0 = src[srcOffset + 1]; _idxSw1 = src[srcOffset + 4]; _idxSw2 = src[srcOffset + 7]; break;
            case 2: _idxSw0 = src[srcOffset + 2]; _idxSw1 = src[srcOffset + 5]; _idxSw2 = src[srcOffset + 8]; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        dest[destOffset] = _idxSw0;
        dest[destOffset + 1] = _idxSw1;
        dest[destOffset + 2] = _idxSw2;
        return dest;
    }

    /** {@link #getRow(float[], int, float[], int, int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer getRow(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, int row) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.getRow_unsafe(dest, destOffset, src, srcOffset, row);
        return Float3x3OpsKernelsTypedBuffer.getRow_api(dest, destOffset, src, srcOffset, row);
    }

    /** {@link #getRow(float[], int, float[], int, int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer getRow(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, int row) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.getRow_unsafe(dest, destOffset, src, srcOffset, row);
        return Float3x3OpsKernelsByteBuffer.getRow_api(dest, destOffset, src, srcOffset, row);
    }

    /** {@link #getRow(float[], int, float[], int, int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long getRow(long dest, long src, int row) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.getRow_unsafe(dest, src, row);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Get the scaling factors of this matrix, as the lengths of its basis columns (always
     * non-negative; skew is ignored) and store the result in {@code dest}.
     * <p>
     * For a 2D homogeneous 3x3 matrix the third factor is simply the length of the third column -
     * {@code sqrt(m02² + m12² + 1)} for a 2D affine transform, not a scale of anything.
     * <p>
     * Valid input: nonzero magnitudes must lie between {@code 1e-19} and {@code 5e18}; the elements
     * accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] getScale(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _self00 = src[srcOffset];
            float _self10 = src[srcOffset + 1];
            float _self20 = src[srcOffset + 2];
            float _self01 = src[srcOffset + 3];
            float _self11 = src[srcOffset + 4];
            float _self21 = src[srcOffset + 5];
            float _self02 = src[srcOffset + 6];
            float _self12 = src[srcOffset + 7];
            float _self22 = src[srcOffset + 8];
            dest[destOffset] = (float) java.lang.Math.sqrt(java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10)));
            dest[destOffset + 1] = (float) java.lang.Math.sqrt(java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11)));
            dest[destOffset + 2] = (float) java.lang.Math.sqrt(java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12)));
            return dest;
        } else {
            float _self00 = src[srcOffset];
            float _self10 = src[srcOffset + 1];
            float _self20 = src[srcOffset + 2];
            float _self01 = src[srcOffset + 3];
            float _self11 = src[srcOffset + 4];
            float _self21 = src[srcOffset + 5];
            float _self02 = src[srcOffset + 6];
            float _self12 = src[srcOffset + 7];
            float _self22 = src[srcOffset + 8];
            dest[destOffset] = (float) java.lang.Math.sqrt(_self20 * _self20 + (_self00 * _self00 + _self10 * _self10));
            dest[destOffset + 1] = (float) java.lang.Math.sqrt(_self21 * _self21 + (_self01 * _self01 + _self11 * _self11));
            dest[destOffset + 2] = (float) java.lang.Math.sqrt(_self22 * _self22 + (_self02 * _self02 + _self12 * _self12));
            return dest;
        }
    }

    /** {@link #getScale(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer getScale(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.getScale_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.getScale_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getScale(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer getScale(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.getScale_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.getScale_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getScale(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long getScale(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.getScale_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Get the translation of this matrix, read from its last column as {@code (m02, m12)} (the 2D
     * homogeneous convention) and store the result in {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] getTranslation(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self12 = src[srcOffset + 7];
        dest[destOffset] = src[srcOffset + 6];
        dest[destOffset + 1] = _self12;
        return dest;
    }

    /** {@link #getTranslation(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer getTranslation(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.getTranslation_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.getTranslation_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getTranslation(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer getTranslation(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.getTranslation_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.getTranslation_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getTranslation(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long getTranslation(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.getTranslation_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Extract the rotation of this matrix as a quaternion directly from the linear block, without
     * normalizing it, and store the result in {@code dest}.
     * <p>
     * Valid input: this matrix must be a rotation matrix; the elements accessed must lie within the
     * given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the quaternion starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] getUnnormalizedRotation(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = _self00 + _self11;
        float _t10 = _self22 + _t0;
        float _t14 = 1.0f + _t10;
        float _t15 = 1.0f + (_self00 - (_self11 + _self22));
        float _t16 = 1.0f + (_self11 - (_self00 + _self22));
        float _t17 = 1.0f + (_self22 - _t0);
        return getUnnormalizedRotation_sc30134f7_1(dest, destOffset, _self00, _self11, _self22, _self21 - _self12, _self01 + _self10, _self02 + _self20, _self02 - _self20, _self12 + _self21, _self10 - _self01, _t10, _t14, _t15, _t16, _t17, 0.5f / (float) java.lang.Math.sqrt(_t14), 0.5f / (float) java.lang.Math.sqrt(_t16), 0.5f / (float) java.lang.Math.sqrt(_t17), 0.5f / (float) java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code getUnnormalizedRotation}, split to fit the inline budget; reached only through it. */
    private static float[] getUnnormalizedRotation_sc30134f7_1(float[] dest, int destOffset, float _self00, float _self11, float _self22, float _t1, float _t4, float _t6, float _t7, float _t8, float _t9, float _t10, float _t14, float _t15, float _t16, float _t17, float _sp0, float _sp1, float _sp2, float _sp3) {
        if (_t10 > 0.0f) {
            dest[destOffset] = _sp0 * _t1;
            dest[destOffset + 1] = _sp0 * _t7;
            dest[destOffset + 2] = _sp0 * _t9;
            dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t14);
        } else {
            if (_self00 > Math.max(_self11, _self22)) {
                dest[destOffset] = 0.5f * (float) java.lang.Math.sqrt(_t15);
                dest[destOffset + 1] = _sp3 * _t4;
                dest[destOffset + 2] = _sp3 * _t6;
                dest[destOffset + 3] = _sp3 * _t1;
            } else {
                if (_self11 > _self22) {
                    dest[destOffset] = _sp1 * _t4;
                    dest[destOffset + 1] = 0.5f * (float) java.lang.Math.sqrt(_t16);
                    dest[destOffset + 2] = _sp1 * _t8;
                    dest[destOffset + 3] = _sp1 * _t7;
                } else {
                    dest[destOffset] = _sp2 * _t6;
                    dest[destOffset + 1] = _sp2 * _t8;
                    dest[destOffset + 2] = 0.5f * (float) java.lang.Math.sqrt(_t17);
                    dest[destOffset + 3] = _sp2 * _t9;
                }
            }
        }
        return dest;
    }

    /** {@link #getUnnormalizedRotation(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer getUnnormalizedRotation(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.getUnnormalizedRotation_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.getUnnormalizedRotation_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getUnnormalizedRotation(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer getUnnormalizedRotation(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.getUnnormalizedRotation_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.getUnnormalizedRotation_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #getUnnormalizedRotation(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long getUnnormalizedRotation(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.getUnnormalizedRotation_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Compute the cofactor matrix of this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] cofactor(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return cofactor_mulAdd(dest, destOffset, src, srcOffset);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t9 = -_self12 * _self21;
        float _t10 = -_self10 * _self22;
        float _t12 = -(_self01 * _self22);
        float _t13 = -(_self02 * _self20);
        float _t15 = _self02 * -_self11;
        float _t16 = _self00 * -_self12;
        dest[destOffset] = java.lang.Math.fma(_self11, _self22, _t9) - java.lang.Math.fma(_self12, _self21, _t9);
        dest[destOffset + 1] = java.lang.Math.fma(_self02, _self21, _t12) - java.lang.Math.fma(_self01, _self22, _t12);
        dest[destOffset + 2] = java.lang.Math.fma(_self01, _self12, _t15) - java.lang.Math.fma(_self02, _self11, _t15);
        dest[destOffset + 3] = java.lang.Math.fma(_self12, _self20, _t10) - java.lang.Math.fma(_self10, _self22, _t10);
        dest[destOffset + 4] = java.lang.Math.fma(_self00, _self22, _t13) - java.lang.Math.fma(_self02, _self20, _t13);
        dest[destOffset + 5] = java.lang.Math.fma(_self02, _self10, _t16) - java.lang.Math.fma(_self00, _self12, _t16);
        return cofactor_se954c246_1_fma(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, -_self11 * _self20, -(_self00 * _self21), _self01 * -_self10);
    }

    /** {@code cofactor} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] cofactor_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = _self11 * _self22 - _self12 * _self21;
        dest[destOffset + 1] = _self02 * _self21 - _self01 * _self22;
        dest[destOffset + 2] = _self01 * _self12 - _self02 * _self11;
        dest[destOffset + 3] = _self12 * _self20 - _self10 * _self22;
        dest[destOffset + 4] = _self00 * _self22 - _self02 * _self20;
        dest[destOffset + 5] = _self02 * _self10 - _self00 * _self12;
        return cofactor_se954c246_1_mulAdd(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21);
    }

    /** Piece 2 of {@code cofactor}, split to fit the inline budget; reached only through it. */
    private static float[] cofactor_se954c246_1_fma(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _t11, float _t14, float _t17) {
        dest[destOffset + 6] = java.lang.Math.fma(_self10, _self21, _t11) - java.lang.Math.fma(_self11, _self20, _t11);
        dest[destOffset + 7] = java.lang.Math.fma(_self01, _self20, _t14) - java.lang.Math.fma(_self00, _self21, _t14);
        dest[destOffset + 8] = java.lang.Math.fma(_self00, _self11, _t17) - java.lang.Math.fma(_self01, _self10, _t17);
        return dest;
    }

    /** Piece 2 of {@code cofactor}, split to fit the inline budget; reached only through it. */
    private static float[] cofactor_se954c246_1_mulAdd(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21) {
        dest[destOffset + 6] = _self10 * _self21 - _self11 * _self20;
        dest[destOffset + 7] = _self01 * _self20 - _self00 * _self21;
        dest[destOffset + 8] = _self00 * _self11 - _self01 * _self10;
        return dest;
    }

    /** {@link #cofactor(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer cofactor(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.cofactor_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.cofactor_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #cofactor(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer cofactor(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.cofactor_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.cofactor_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #cofactor(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long cofactor(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.cofactor_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Compute the determinant of this matrix.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return the determinant of this matrix
     */
    public static float determinant(float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return determinant_mulAdd(src, srcOffset);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t3 = -(_self11 * _self20);
        float _t4 = -_self12 * _self21;
        float _t5 = -_self12 * _self20;
        float _ct0 = java.lang.Math.fma(src[srcOffset + 6], java.lang.Math.fma(_self10, _self21, _t3) - java.lang.Math.fma(_self11, _self20, _t3), java.lang.Math.fma(_self00, java.lang.Math.fma(_self11, _self22, _t4) - java.lang.Math.fma(_self12, _self21, _t4), src[srcOffset + 3] * (java.lang.Math.fma(_self12, _self20, _t5) - java.lang.Math.fma(_self10, _self22, _t5))));
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 2.3841858E-7f, 1.1754944E-38f) && java.lang.Math.abs(_ct0) < 8.507059E37f)) return Float3x3OpsKernelsArray.determinant_degenerate(src, srcOffset);
        return _ct0;
    }

    /** {@code determinant} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float determinant_mulAdd(float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _ct0 = src[srcOffset + 6] * (_self10 * _self21 - _self11 * _self20) + (_self00 * (_self11 * _self22 - _self12 * _self21) + src[srcOffset + 3] * (_self12 * _self20 - _self10 * _self22));
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.abs(_self00 * _self11 * _self22) * 2.3841858E-7f + 1.1754944E-38f && java.lang.Math.abs(_ct0) < 8.507059E37f)) return Float3x3OpsKernelsArray.determinant_degenerate(src, srcOffset);
        return _ct0;
    }

    /** {@link #determinant(float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static float determinant(java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.determinant_unsafe(src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.determinant_api(src, srcOffset);
    }

    /** {@link #determinant(float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static float determinant(java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.determinant_unsafe(src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.determinant_api(src, srcOffset);
    }

    /** {@link #determinant(float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static float determinant(long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.determinant_unsafe(src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Compute the Frobenius norm of this matrix.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return the Frobenius norm of this matrix
     */
    public static float frobeniusNorm(float[] src, int srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _self00 = src[srcOffset];
            float _self10 = src[srcOffset + 1];
            float _self20 = src[srcOffset + 2];
            float _self01 = src[srcOffset + 3];
            float _self11 = src[srcOffset + 4];
            float _self21 = src[srcOffset + 5];
            float _self02 = src[srcOffset + 6];
            float _self12 = src[srcOffset + 7];
            float _self22 = src[srcOffset + 8];
            return (float) java.lang.Math.sqrt(java.lang.Math.fma(_self00, _self00, _self01 * _self01) + java.lang.Math.fma(_self02, _self02, _self10 * _self10) + (java.lang.Math.fma(_self11, _self11, _self12 * _self12) + java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self21, _self21, _self22 * _self22))));
        } else {
            float _self00 = src[srcOffset];
            float _self10 = src[srcOffset + 1];
            float _self20 = src[srcOffset + 2];
            float _self01 = src[srcOffset + 3];
            float _self11 = src[srcOffset + 4];
            float _self21 = src[srcOffset + 5];
            float _self02 = src[srcOffset + 6];
            float _self12 = src[srcOffset + 7];
            float _self22 = src[srcOffset + 8];
            return (float) java.lang.Math.sqrt(_self00 * _self00 + _self01 * _self01 + (_self02 * _self02 + _self10 * _self10) + (_self11 * _self11 + _self12 * _self12 + (_self20 * _self20 + (_self21 * _self21 + _self22 * _self22))));
        }
    }

    /** {@link #frobeniusNorm(float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static float frobeniusNorm(java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.frobeniusNorm_unsafe(src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.frobeniusNorm_api(src, srcOffset);
    }

    /** {@link #frobeniusNorm(float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static float frobeniusNorm(java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.frobeniusNorm_unsafe(src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.frobeniusNorm_api(src, srcOffset);
    }

    /** {@link #frobeniusNorm(float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static float frobeniusNorm(long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.frobeniusNorm_unsafe(src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Invert this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: this matrix must be invertible; the elements accessed must lie within the given
     * storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] invert(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invert_mulAdd(dest, destOffset, src, srcOffset);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t10 = -_self12 * _self21;
        float _t11 = -(_self11 * _self20);
        float _t12 = -_self12 * _self20;
        float _t28 = java.lang.Math.fma(_self11, _self22, _t10) - java.lang.Math.fma(_self12, _self21, _t10);
        float _t29 = java.lang.Math.fma(_self10, _self21, _t11) - java.lang.Math.fma(_self11, _self20, _t11);
        float _t30 = java.lang.Math.fma(_self10, _self22, _t12) - java.lang.Math.fma(_self12, _self20, _t12);
        float _t35 = java.lang.Math.fma(_self02, _t29, java.lang.Math.fma(_self00, _t28, -(_self01 * _t30)));
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 2.3841858E-7f, 1.1754944E-38f) && java.lang.Math.abs(_t35) < 8.507059E37f)) return Float3x3OpsKernelsArray.invert_degenerate(dest, destOffset, src, srcOffset);
        return invert_sb9cfc455_1_fma(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, -_self01 * _self22, -_self02 * _self11, -_self02 * _self20, -_self00 * _self12, -_self00 * _self21, -_self01 * _self10, _t28, _t29, _t30, 1.0f / _t35);
    }

    /** {@code invert} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] invert_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t28 = _self11 * _self22 - _self12 * _self21;
        float _t29 = _self10 * _self21 - _self11 * _self20;
        float _t30 = _self10 * _self22 - _self12 * _self20;
        float _t35 = _self02 * _t29 + (_self00 * _t28 - _self01 * _t30);
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.abs(_self00 * _self11 * _self22) * 2.3841858E-7f + 1.1754944E-38f && java.lang.Math.abs(_t35) < 8.507059E37f)) return Float3x3OpsKernelsArray.invert_degenerate(dest, destOffset, src, srcOffset);
        return invert_sb9cfc455_1_mulAdd(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t28, _t29, _t30, 1.0f / _t35);
    }

    /** Piece 2 of {@code invert}, split to fit the inline budget; reached only through it. */
    private static float[] invert_sb9cfc455_1_fma(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t13, float _t14, float _t15, float _t16, float _t17, float _t18, float _t28, float _t29, float _t30, float _t35_inv) {
        dest[destOffset] = _t28 * _t35_inv;
        dest[destOffset + 1] = -_t30 * _t35_inv;
        dest[destOffset + 2] = _t29 * _t35_inv;
        dest[destOffset + 3] = (java.lang.Math.fma(_self02, _self21, _t13) - java.lang.Math.fma(_self01, _self22, _t13)) * _t35_inv;
        dest[destOffset + 4] = (java.lang.Math.fma(_self00, _self22, _t15) - java.lang.Math.fma(_self02, _self20, _t15)) * _t35_inv;
        dest[destOffset + 5] = (java.lang.Math.fma(_self01, _self20, _t17) - java.lang.Math.fma(_self00, _self21, _t17)) * _t35_inv;
        dest[destOffset + 6] = (java.lang.Math.fma(_self01, _self12, _t14) - java.lang.Math.fma(_self02, _self11, _t14)) * _t35_inv;
        dest[destOffset + 7] = (java.lang.Math.fma(_self02, _self10, _t16) - java.lang.Math.fma(_self00, _self12, _t16)) * _t35_inv;
        dest[destOffset + 8] = (java.lang.Math.fma(_self00, _self11, _t18) - java.lang.Math.fma(_self01, _self10, _t18)) * _t35_inv;
        return dest;
    }

    /** Piece 2 of {@code invert}, split to fit the inline budget; reached only through it. */
    private static float[] invert_sb9cfc455_1_mulAdd(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t28, float _t29, float _t30, float _t35_inv) {
        dest[destOffset] = _t28 * _t35_inv;
        dest[destOffset + 1] = -_t30 * _t35_inv;
        dest[destOffset + 2] = _t29 * _t35_inv;
        dest[destOffset + 3] = (_self02 * _self21 - _self01 * _self22) * _t35_inv;
        dest[destOffset + 4] = (_self00 * _self22 - _self02 * _self20) * _t35_inv;
        dest[destOffset + 5] = (_self01 * _self20 - _self00 * _self21) * _t35_inv;
        dest[destOffset + 6] = (_self01 * _self12 - _self02 * _self11) * _t35_inv;
        dest[destOffset + 7] = (_self02 * _self10 - _self00 * _self12) * _t35_inv;
        dest[destOffset + 8] = (_self00 * _self11 - _self01 * _self10) * _t35_inv;
        return dest;
    }

    /** {@link #invert(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer invert(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.invert_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.invert_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #invert(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer invert(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.invert_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.invert_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #invert(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long invert(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.invert_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Compute the inverse of the product of this matrix and {@code other} as
     * {@code (this * other)^-1} and store the result in {@code dest}.
     * <p>
     * This method inverts the factors separately and multiplies the inverses in reverse order.
     * Accuracy depends on the condition numbers of the individual factors. The condition number of
     * {@code this * other} can be as large as their product.
     * <p>
     * Valid input: the product of this matrix and {@code other} must be invertible; the elements
     * accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param other the storage holding the right factor of the product
     * @param otherOffset the element index in {@code other} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] invertProduct(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return invertProduct_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        float _other00 = other[otherOffset];
        float _other10 = other[otherOffset + 1];
        float _other20 = other[otherOffset + 2];
        float _other01 = other[otherOffset + 3];
        float _other11 = other[otherOffset + 4];
        float _other21 = other[otherOffset + 5];
        float _other02 = other[otherOffset + 6];
        float _other12 = other[otherOffset + 7];
        float _other22 = other[otherOffset + 8];
        float _t21 = -(_other11 * _other20);
        float _t81 = java.lang.Math.fma(_other10, _other21, _t21) - java.lang.Math.fma(_other11, _other20, _t21);
        float _t22 = -_other12 * _other21;
        float _t82 = java.lang.Math.fma(_other11, _other22, _t22) - java.lang.Math.fma(_other12, _other21, _t22);
        float _t23 = -_other12 * _other20;
        float _t83 = java.lang.Math.fma(_other10, _other22, _t23) - java.lang.Math.fma(_other12, _other20, _t23);
        return invertProduct_sbd09442e_1_fma(dest, destOffset, src, srcOffset, other, otherOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22, _t81, _t82, _t83, java.lang.Math.fma(_other02, _t81, java.lang.Math.fma(_other00, _t82, -(_other01 * _t83))));
    }

    /** {@code invertProduct} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] invertProduct_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        float _other00 = other[otherOffset];
        float _other10 = other[otherOffset + 1];
        float _other20 = other[otherOffset + 2];
        float _other01 = other[otherOffset + 3];
        float _other11 = other[otherOffset + 4];
        float _other21 = other[otherOffset + 5];
        float _other02 = other[otherOffset + 6];
        float _other12 = other[otherOffset + 7];
        float _other22 = other[otherOffset + 8];
        float _t81 = _other10 * _other21 - _other11 * _other20;
        float _t82 = _other11 * _other22 - _other12 * _other21;
        float _t83 = _other10 * _other22 - _other12 * _other20;
        return invertProduct_sbd09442e_1_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22, _t81, _t82, _t83, _other02 * _t81 + (_other00 * _t82 - _other01 * _t83));
    }

    /** Part of {@code invertProduct}, split to fit the inline budget; reached only through it. */
    private static void invertProduct_sbd09442e_528_fma(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _other00, float _other10, float _other20, float _other01, float _other11, float _other21, float _other02, float _other12, float _other22, float _t81, float _t82, float _t83, float _ct0, float _t84, float _t85, float _t86, float _ct1) {
        float _t20 = -_other02 * _other11;
        float _t109 = 1.0f / _ct0;
        float _t120 = (java.lang.Math.fma(_other01, _other12, _t20) - java.lang.Math.fma(_other02, _other11, _t20)) * _t109;
        float _t122 = invertProduct_sbd09442e_528_sbe6dbfea_1_fma(dest, destOffset, _other01, _other21, _other02, _other22, _t82, _ct0, _t84, _t85, _t86, _ct1, _t120);
        float _t34 = -_other00 * _other12;
        float _t132 = (java.lang.Math.fma(_other02, _other10, _t34) - java.lang.Math.fma(_other00, _other12, _t34)) * _t109;
        float _t133 = invertProduct_sbd09442e_528_sbe6dbfea_2_fma(dest, destOffset, _other00, _other20, _other02, _other22, _t83, _ct0, _t84, _t85, _t86, _ct1, _t132);
        float _t36 = -_other01 * _other10;
        float _t135 = (java.lang.Math.fma(_other00, _other11, _t36) - java.lang.Math.fma(_other01, _other10, _t36)) * _t109;
        invertProduct_sbd09442e_528_sbe6dbfea_4_fma(dest, destOffset, _self00, _self10, _self01, _self11, _self02, _self12, _t81, _t82, _t83, _ct0, _ct1, _t120, _t122, _t132, _t133, _t135, invertProduct_sbd09442e_528_sbe6dbfea_3_fma(dest, destOffset, _self00, _self20, _self01, _self21, _self02, _self22, _other00, _other20, _other01, _other21, _t81, _t82, _t83, _ct0, _t84, _t85, _t86, _ct1, _t120, _t122, _t132, _t133, _t135));
    }

    /** Part of {@code invertProduct}, split to fit the inline budget; reached only through it. */
    private static void invertProduct_sbd09442e_528_mulAdd(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _other00, float _other10, float _other20, float _other01, float _other11, float _other21, float _other02, float _other12, float _other22, float _t81, float _t82, float _t83, float _ct0, float _t84, float _t85, float _t86, float _ct1) {
        float _t109 = 1.0f / _ct0;
        float _t120 = (_other01 * _other12 - _other02 * _other11) * _t109;
        float _t122 = invertProduct_sbd09442e_528_sbe6dbfea_1_mulAdd(dest, destOffset, _other01, _other21, _other02, _other22, _t82, _ct0, _t84, _t85, _t86, _ct1, _t120);
        float _t132 = (_other02 * _other10 - _other00 * _other12) * _t109;
        float _t133 = invertProduct_sbd09442e_528_sbe6dbfea_2_mulAdd(dest, destOffset, _other00, _other20, _other02, _other22, _t83, _ct0, _t84, _t85, _t86, _ct1, _t132);
        float _t135 = (_other00 * _other11 - _other01 * _other10) * _t109;
        invertProduct_sbd09442e_528_sbe6dbfea_4_mulAdd(dest, destOffset, _self00, _self10, _self01, _self11, _self02, _self12, _t81, _t82, _t83, _ct0, _ct1, _t120, _t122, _t132, _t133, _t135, invertProduct_sbd09442e_528_sbe6dbfea_3_mulAdd(dest, destOffset, _self00, _self20, _self01, _self21, _self02, _self22, _other00, _other20, _other01, _other21, _t81, _t82, _t83, _ct0, _t84, _t85, _t86, _ct1, _t120, _t122, _t132, _t133, _t135));
    }

    /** Part 1 of {@code invertProduct_sbd09442e_528}, split to fit the inline budget; reached only through it. */
    private static float invertProduct_sbd09442e_528_sbe6dbfea_1_fma(float[] dest, int destOffset, float _other01, float _other21, float _other02, float _other22, float _t82, float _ct0, float _t84, float _t85, float _t86, float _ct1, float _t120) {
        float _t109 = 1.0f / _ct0;
        float _t111 = 1.0f / _ct1;
        float _t27 = -_other01 * _other22;
        float _t122 = (java.lang.Math.fma(_other02, _other21, _t27) - java.lang.Math.fma(_other01, _other22, _t27)) * _t109;
        dest[destOffset] = java.lang.Math.fma(_t120, _t84 * _t111, java.lang.Math.fma(_t122, _t86 * _t111, _t82 * _t109 * (_t85 * _t111)));
        return _t122;
    }

    /** Part 1 of {@code invertProduct_sbd09442e_528}, split to fit the inline budget; reached only through it. */
    private static float invertProduct_sbd09442e_528_sbe6dbfea_1_mulAdd(float[] dest, int destOffset, float _other01, float _other21, float _other02, float _other22, float _t82, float _ct0, float _t84, float _t85, float _t86, float _ct1, float _t120) {
        float _t109 = 1.0f / _ct0;
        float _t111 = 1.0f / _ct1;
        float _t122 = (_other02 * _other21 - _other01 * _other22) * _t109;
        dest[destOffset] = _t120 * (_t84 * _t111) + (_t122 * (_t86 * _t111) + _t82 * _t109 * (_t85 * _t111));
        return _t122;
    }

    /** Part 2 of {@code invertProduct_sbd09442e_528}, split to fit the inline budget; reached only through it. */
    private static float invertProduct_sbd09442e_528_sbe6dbfea_2_fma(float[] dest, int destOffset, float _other00, float _other20, float _other02, float _other22, float _t83, float _ct0, float _t84, float _t85, float _t86, float _ct1, float _t132) {
        float _t109 = 1.0f / _ct0;
        float _t111 = 1.0f / _ct1;
        float _t35 = -_other02 * _other20;
        float _t133 = (java.lang.Math.fma(_other00, _other22, _t35) - java.lang.Math.fma(_other02, _other20, _t35)) * _t109;
        dest[destOffset + 1] = java.lang.Math.fma(_t132, _t84 * _t111, java.lang.Math.fma(_t133, _t86 * _t111, -_t83 * _t109 * (_t85 * _t111)));
        return _t133;
    }

    /** Part 2 of {@code invertProduct_sbd09442e_528}, split to fit the inline budget; reached only through it. */
    private static float invertProduct_sbd09442e_528_sbe6dbfea_2_mulAdd(float[] dest, int destOffset, float _other00, float _other20, float _other02, float _other22, float _t83, float _ct0, float _t84, float _t85, float _t86, float _ct1, float _t132) {
        float _t109 = 1.0f / _ct0;
        float _t111 = 1.0f / _ct1;
        float _t133 = (_other00 * _other22 - _other02 * _other20) * _t109;
        dest[destOffset + 1] = _t132 * (_t84 * _t111) + (_t133 * (_t86 * _t111) - _t83 * _t109 * (_t85 * _t111));
        return _t133;
    }

    /** Part 3 of {@code invertProduct_sbd09442e_528}, split to fit the inline budget; reached only through it. */
    private static float invertProduct_sbd09442e_528_sbe6dbfea_3_fma(float[] dest, int destOffset, float _self00, float _self20, float _self01, float _self21, float _self02, float _self22, float _other00, float _other20, float _other01, float _other21, float _t81, float _t82, float _t83, float _ct0, float _t84, float _t85, float _t86, float _ct1, float _t120, float _t122, float _t132, float _t133, float _t135) {
        float _t109 = 1.0f / _ct0;
        float _t111 = 1.0f / _ct1;
        float _t37 = -_other00 * _other21;
        float _t136 = (java.lang.Math.fma(_other01, _other20, _t37) - java.lang.Math.fma(_other00, _other21, _t37)) * _t109;
        float _t137 = _t81 * _t109;
        dest[destOffset + 2] = java.lang.Math.fma(_t135, _t84 * _t111, java.lang.Math.fma(_t136, _t86 * _t111, _t137 * (_t85 * _t111)));
        float _t28 = -_self00 * _self21;
        float _t141 = (java.lang.Math.fma(_self01, _self20, _t28) - java.lang.Math.fma(_self00, _self21, _t28)) * _t111;
        float _t29 = -_self02 * _self20;
        float _t142 = (java.lang.Math.fma(_self00, _self22, _t29) - java.lang.Math.fma(_self02, _self20, _t29)) * _t111;
        float _t30 = -_self01 * _self22;
        float _t143 = (java.lang.Math.fma(_self02, _self21, _t30) - java.lang.Math.fma(_self01, _self22, _t30)) * _t111;
        dest[destOffset + 3] = java.lang.Math.fma(_t120, _t141, java.lang.Math.fma(_t122, _t142, _t82 * _t109 * _t143));
        dest[destOffset + 4] = java.lang.Math.fma(_t132, _t141, java.lang.Math.fma(_t133, _t142, -_t83 * _t109 * _t143));
        dest[destOffset + 5] = java.lang.Math.fma(_t135, _t141, java.lang.Math.fma(_t136, _t142, _t137 * _t143));
        return _t136;
    }

    /** Part 3 of {@code invertProduct_sbd09442e_528}, split to fit the inline budget; reached only through it. */
    private static float invertProduct_sbd09442e_528_sbe6dbfea_3_mulAdd(float[] dest, int destOffset, float _self00, float _self20, float _self01, float _self21, float _self02, float _self22, float _other00, float _other20, float _other01, float _other21, float _t81, float _t82, float _t83, float _ct0, float _t84, float _t85, float _t86, float _ct1, float _t120, float _t122, float _t132, float _t133, float _t135) {
        float _t109 = 1.0f / _ct0;
        float _t111 = 1.0f / _ct1;
        float _t136 = (_other01 * _other20 - _other00 * _other21) * _t109;
        float _t137 = _t81 * _t109;
        dest[destOffset + 2] = _t135 * (_t84 * _t111) + (_t136 * (_t86 * _t111) + _t137 * (_t85 * _t111));
        float _t141 = (_self01 * _self20 - _self00 * _self21) * _t111;
        float _t142 = (_self00 * _self22 - _self02 * _self20) * _t111;
        float _t143 = (_self02 * _self21 - _self01 * _self22) * _t111;
        dest[destOffset + 3] = _t120 * _t141 + (_t122 * _t142 + _t82 * _t109 * _t143);
        dest[destOffset + 4] = _t132 * _t141 + (_t133 * _t142 - _t83 * _t109 * _t143);
        dest[destOffset + 5] = _t135 * _t141 + (_t136 * _t142 + _t137 * _t143);
        return _t136;
    }

    /** Part 4 of {@code invertProduct_sbd09442e_528}, split to fit the inline budget; reached only through it. */
    private static void invertProduct_sbd09442e_528_sbe6dbfea_4_fma(float[] dest, int destOffset, float _self00, float _self10, float _self01, float _self11, float _self02, float _self12, float _t81, float _t82, float _t83, float _ct0, float _ct1, float _t120, float _t122, float _t132, float _t133, float _t135, float _t136) {
        float _t109 = 1.0f / _ct0;
        float _t111 = 1.0f / _ct1;
        float _t31 = -_self01 * _self10;
        float _t144 = (java.lang.Math.fma(_self00, _self11, _t31) - java.lang.Math.fma(_self01, _self10, _t31)) * _t111;
        float _t32 = -_self00 * _self12;
        float _t145 = (java.lang.Math.fma(_self02, _self10, _t32) - java.lang.Math.fma(_self00, _self12, _t32)) * _t111;
        float _t33 = -_self02 * _self11;
        float _t146 = (java.lang.Math.fma(_self01, _self12, _t33) - java.lang.Math.fma(_self02, _self11, _t33)) * _t111;
        dest[destOffset + 6] = java.lang.Math.fma(_t120, _t144, java.lang.Math.fma(_t122, _t145, _t82 * _t109 * _t146));
        dest[destOffset + 7] = java.lang.Math.fma(_t132, _t144, java.lang.Math.fma(_t133, _t145, -_t83 * _t109 * _t146));
        dest[destOffset + 8] = java.lang.Math.fma(_t135, _t144, java.lang.Math.fma(_t136, _t145, _t81 * _t109 * _t146));
    }

    /** Part 4 of {@code invertProduct_sbd09442e_528}, split to fit the inline budget; reached only through it. */
    private static void invertProduct_sbd09442e_528_sbe6dbfea_4_mulAdd(float[] dest, int destOffset, float _self00, float _self10, float _self01, float _self11, float _self02, float _self12, float _t81, float _t82, float _t83, float _ct0, float _ct1, float _t120, float _t122, float _t132, float _t133, float _t135, float _t136) {
        float _t109 = 1.0f / _ct0;
        float _t111 = 1.0f / _ct1;
        float _t144 = (_self00 * _self11 - _self01 * _self10) * _t111;
        float _t145 = (_self02 * _self10 - _self00 * _self12) * _t111;
        float _t146 = (_self01 * _self12 - _self02 * _self11) * _t111;
        dest[destOffset + 6] = _t120 * _t144 + (_t122 * _t145 + _t82 * _t109 * _t146);
        dest[destOffset + 7] = _t132 * _t144 + (_t133 * _t145 - _t83 * _t109 * _t146);
        dest[destOffset + 8] = _t135 * _t144 + (_t136 * _t145 + _t81 * _t109 * _t146);
    }

    /** Piece 2 of {@code invertProduct}, split to fit the inline budget; reached only through it. */
    private static float[] invertProduct_sbd09442e_1_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _other00, float _other10, float _other20, float _other01, float _other11, float _other21, float _other02, float _other12, float _other22, float _t81, float _t82, float _t83, float _ct0) {
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.fma(java.lang.Math.abs(_other00 * _other11 * _other22), 2.3841858E-7f, 1.1754944E-38f) && java.lang.Math.abs(_ct0) < 8.507059E37f)) return Float3x3OpsKernelsArray.invertProduct_degenerate(dest, destOffset, src, srcOffset, other, otherOffset);
        float _t24 = -(_self11 * _self20);
        float _t84 = java.lang.Math.fma(_self10, _self21, _t24) - java.lang.Math.fma(_self11, _self20, _t24);
        float _t25 = -(_self12 * _self21);
        float _t85 = java.lang.Math.fma(_self11, _self22, _t25) - java.lang.Math.fma(_self12, _self21, _t25);
        float _t26 = -(_self10 * _self22);
        float _t86 = java.lang.Math.fma(_self12, _self20, _t26) - java.lang.Math.fma(_self10, _self22, _t26);
        float _ct1 = java.lang.Math.fma(_self02, _t84, java.lang.Math.fma(_self00, _t85, _self01 * _t86));
        if (!(java.lang.Math.abs(_ct1) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 2.3841858E-7f, 1.1754944E-38f) && java.lang.Math.abs(_ct1) < 8.507059E37f)) return Float3x3OpsKernelsArray.invertProduct_degenerate(dest, destOffset, src, srcOffset, other, otherOffset);
        invertProduct_sbd09442e_528_fma(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22, _t81, _t82, _t83, _ct0, _t84, _t85, _t86, _ct1);
        return dest;
    }

    /** Piece 2 of {@code invertProduct}, split to fit the inline budget; reached only through it. */
    private static float[] invertProduct_sbd09442e_1_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _other00, float _other10, float _other20, float _other01, float _other11, float _other21, float _other02, float _other12, float _other22, float _t81, float _t82, float _t83, float _ct0) {
        if (!(java.lang.Math.abs(_ct0) > java.lang.Math.abs(_other00 * _other11 * _other22) * 2.3841858E-7f + 1.1754944E-38f && java.lang.Math.abs(_ct0) < 8.507059E37f)) return Float3x3OpsKernelsArray.invertProduct_degenerate(dest, destOffset, src, srcOffset, other, otherOffset);
        float _t84 = _self10 * _self21 - _self11 * _self20;
        float _t85 = _self11 * _self22 - _self12 * _self21;
        float _t86 = _self12 * _self20 - _self10 * _self22;
        float _ct1 = _self02 * _t84 + (_self00 * _t85 + _self01 * _t86);
        if (!(java.lang.Math.abs(_ct1) > java.lang.Math.abs(_self00 * _self11 * _self22) * 2.3841858E-7f + 1.1754944E-38f && java.lang.Math.abs(_ct1) < 8.507059E37f)) return Float3x3OpsKernelsArray.invertProduct_degenerate(dest, destOffset, src, srcOffset, other, otherOffset);
        invertProduct_sbd09442e_528_mulAdd(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _other00, _other10, _other20, _other01, _other11, _other21, _other02, _other12, _other22, _t81, _t82, _t83, _ct0, _t84, _t85, _t86, _ct1);
        return dest;
    }

    /** {@link #invertProduct(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer invertProduct(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer other, int otherOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.invertProduct_unsafe(dest, destOffset, src, srcOffset, other, otherOffset);
        return Float3x3OpsKernelsTypedBuffer.invertProduct_api(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@link #invertProduct(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer invertProduct(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.invertProduct_unsafe(dest, destOffset, src, srcOffset, other, otherOffset);
        return Float3x3OpsKernelsByteBuffer.invertProduct_api(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@link #invertProduct(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long invertProduct(long dest, long src, long other) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.invertProduct_unsafe(dest, src, other);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Compute the normal matrix by transposing the inverse of this matrix and store the result in
     * {@code dest}.
     * <p>
     * Valid input: this matrix must be invertible; the elements accessed must lie within the given
     * storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] normal(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return normal_mulAdd(dest, destOffset, src, srcOffset);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t10 = -_self12 * _self21;
        float _t11 = -(_self11 * _self20);
        float _t12 = -_self12 * _self20;
        float _t28 = java.lang.Math.fma(_self11, _self22, _t10) - java.lang.Math.fma(_self12, _self21, _t10);
        float _t29 = java.lang.Math.fma(_self10, _self21, _t11) - java.lang.Math.fma(_self11, _self20, _t11);
        float _t30 = java.lang.Math.fma(_self10, _self22, _t12) - java.lang.Math.fma(_self12, _self20, _t12);
        float _t35 = java.lang.Math.fma(_self02, _t29, java.lang.Math.fma(_self00, _t28, -(_self01 * _t30)));
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.fma(java.lang.Math.abs(_self00 * _self11 * _self22), 2.3841858E-7f, 1.1754944E-38f) && java.lang.Math.abs(_t35) < 8.507059E37f)) return Float3x3OpsKernelsArray.normal_degenerate(dest, destOffset, src, srcOffset);
        return normal_s6b709694_1_fma(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, -_self01 * _self22, -_self02 * _self20, -_self00 * _self21, -_self02 * _self11, -_self00 * _self12, -_self01 * _self10, _t28, _t29, _t30, 1.0f / _t35);
    }

    /** {@code normal} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] normal_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t28 = _self11 * _self22 - _self12 * _self21;
        float _t29 = _self10 * _self21 - _self11 * _self20;
        float _t30 = _self10 * _self22 - _self12 * _self20;
        float _t35 = _self02 * _t29 + (_self00 * _t28 - _self01 * _t30);
        if (!(java.lang.Math.abs(_t35) > java.lang.Math.abs(_self00 * _self11 * _self22) * 2.3841858E-7f + 1.1754944E-38f && java.lang.Math.abs(_t35) < 8.507059E37f)) return Float3x3OpsKernelsArray.normal_degenerate(dest, destOffset, src, srcOffset);
        return normal_s6b709694_1_mulAdd(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t28, _t29, _t30, 1.0f / _t35);
    }

    /** Piece 2 of {@code normal}, split to fit the inline budget; reached only through it. */
    private static float[] normal_s6b709694_1_fma(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t13, float _t14, float _t15, float _t16, float _t17, float _t18, float _t28, float _t29, float _t30, float _t35_inv) {
        dest[destOffset] = _t28 * _t35_inv;
        dest[destOffset + 1] = (java.lang.Math.fma(_self02, _self21, _t13) - java.lang.Math.fma(_self01, _self22, _t13)) * _t35_inv;
        dest[destOffset + 2] = (java.lang.Math.fma(_self01, _self12, _t16) - java.lang.Math.fma(_self02, _self11, _t16)) * _t35_inv;
        dest[destOffset + 3] = -_t30 * _t35_inv;
        dest[destOffset + 4] = (java.lang.Math.fma(_self00, _self22, _t14) - java.lang.Math.fma(_self02, _self20, _t14)) * _t35_inv;
        dest[destOffset + 5] = (java.lang.Math.fma(_self02, _self10, _t17) - java.lang.Math.fma(_self00, _self12, _t17)) * _t35_inv;
        dest[destOffset + 6] = _t29 * _t35_inv;
        dest[destOffset + 7] = (java.lang.Math.fma(_self01, _self20, _t15) - java.lang.Math.fma(_self00, _self21, _t15)) * _t35_inv;
        dest[destOffset + 8] = (java.lang.Math.fma(_self00, _self11, _t18) - java.lang.Math.fma(_self01, _self10, _t18)) * _t35_inv;
        return dest;
    }

    /** Piece 2 of {@code normal}, split to fit the inline budget; reached only through it. */
    private static float[] normal_s6b709694_1_mulAdd(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t28, float _t29, float _t30, float _t35_inv) {
        dest[destOffset] = _t28 * _t35_inv;
        dest[destOffset + 1] = (_self02 * _self21 - _self01 * _self22) * _t35_inv;
        dest[destOffset + 2] = (_self01 * _self12 - _self02 * _self11) * _t35_inv;
        dest[destOffset + 3] = -_t30 * _t35_inv;
        dest[destOffset + 4] = (_self00 * _self22 - _self02 * _self20) * _t35_inv;
        dest[destOffset + 5] = (_self02 * _self10 - _self00 * _self12) * _t35_inv;
        dest[destOffset + 6] = _t29 * _t35_inv;
        dest[destOffset + 7] = (_self01 * _self20 - _self00 * _self21) * _t35_inv;
        dest[destOffset + 8] = (_self00 * _self11 - _self01 * _self10) * _t35_inv;
        return dest;
    }

    /** {@link #normal(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer normal(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.normal_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.normal_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #normal(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer normal(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.normal_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.normal_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #normal(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long normal(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.normal_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Compute the trace of this matrix.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return the trace of this matrix
     */
    public static float trace(float[] src, int srcOffset) {
        return src[srcOffset + 8] + (src[srcOffset] + src[srcOffset + 4]);
    }

    /** {@link #trace(float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static float trace(java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.trace_unsafe(src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.trace_api(src, srcOffset);
    }

    /** {@link #trace(float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static float trace(java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.trace_unsafe(src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.trace_api(src, srcOffset);
    }

    /** {@link #trace(float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static float trace(long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.trace_unsafe(src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Transpose this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] transpose(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self01;
        dest[destOffset + 2] = _self02;
        dest[destOffset + 3] = _self10;
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = _self12;
        dest[destOffset + 6] = _self20;
        dest[destOffset + 7] = _self21;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@link #transpose(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer transpose(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.transpose_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.transpose_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #transpose(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer transpose(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.transpose_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.transpose_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #transpose(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long transpose(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.transpose_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Add {@code other} to this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param other the storage holding the matrix to add
     * @param otherOffset the element index in {@code other} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] add(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        for (int _i = 0; _i < 9; _i++) {
            dest[destOffset + _i] = other[otherOffset + _i] + src[srcOffset + _i];
        }
        return dest;
    }

    /** {@link #add(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer add(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer other, int otherOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.add_unsafe(dest, destOffset, src, srcOffset, other, otherOffset);
        return Float3x3OpsKernelsTypedBuffer.add_api(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@link #add(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer add(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.add_unsafe(dest, destOffset, src, srcOffset, other, otherOffset);
        return Float3x3OpsKernelsByteBuffer.add_api(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@link #add(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long add(long dest, long src, long other) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.add_unsafe(dest, src, other);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Multiply each component of this matrix by {@code scalar} and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param scalar the factor to multiply each component by
     * @return {@code dest}
     */
    public static float[] mul(float[] dest, int destOffset, float[] src, int srcOffset, float scalar) {
        for (int _i = 0; _i < 9; _i++) {
            dest[destOffset + _i] = scalar * src[srcOffset + _i];
        }
        return dest;
    }

    /** {@link #mul(float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer mul(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float scalar) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.mul_unsafe(dest, destOffset, src, srcOffset, scalar);
        return Float3x3OpsKernelsTypedBuffer.mul_api(dest, destOffset, src, srcOffset, scalar);
    }

    /** {@link #mul(float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer mul(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float scalar) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.mul_unsafe(dest, destOffset, src, srcOffset, scalar);
        return Float3x3OpsKernelsByteBuffer.mul_api(dest, destOffset, src, srcOffset, scalar);
    }

    /** {@link #mul(float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long mul(long dest, long src, float scalar) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.mul_unsafe(dest, src, scalar);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Negate this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] negate(float[] dest, int destOffset, float[] src, int srcOffset) {
        for (int _i = 0; _i < 9; _i++) {
            dest[destOffset + _i] = -src[srcOffset + _i];
        }
        return dest;
    }

    /** {@link #negate(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer negate(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.negate_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.negate_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #negate(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer negate(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.negate_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.negate_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #negate(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long negate(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.negate_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Subtract {@code other} from this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param other the storage holding the matrix to subtract
     * @param otherOffset the element index in {@code other} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] sub(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        for (int _i = 0; _i < 9; _i++) {
            dest[destOffset + _i] = src[srcOffset + _i] - other[otherOffset + _i];
        }
        return dest;
    }

    /** {@link #sub(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer sub(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer other, int otherOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.sub_unsafe(dest, destOffset, src, srcOffset, other, otherOffset);
        return Float3x3OpsKernelsTypedBuffer.sub_api(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@link #sub(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer sub(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.sub_unsafe(dest, destOffset, src, srcOffset, other, otherOffset);
        return Float3x3OpsKernelsByteBuffer.sub_api(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@link #sub(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long sub(long dest, long src, long other) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.sub_unsafe(dest, src, other);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to the given values.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param v the storage holding the matrix to copy
     * @param vOffset the element index in {@code v} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] set(float[] dest, int destOffset, float[] v, int vOffset) {
        for (int _i = 0; _i < 9; _i++) {
            dest[destOffset + _i] = v[vOffset + _i];
        }
        return dest;
    }

    /** {@link #set(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer set(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.set_unsafe(dest, destOffset, v, vOffset);
        return Float3x3OpsKernelsTypedBuffer.set_api(dest, destOffset, v, vOffset);
    }

    /** {@link #set(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer set(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.set_unsafe(dest, destOffset, v, vOffset);
        return Float3x3OpsKernelsByteBuffer.set_api(dest, destOffset, v, vOffset);
    }

    /** {@link #set(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long set(long dest, long v) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.set_unsafe(dest, v);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to the given 2x2 matrix, copying the overlapping cells and filling the rest
     * with identity.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param m the storage holding the matrix to copy from
     * @param mOffset the element index in {@code m} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] setMat2x2(float[] dest, int destOffset, float[] m, int mOffset) {
        float _m10 = m[mOffset + 1];
        float _m01 = m[mOffset + 2];
        float _m11 = m[mOffset + 3];
        dest[destOffset] = m[mOffset];
        dest[destOffset + 1] = _m10;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = _m01;
        dest[destOffset + 4] = _m11;
        dest[destOffset + 5] = 0.0f;
        dest[destOffset + 6] = 0.0f;
        dest[destOffset + 7] = 0.0f;
        dest[destOffset + 8] = 1.0f;
        return dest;
    }

    /** {@link #setMat2x2(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer setMat2x2(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer m, int mOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && m.isDirect() && m.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.setMat2x2_unsafe(dest, destOffset, m, mOffset);
        return Float3x3OpsKernelsTypedBuffer.setMat2x2_api(dest, destOffset, m, mOffset);
    }

    /** {@link #setMat2x2(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer setMat2x2(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer m, int mOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && m.isDirect() && m.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.setMat2x2_unsafe(dest, destOffset, m, mOffset);
        return Float3x3OpsKernelsByteBuffer.setMat2x2_api(dest, destOffset, m, mOffset);
    }

    /** {@link #setMat2x2(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long setMat2x2(long dest, long m) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.setMat2x2_unsafe(dest, m);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to the given 2x3 matrix, copying the overlapping cells and filling the rest
     * with identity.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param m the storage holding the matrix to copy from
     * @param mOffset the element index in {@code m} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] setMat2x3(float[] dest, int destOffset, float[] m, int mOffset) {
        float _m10 = m[mOffset + 1];
        float _m01 = m[mOffset + 2];
        float _m11 = m[mOffset + 3];
        float _m02 = m[mOffset + 4];
        float _m12 = m[mOffset + 5];
        dest[destOffset] = m[mOffset];
        dest[destOffset + 1] = _m10;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = _m01;
        dest[destOffset + 4] = _m11;
        dest[destOffset + 5] = 0.0f;
        dest[destOffset + 6] = _m02;
        dest[destOffset + 7] = _m12;
        dest[destOffset + 8] = 1.0f;
        return dest;
    }

    /** {@link #setMat2x3(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer setMat2x3(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer m, int mOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && m.isDirect() && m.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.setMat2x3_unsafe(dest, destOffset, m, mOffset);
        return Float3x3OpsKernelsTypedBuffer.setMat2x3_api(dest, destOffset, m, mOffset);
    }

    /** {@link #setMat2x3(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer setMat2x3(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer m, int mOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && m.isDirect() && m.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.setMat2x3_unsafe(dest, destOffset, m, mOffset);
        return Float3x3OpsKernelsByteBuffer.setMat2x3_api(dest, destOffset, m, mOffset);
    }

    /** {@link #setMat2x3(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long setMat2x3(long dest, long m) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.setMat2x3_unsafe(dest, m);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to the given 3x4 matrix, copying the overlapping cells and dropping the rest.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param m the storage holding the matrix to copy from
     * @param mOffset the element index in {@code m} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] setMat3x4(float[] dest, int destOffset, float[] m, int mOffset) {
        float _m01 = m[mOffset + 1];
        float _m02 = m[mOffset + 2];
        float _m10 = m[mOffset + 4];
        float _m11 = m[mOffset + 5];
        float _m12 = m[mOffset + 6];
        float _m20 = m[mOffset + 8];
        float _m21 = m[mOffset + 9];
        float _m22 = m[mOffset + 10];
        dest[destOffset] = m[mOffset];
        dest[destOffset + 1] = _m10;
        dest[destOffset + 2] = _m20;
        dest[destOffset + 3] = _m01;
        dest[destOffset + 4] = _m11;
        dest[destOffset + 5] = _m21;
        dest[destOffset + 6] = _m02;
        dest[destOffset + 7] = _m12;
        dest[destOffset + 8] = _m22;
        return dest;
    }

    /** {@link #setMat3x4(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer setMat3x4(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer m, int mOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && m.isDirect() && m.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.setMat3x4_unsafe(dest, destOffset, m, mOffset);
        return Float3x3OpsKernelsTypedBuffer.setMat3x4_api(dest, destOffset, m, mOffset);
    }

    /** {@link #setMat3x4(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer setMat3x4(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer m, int mOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && m.isDirect() && m.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.setMat3x4_unsafe(dest, destOffset, m, mOffset);
        return Float3x3OpsKernelsByteBuffer.setMat3x4_api(dest, destOffset, m, mOffset);
    }

    /** {@link #setMat3x4(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long setMat3x4(long dest, long m) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.setMat3x4_unsafe(dest, m);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to the given 4x4 matrix, copying the overlapping cells and dropping the rest.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param m the storage holding the matrix to copy from
     * @param mOffset the element index in {@code m} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] setMat4x4(float[] dest, int destOffset, float[] m, int mOffset) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            int _lom = _l * 4;
            float _em1 = m[mOffset + _lom + 1];
            float _em2 = m[mOffset + _lom + 2];
            dest[destOffset + _lo] = m[mOffset + _lom];
            dest[destOffset + _lo + 1] = _em1;
            dest[destOffset + _lo + 2] = _em2;
        }
        return dest;
    }

    /** {@link #setMat4x4(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer setMat4x4(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer m, int mOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && m.isDirect() && m.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.setMat4x4_unsafe(dest, destOffset, m, mOffset);
        return Float3x3OpsKernelsTypedBuffer.setMat4x4_api(dest, destOffset, m, mOffset);
    }

    /** {@link #setMat4x4(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer setMat4x4(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer m, int mOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && m.isDirect() && m.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.setMat4x4_unsafe(dest, destOffset, m, mOffset);
        return Float3x3OpsKernelsByteBuffer.setMat4x4_api(dest, destOffset, m, mOffset);
    }

    /** {@link #setMat4x4(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long setMat4x4(long dest, long m) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.setMat4x4_unsafe(dest, m);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Replace the translation of this matrix, keeping every other element.
     * <p>
     * Only the first two elements of the last column change, so a square matrix keeps the
     * projective element that sits below them. Unlike {@code translate}, this replaces the
     * translation instead of composing a translation onto the existing transformation.
     * <p>
     * This method writes to {@code dest} and leaves {@code this} unchanged.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param tX the {@code x} component of the translation offsets {@code (tX, tY)}
     * @param tY the {@code y} component of the translation offsets {@code (tX, tY)}
     * @return {@code dest}
     */
    public static float[] withTranslation(float[] dest, int destOffset, float[] src, int srcOffset, float tX, float tY) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = _self01;
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = tX;
        dest[destOffset + 7] = tY;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@link #withTranslation(float[], int, float[], int, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer withTranslation(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float tX, float tY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.withTranslation_unsafe(dest, destOffset, src, srcOffset, tX, tY);
        return Float3x3OpsKernelsTypedBuffer.withTranslation_api(dest, destOffset, src, srcOffset, tX, tY);
    }

    /** {@link #withTranslation(float[], int, float[], int, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer withTranslation(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float tX, float tY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.withTranslation_unsafe(dest, destOffset, src, srcOffset, tX, tY);
        return Float3x3OpsKernelsByteBuffer.withTranslation_api(dest, destOffset, src, srcOffset, tX, tY);
    }

    /** {@link #withTranslation(float[], int, float[], int, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long withTranslation(long dest, long src, float tX, float tY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.withTranslation_unsafe(dest, src, tX, tY);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Replace the translation of this matrix, keeping every other element.
     * <p>
     * Only the first two elements of the last column change, so a square matrix keeps the
     * projective element that sits below them. Unlike {@code translate}, this replaces the
     * translation instead of composing a translation onto the existing transformation.
     * <p>
     * This method writes to {@code dest} and leaves {@code this} unchanged.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param t the storage holding the translation offsets
     * @param tOffset the element index in {@code t} at which the vector starts
     * @return {@code dest}
     */
    public static float[] withTranslation(float[] dest, int destOffset, float[] src, int srcOffset, float[] t, int tOffset) {
        float _tx = t[tOffset];
        float _ty = t[tOffset + 1];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = _self01;
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = _tx;
        dest[destOffset + 7] = _ty;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@link #withTranslation(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer withTranslation(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer t, int tOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && t.isDirect() && t.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.withTranslation_unsafe(dest, destOffset, src, srcOffset, t, tOffset);
        return Float3x3OpsKernelsTypedBuffer.withTranslation_api(dest, destOffset, src, srcOffset, t, tOffset);
    }

    /** {@link #withTranslation(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer withTranslation(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer t, int tOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && t.isDirect() && t.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.withTranslation_unsafe(dest, destOffset, src, srcOffset, t, tOffset);
        return Float3x3OpsKernelsByteBuffer.withTranslation_api(dest, destOffset, src, srcOffset, t, tOffset);
    }

    /** {@link #withTranslation(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long withTranslation(long dest, long src, long t) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.withTranslation_unsafe(dest, src, t);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to the given rigid transform's rotation block (the translation is dropped).
     * <p>
     * Valid input: {@code (rRX, rRY, rRZ, rRW)} must have unit length; the elements accessed must
     * lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param rTX the {@code tX} component of the rigid transform
     *        {@code (rTX, rTY, rTZ, rRX, rRY, rRZ, rRW)}
     * @param rTY the {@code tY} component of the rigid transform
     *        {@code (rTX, rTY, rTZ, rRX, rRY, rRZ, rRW)}
     * @param rTZ the {@code tZ} component of the rigid transform
     *        {@code (rTX, rTY, rTZ, rRX, rRY, rRZ, rRW)}
     * @param rRX the {@code rX} component of the rigid transform
     *        {@code (rTX, rTY, rTZ, rRX, rRY, rRZ, rRW)}
     * @param rRY the {@code rY} component of the rigid transform
     *        {@code (rTX, rTY, rTZ, rRX, rRY, rRZ, rRW)}
     * @param rRZ the {@code rZ} component of the rigid transform
     *        {@code (rTX, rTY, rTZ, rRX, rRY, rRZ, rRW)}
     * @param rRW the {@code rW} component of the rigid transform
     *        {@code (rTX, rTY, rTZ, rRX, rRY, rRZ, rRW)}
     * @return {@code dest}
     */
    public static float[] makeFromRigid(float[] dest, int destOffset, float rTX, float rTY, float rTZ, float rRX, float rRY, float rRZ, float rRW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeFromRigid_mulAdd(dest, destOffset, rRX, rRY, rRZ, rRW);
        float _t0 = -rRY;
        float _t2 = -rRX;
        float _t3 = rRY + rRY;
        float _t4 = rRZ + rRZ;
        float _t5 = rRX + rRX;
        float _t6 = rRW * _t4;
        float _t7 = rRW * _t3;
        float _t8 = rRW * _t5;
        float _t9 = java.lang.Math.fma(-rRZ, _t4, 1.0f);
        dest[destOffset] = java.lang.Math.fma(_t0, _t3, _t9);
        dest[destOffset + 1] = java.lang.Math.fma(rRY, _t5, _t6);
        dest[destOffset + 2] = java.lang.Math.fma(rRZ, _t5, -_t7);
        dest[destOffset + 3] = java.lang.Math.fma(rRY, _t5, -_t6);
        dest[destOffset + 4] = java.lang.Math.fma(_t2, _t5, _t9);
        dest[destOffset + 5] = java.lang.Math.fma(rRZ, _t3, _t8);
        dest[destOffset + 6] = java.lang.Math.fma(rRZ, _t5, _t7);
        dest[destOffset + 7] = java.lang.Math.fma(rRZ, _t3, -_t8);
        dest[destOffset + 8] = java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0f));
        return dest;
    }

    /**
     * {@code makeFromRigid} with plain multiply-adds ({@code joml.useFma}). Shared by the identical
     * private paths of {@code makeFromRigid} and {@code makeFromDualQuat}; reached only through
     * them.
     */
    private static float[] makeFromRigid_mulAdd(float[] dest, int destOffset, float rRX, float rRY, float rRZ, float rRW) {
        float _t0 = -rRY;
        float _t2 = -rRX;
        float _t3 = rRY + rRY;
        float _t4 = rRZ + rRZ;
        float _t5 = rRX + rRX;
        float _t6 = rRW * _t4;
        float _t7 = rRW * _t3;
        float _t8 = rRW * _t5;
        float _t9 = 1.0f - rRZ * _t4;
        dest[destOffset] = _t0 * _t3 + _t9;
        dest[destOffset + 1] = rRY * _t5 + _t6;
        dest[destOffset + 2] = rRZ * _t5 - _t7;
        dest[destOffset + 3] = rRY * _t5 - _t6;
        dest[destOffset + 4] = _t2 * _t5 + _t9;
        dest[destOffset + 5] = rRZ * _t3 + _t8;
        dest[destOffset + 6] = rRZ * _t5 + _t7;
        dest[destOffset + 7] = rRZ * _t3 - _t8;
        dest[destOffset + 8] = _t2 * _t5 + (_t0 * _t3 + 1.0f);
        return dest;
    }

    /** {@link #makeFromRigid(float[], int, float, float, float, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeFromRigid(java.nio.FloatBuffer dest, int destOffset, float rTX, float rTY, float rTZ, float rRX, float rRY, float rRZ, float rRW) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeFromRigid_unsafe(dest, destOffset, rRX, rRY, rRZ, rRW);
        return Float3x3OpsKernelsTypedBuffer.makeFromRigid_api(dest, destOffset, rTX, rTY, rTZ, rRX, rRY, rRZ, rRW);
    }

    /** {@link #makeFromRigid(float[], int, float, float, float, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeFromRigid(java.nio.ByteBuffer dest, int destOffset, float rTX, float rTY, float rTZ, float rRX, float rRY, float rRZ, float rRW) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeFromRigid_unsafe(dest, destOffset, rRX, rRY, rRZ, rRW);
        return Float3x3OpsKernelsByteBuffer.makeFromRigid_api(dest, destOffset, rRX, rRY, rRZ, rRW);
    }

    /** {@link #makeFromRigid(float[], int, float, float, float, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeFromRigid(long dest, float rTX, float rTY, float rTZ, float rRX, float rRY, float rRZ, float rRW) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeFromRigid_unsafe(dest, rRX, rRY, rRZ, rRW);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to the given transform's linear block {@code R * S} (the translation is
     * dropped).
     * <p>
     * Valid input: {@code (tRX, tRY, tRZ, tRW)} must have unit length; the elements accessed must
     * lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param tTX the {@code tX} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @param tTY the {@code tY} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @param tTZ the {@code tZ} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @param tRX the {@code rX} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @param tRY the {@code rY} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @param tRZ the {@code rZ} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @param tRW the {@code rW} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @param tSX the {@code sX} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @param tSY the {@code sY} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @param tSZ the {@code sZ} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @return {@code dest}
     */
    public static float[] makeFromTransform(float[] dest, int destOffset, float tTX, float tTY, float tTZ, float tRX, float tRY, float tRZ, float tRW, float tSX, float tSY, float tSZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeFromTransform_mulAdd(dest, destOffset, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ);
        float _t0 = tSX + tSX;
        float _t1 = tSY + tSY;
        float _t2 = tSZ + tSZ;
        float _t3 = tRZ * tRZ;
        float _t4 = tRZ * tRW;
        float _t5 = tRY * tRW;
        float _t6 = tRX * tRW;
        dest[destOffset] = java.lang.Math.fma(-java.lang.Math.fma(tRY, tRY, _t3), _t0, tSX);
        dest[destOffset + 1] = java.lang.Math.fma(tRX, tRY, _t4) * _t0;
        dest[destOffset + 2] = java.lang.Math.fma(tRX, tRZ, -_t5) * _t0;
        dest[destOffset + 3] = java.lang.Math.fma(tRX, tRY, -_t4) * _t1;
        dest[destOffset + 4] = java.lang.Math.fma(-java.lang.Math.fma(tRX, tRX, _t3), _t1, tSY);
        dest[destOffset + 5] = java.lang.Math.fma(tRY, tRZ, _t6) * _t1;
        dest[destOffset + 6] = java.lang.Math.fma(tRX, tRZ, _t5) * _t2;
        dest[destOffset + 7] = java.lang.Math.fma(tRY, tRZ, -_t6) * _t2;
        dest[destOffset + 8] = java.lang.Math.fma(-java.lang.Math.fma(tRX, tRX, tRY * tRY), _t2, tSZ);
        return dest;
    }

    /** {@code makeFromTransform} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeFromTransform_mulAdd(float[] dest, int destOffset, float tRX, float tRY, float tRZ, float tRW, float tSX, float tSY, float tSZ) {
        float _t0 = tSX + tSX;
        float _t1 = tSY + tSY;
        float _t2 = tSZ + tSZ;
        float _t3 = tRZ * tRZ;
        float _t4 = tRZ * tRW;
        float _t5 = tRY * tRW;
        float _t6 = tRX * tRW;
        dest[destOffset] = tSX - (tRY * tRY + _t3) * _t0;
        dest[destOffset + 1] = (tRX * tRY + _t4) * _t0;
        dest[destOffset + 2] = (tRX * tRZ - _t5) * _t0;
        dest[destOffset + 3] = (tRX * tRY - _t4) * _t1;
        dest[destOffset + 4] = tSY - (tRX * tRX + _t3) * _t1;
        dest[destOffset + 5] = (tRY * tRZ + _t6) * _t1;
        dest[destOffset + 6] = (tRX * tRZ + _t5) * _t2;
        dest[destOffset + 7] = (tRY * tRZ - _t6) * _t2;
        dest[destOffset + 8] = tSZ - (tRX * tRX + tRY * tRY) * _t2;
        return dest;
    }

    /** {@link #makeFromTransform(float[], int, float, float, float, float, float, float, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeFromTransform(java.nio.FloatBuffer dest, int destOffset, float tTX, float tTY, float tTZ, float tRX, float tRY, float tRZ, float tRW, float tSX, float tSY, float tSZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeFromTransform_unsafe(dest, destOffset, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ);
        return Float3x3OpsKernelsTypedBuffer.makeFromTransform_api(dest, destOffset, tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ);
    }

    /** {@link #makeFromTransform(float[], int, float, float, float, float, float, float, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeFromTransform(java.nio.ByteBuffer dest, int destOffset, float tTX, float tTY, float tTZ, float tRX, float tRY, float tRZ, float tRW, float tSX, float tSY, float tSZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeFromTransform_unsafe(dest, destOffset, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ);
        return Float3x3OpsKernelsByteBuffer.makeFromTransform_api(dest, destOffset, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ);
    }

    /** {@link #makeFromTransform(float[], int, float, float, float, float, float, float, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeFromTransform(long dest, float tTX, float tTY, float tTZ, float tRX, float tRY, float tRZ, float tRW, float tSX, float tSY, float tSZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeFromTransform_unsafe(dest, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Extract the upper-left 2x2 linear block of this matrix (dropping the translation column and
     * the last row) and store the result in {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] to2x2(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self10 = src[srcOffset + 1];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self01;
        dest[destOffset + 3] = _self11;
        return dest;
    }

    /** {@link #to2x2(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer to2x2(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.to2x2_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.to2x2_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #to2x2(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer to2x2(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.to2x2_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.to2x2_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #to2x2(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long to2x2(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.to2x2_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Truncate this matrix to a 2x3 matrix, dropping the last row (assumed {@code 0, 0, 1}), and
     * store the result in {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] to2x3(float[] dest, int destOffset, float[] src, int srcOffset) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 2;
            int _loself = _l * 3;
            float _eself1 = src[srcOffset + _loself + 1];
            dest[destOffset + _lo] = src[srcOffset + _loself];
            dest[destOffset + _lo + 1] = _eself1;
        }
        return dest;
    }

    /** {@link #to2x3(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer to2x3(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.to2x3_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.to2x3_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #to2x3(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer to2x3(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.to2x3_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.to2x3_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #to2x3(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long to2x3(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.to2x3_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Extend this matrix to a 3x4 matrix with a zero translation column and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] to3x4(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self01;
        dest[destOffset + 2] = _self02;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = _self10;
        dest[destOffset + 5] = _self11;
        dest[destOffset + 6] = _self12;
        dest[destOffset + 7] = 0.0f;
        dest[destOffset + 8] = _self20;
        dest[destOffset + 9] = _self21;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = 0.0f;
        return dest;
    }

    /** {@link #to3x4(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer to3x4(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.to3x4_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.to3x4_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #to3x4(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer to3x4(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.to3x4_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.to3x4_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #to3x4(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long to3x4(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.to3x4_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Extend this matrix to a 4x4 matrix, filling the missing cells with identity, and store the
     * result in {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] to4x4(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = _self01;
        dest[destOffset + 5] = _self11;
        dest[destOffset + 6] = _self21;
        dest[destOffset + 7] = 0.0f;
        dest[destOffset + 8] = _self02;
        dest[destOffset + 9] = _self12;
        dest[destOffset + 10] = _self22;
        dest[destOffset + 11] = 0.0f;
        dest[destOffset + 12] = 0.0f;
        dest[destOffset + 13] = 0.0f;
        dest[destOffset + 14] = 0.0f;
        dest[destOffset + 15] = 1.0f;
        return dest;
    }

    /** {@link #to4x4(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer to4x4(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.to4x4_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.to4x4_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #to4x4(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer to4x4(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.to4x4_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.to4x4_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #to4x4(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long to4x4(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.to4x4_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Convert this matrix (assumed orthonormal) to a pure-rotation dual quaternion and store the
     * result in {@code dest}.
     * <p>
     * Valid input: this matrix must be a rotation matrix; the elements accessed must lie within the
     * given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the dual quaternion starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] toDualQuat(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t1 = 1.0f - _self00;
        float _t13 = _self22 + (_self00 + _self11);
        float _t14 = 1.0f + _t13;
        float _t15 = _self00 + (1.0f - _self11 - _self22);
        float _t16 = _self11 + (_t1 - _self22);
        float _t17 = _self22 + (_t1 - _self11);
        return toDualQuat_sf778db25_1(dest, destOffset, _self00, _self11, _self22, _self21 - _self12, _self01 + _self10, _self02 + _self20, _self02 - _self20, _self12 + _self21, _self10 - _self01, _t13, _t14, _t15, _t16, _t17, 0.5f / (float) java.lang.Math.sqrt(_t14), 0.5f / (float) java.lang.Math.sqrt(_t16), 0.5f / (float) java.lang.Math.sqrt(_t17), 0.5f / (float) java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code toDualQuat}, split to fit the inline budget; reached only through it. */
    private static float[] toDualQuat_sf778db25_1(float[] dest, int destOffset, float _self00, float _self11, float _self22, float _t3, float _t5, float _t6, float _t7, float _t8, float _t9, float _t13, float _t14, float _t15, float _t16, float _t17, float _sp0, float _sp1, float _sp2, float _sp3) {
        if (_t13 > 0.0f) {
            dest[destOffset] = _sp0 * _t3;
            dest[destOffset + 1] = _sp0 * _t7;
            dest[destOffset + 2] = _sp0 * _t9;
            dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t14);
        } else {
            if (_self00 > Math.max(_self11, _self22)) {
                dest[destOffset] = 0.5f * (float) java.lang.Math.sqrt(_t15);
                dest[destOffset + 1] = _sp3 * _t5;
                dest[destOffset + 2] = _sp3 * _t6;
                dest[destOffset + 3] = _sp3 * _t3;
            } else {
                if (_self11 > _self22) {
                    dest[destOffset] = _sp1 * _t5;
                    dest[destOffset + 1] = 0.5f * (float) java.lang.Math.sqrt(_t16);
                    dest[destOffset + 2] = _sp1 * _t8;
                    dest[destOffset + 3] = _sp1 * _t7;
                } else {
                    dest[destOffset] = _sp2 * _t6;
                    dest[destOffset + 1] = _sp2 * _t8;
                    dest[destOffset + 2] = 0.5f * (float) java.lang.Math.sqrt(_t17);
                    dest[destOffset + 3] = _sp2 * _t9;
                }
            }
        }
        dest[destOffset + 4] = 0.0f;
        dest[destOffset + 5] = 0.0f;
        dest[destOffset + 6] = 0.0f;
        dest[destOffset + 7] = 0.0f;
        return dest;
    }

    /** {@link #toDualQuat(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer toDualQuat(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.toDualQuat_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.toDualQuat_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #toDualQuat(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer toDualQuat(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.toDualQuat_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.toDualQuat_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #toDualQuat(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long toDualQuat(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.toDualQuat_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Extract this matrix's rotation into a rigid transform with zero translation (scale is removed
     * by normalizing the columns, but shear is not removed: a sheared block yields a rotation
     * quaternion that is not unit length) and store the result in {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the rigid transform starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] toRigid(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return toRigid_mulAdd(dest, destOffset, src, srcOffset);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _ct0 = java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11));
        if (!(_ct0 > 1.1754944E-38f && _ct0 < Float.POSITIVE_INFINITY)) return Float3x3OpsKernelsArray.toRigid_degenerate(dest, destOffset, src, srcOffset);
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_ct0);
        float _ct1 = java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12));
        if (!(_ct1 > 1.1754944E-38f && _ct1 < Float.POSITIVE_INFINITY)) return Float3x3OpsKernelsArray.toRigid_degenerate(dest, destOffset, src, srcOffset);
        float _t16 = 1.0f / (float) java.lang.Math.sqrt(_ct1);
        float _ct2 = java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10));
        if (!(_ct2 > 1.1754944E-38f && _ct2 < Float.POSITIVE_INFINITY)) return Float3x3OpsKernelsArray.toRigid_degenerate(dest, destOffset, src, srcOffset);
        float _t17 = 1.0f / (float) java.lang.Math.sqrt(_ct2);
        return toRigid_s90eee297_1_fma(dest, destOffset, _self00, _self01, _self11, _self21, _self02, _self12, _self22, -_self11, -_self22, _t15, _t16, _t17, _self10 * _t17, _self22 * _t16, _self12 * _t16, _self20 * _t17, _self21 * _t15);
    }

    /** {@code toRigid} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] toRigid_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _ct0 = _self21 * _self21 + (_self01 * _self01 + _self11 * _self11);
        if (!(_ct0 > 1.1754944E-38f && _ct0 < Float.POSITIVE_INFINITY)) return Float3x3OpsKernelsArray.toRigid_degenerate(dest, destOffset, src, srcOffset);
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_ct0);
        float _ct1 = _self22 * _self22 + (_self02 * _self02 + _self12 * _self12);
        if (!(_ct1 > 1.1754944E-38f && _ct1 < Float.POSITIVE_INFINITY)) return Float3x3OpsKernelsArray.toRigid_degenerate(dest, destOffset, src, srcOffset);
        float _t16 = 1.0f / (float) java.lang.Math.sqrt(_ct1);
        float _ct2 = _self20 * _self20 + (_self00 * _self00 + _self10 * _self10);
        if (!(_ct2 > 1.1754944E-38f && _ct2 < Float.POSITIVE_INFINITY)) return Float3x3OpsKernelsArray.toRigid_degenerate(dest, destOffset, src, srcOffset);
        float _t17 = 1.0f / (float) java.lang.Math.sqrt(_ct2);
        return toRigid_s90eee297_1_mulAdd(dest, destOffset, _self00, _self01, _self11, _self21, _self02, _self12, _self22, -_self11, -_self22, _t15, _t16, _t17, _self10 * _t17, _self22 * _t16, _self12 * _t16, _self20 * _t17, _self21 * _t15);
    }

    /** Piece 2 of {@code toRigid}, split to fit the inline budget; reached only through it. */
    private static float[] toRigid_s90eee297_1_fma(float[] dest, int destOffset, float _self00, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t0, float _t1, float _t15, float _t16, float _t17, float _t18, float _t19, float _t20, float _t21, float _t23) {
        float _t24 = _self11 * _t15;
        float _t26 = _self00 * _t17;
        float _t43, _t44, _t45;
        if (java.lang.Math.fma(java.lang.Math.fma(-_t18, _t19, _t20 * _t21), _self01 * _t15, java.lang.Math.fma(java.lang.Math.fma(_t18, _t23, -(_t24 * _t21)), _self02 * _t16, java.lang.Math.fma(_t24, _t19, -(_t20 * _t23)) * _t26)) < 0.0f) {
            _t43 = -_t26;
            _t44 = -_t18;
            _t45 = -_t21;
        } else {
            _t43 = _t26;
            _t44 = _t18;
            _t45 = _t21;
        }
        float _t46 = 1.0f + _t43;
        float _t47 = 1.0f - _t43;
        return toRigid_s90eee297_1_fma_sb58c0fcb_1(dest, destOffset, _self01, _self11, _self21, _self02, _self12, _self22, _t15, _t16, _t19, _t20, _t23, _t24, _t43, _t44, _t45, java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_self22, _t16, _t46)), java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_t1, _t16, _t47)), java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_t0, _t15, _t47)), java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_t1, _t16, _t46)));
    }

    /** Piece 2 of {@code toRigid_s90eee297_1_fma}, split to fit the inline budget; reached only through it. */
    private static float[] toRigid_s90eee297_1_fma_sb58c0fcb_1(float[] dest, int destOffset, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t15, float _t16, float _t19, float _t20, float _t23, float _t24, float _t43, float _t44, float _t45, float _t58, float _t60, float _t61, float _t62) {
        return toRigid_s90eee297_2_fma(dest, destOffset, _self11, _self22, _t15, _t16, _t19, _t24, java.lang.Math.fma(_self12, _t16, _t23), java.lang.Math.fma(_self21, _t15, -_t20), _t43, java.lang.Math.fma(_self01, _t15, _t44), java.lang.Math.fma(_self02, _t16, _t45), java.lang.Math.fma(_self02, _t16, -_t45), java.lang.Math.fma(-_self01, _t15, _t44), _t58, 0.5f / (float) java.lang.Math.sqrt(_t58), _t60, _t61, _t62, 0.5f / (float) java.lang.Math.sqrt(_t60), 0.5f / (float) java.lang.Math.sqrt(_t61), 0.5f / (float) java.lang.Math.sqrt(_t62));
    }

    /** Piece 2 of {@code toRigid}, split to fit the inline budget; reached only through it. */
    private static float[] toRigid_s90eee297_1_mulAdd(float[] dest, int destOffset, float _self00, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t0, float _t1, float _t15, float _t16, float _t17, float _t18, float _t19, float _t20, float _t21, float _t23) {
        float _t24 = _self11 * _t15;
        float _t26 = _self00 * _t17;
        float _t43, _t44, _t45;
        if ((_t20 * _t21 - _t18 * _t19) * (_self01 * _t15) + ((_t18 * _t23 - _t24 * _t21) * (_self02 * _t16) + (_t24 * _t19 - _t20 * _t23) * _t26) < 0.0f) {
            _t43 = -_t26;
            _t44 = -_t18;
            _t45 = -_t21;
        } else {
            _t43 = _t26;
            _t44 = _t18;
            _t45 = _t21;
        }
        float _t46 = 1.0f + _t43;
        float _t47 = 1.0f - _t43;
        float _t58 = _self11 * _t15 + (_self22 * _t16 + _t46);
        float _t60 = _self11 * _t15 + (_t1 * _t16 + _t47);
        float _t61 = _self22 * _t16 + (_t0 * _t15 + _t47);
        float _t62 = _t0 * _t15 + (_t1 * _t16 + _t46);
        return toRigid_s90eee297_2_mulAdd(dest, destOffset, _self11, _self22, _t15, _t16, _t19, _t24, _self12 * _t16 + _t23, _self21 * _t15 - _t20, _t43, _self01 * _t15 + _t44, _self02 * _t16 + _t45, _self02 * _t16 - _t45, _t44 - _self01 * _t15, _t58, 0.5f / (float) java.lang.Math.sqrt(_t58), _t60, _t61, _t62, 0.5f / (float) java.lang.Math.sqrt(_t60), 0.5f / (float) java.lang.Math.sqrt(_t61), 0.5f / (float) java.lang.Math.sqrt(_t62));
    }

    /** Piece 3 of {@code toRigid}, split to fit the inline budget; reached only through it. */
    private static float[] toRigid_s90eee297_2_fma(float[] dest, int destOffset, float _self11, float _self22, float _t15, float _t16, float _t19, float _t24, float _t27, float _t31, float _t43, float _t49, float _t50, float _t51, float _t52, float _t58, float _sp0, float _t60, float _t61, float _t62, float _sp1, float _sp2, float _sp3) {
        if (java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_self22, _t16, _t43)) > 0.0f) {
            dest[destOffset + 3] = _sp0 * _t31;
            dest[destOffset + 4] = _sp0 * _t51;
            dest[destOffset + 5] = _sp0 * _t52;
            dest[destOffset + 6] = 0.5f * (float) java.lang.Math.sqrt(_t58);
        } else {
            if (_t43 > Math.max(_t24, _t19)) {
                dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t62);
                dest[destOffset + 4] = _sp3 * _t49;
                dest[destOffset + 5] = _sp3 * _t50;
                dest[destOffset + 6] = _sp3 * _t31;
            } else {
                if (_t24 > _t19) {
                    dest[destOffset + 3] = _sp1 * _t49;
                    dest[destOffset + 4] = 0.5f * (float) java.lang.Math.sqrt(_t60);
                    dest[destOffset + 5] = _sp1 * _t27;
                    dest[destOffset + 6] = _sp1 * _t51;
                } else {
                    dest[destOffset + 3] = _sp2 * _t50;
                    dest[destOffset + 4] = _sp2 * _t27;
                    dest[destOffset + 5] = 0.5f * (float) java.lang.Math.sqrt(_t61);
                    dest[destOffset + 6] = _sp2 * _t52;
                }
            }
        }
        dest[destOffset] = 0.0f;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        return dest;
    }

    /** Piece 3 of {@code toRigid}, split to fit the inline budget; reached only through it. */
    private static float[] toRigid_s90eee297_2_mulAdd(float[] dest, int destOffset, float _self11, float _self22, float _t15, float _t16, float _t19, float _t24, float _t27, float _t31, float _t43, float _t49, float _t50, float _t51, float _t52, float _t58, float _sp0, float _t60, float _t61, float _t62, float _sp1, float _sp2, float _sp3) {
        if (_self11 * _t15 + (_self22 * _t16 + _t43) > 0.0f) {
            dest[destOffset + 3] = _sp0 * _t31;
            dest[destOffset + 4] = _sp0 * _t51;
            dest[destOffset + 5] = _sp0 * _t52;
            dest[destOffset + 6] = 0.5f * (float) java.lang.Math.sqrt(_t58);
        } else {
            if (_t43 > Math.max(_t24, _t19)) {
                dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t62);
                dest[destOffset + 4] = _sp3 * _t49;
                dest[destOffset + 5] = _sp3 * _t50;
                dest[destOffset + 6] = _sp3 * _t31;
            } else {
                if (_t24 > _t19) {
                    dest[destOffset + 3] = _sp1 * _t49;
                    dest[destOffset + 4] = 0.5f * (float) java.lang.Math.sqrt(_t60);
                    dest[destOffset + 5] = _sp1 * _t27;
                    dest[destOffset + 6] = _sp1 * _t51;
                } else {
                    dest[destOffset + 3] = _sp2 * _t50;
                    dest[destOffset + 4] = _sp2 * _t27;
                    dest[destOffset + 5] = 0.5f * (float) java.lang.Math.sqrt(_t61);
                    dest[destOffset + 6] = _sp2 * _t52;
                }
            }
        }
        dest[destOffset] = 0.0f;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        return dest;
    }

    /** {@link #toRigid(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer toRigid(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.toRigid_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.toRigid_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #toRigid(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer toRigid(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.toRigid_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.toRigid_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #toRigid(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long toRigid(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.toRigid_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Decompose this matrix's linear {@code R * S} block into a TRS transform with zero translation
     * (scale is removed by normalizing the columns, but shear is not removed: a sheared block
     * yields a rotation quaternion that is not unit length) and store the result in {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the transform starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] toTransform(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return toTransform_mulAdd(dest, destOffset, src, srcOffset);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t12 = java.lang.Math.fma(_self21, _self21, java.lang.Math.fma(_self01, _self01, _self11 * _self11));
        if (!(_t12 > 1.1754944E-38f && _t12 < Float.POSITIVE_INFINITY)) return Float3x3OpsKernelsArray.toTransform_degenerate(dest, destOffset, src, srcOffset);
        float _t13 = java.lang.Math.fma(_self22, _self22, java.lang.Math.fma(_self02, _self02, _self12 * _self12));
        if (!(_t13 > 1.1754944E-38f && _t13 < Float.POSITIVE_INFINITY)) return Float3x3OpsKernelsArray.toTransform_degenerate(dest, destOffset, src, srcOffset);
        float _t14 = java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10));
        if (!(_t14 > 1.1754944E-38f && _t14 < Float.POSITIVE_INFINITY)) return Float3x3OpsKernelsArray.toTransform_degenerate(dest, destOffset, src, srcOffset);
        float _t18 = (float) java.lang.Math.sqrt(_t14);
        return toTransform_s6d67c622_1(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t12, _t13, 1.0f / (float) java.lang.Math.sqrt(_t13), _t18, 1.0f / _t18);
    }

    /** Piece 2 of {@code toTransform}, split to fit the inline budget; reached only through it. */
    private static float[] toTransform_s6d67c622_1(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t12, float _t13, float _t16, float _t18, float _t17) {
        return toTransform_s4b418b3e_3_fma(dest, destOffset, _self00, _self01, _self11, _self21, _self02, _self12, _self22, -_self11, -_self22, _t12, _t13, 1.0f / (float) java.lang.Math.sqrt(_t12), _t16, _t18, _t17, _self10 * _t17, _self22 * _t16, _self12 * _t16, _self20 * _t17);
    }

    /** {@code toTransform} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] toTransform_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t12 = _self21 * _self21 + (_self01 * _self01 + _self11 * _self11);
        if (!(_t12 > 1.1754944E-38f && _t12 < Float.POSITIVE_INFINITY)) return Float3x3OpsKernelsArray.toTransform_degenerate(dest, destOffset, src, srcOffset);
        float _t13 = _self22 * _self22 + (_self02 * _self02 + _self12 * _self12);
        if (!(_t13 > 1.1754944E-38f && _t13 < Float.POSITIVE_INFINITY)) return Float3x3OpsKernelsArray.toTransform_degenerate(dest, destOffset, src, srcOffset);
        float _t14 = _self20 * _self20 + (_self00 * _self00 + _self10 * _self10);
        if (!(_t14 > 1.1754944E-38f && _t14 < Float.POSITIVE_INFINITY)) return Float3x3OpsKernelsArray.toTransform_degenerate(dest, destOffset, src, srcOffset);
        float _t16 = 1.0f / (float) java.lang.Math.sqrt(_t13);
        float _t18 = (float) java.lang.Math.sqrt(_t14);
        float _t17 = 1.0f / _t18;
        return toTransform_s4b418b3e_3_mulAdd(dest, destOffset, _self00, _self01, _self11, _self21, _self02, _self12, _self22, -_self11, -_self22, _t12, _t13, 1.0f / (float) java.lang.Math.sqrt(_t12), _t16, _t18, _t17, _self10 * _t17, _self22 * _t16, _self12 * _t16, _self20 * _t17);
    }

    /** Part 1 of {@code toTransform}, split to fit the inline budget; reached only through it. */
    private static float toTransform_s4b418b3e_1_fma(float _self01, float _self02, float _t15, float _t16, float _t19, float _t20, float _t21, float _t22, float _t24, float _t25, float _t27) {
        return java.lang.Math.fma(java.lang.Math.fma(-_t19, _t20, _t21 * _t22), _self01 * _t15, java.lang.Math.fma(java.lang.Math.fma(_t19, _t24, -(_t25 * _t22)), _self02 * _t16, java.lang.Math.fma(_t25, _t20, -(_t21 * _t24)) * _t27));
    }

    /** Part 1 of {@code toTransform}, split to fit the inline budget; reached only through it. */
    private static float toTransform_s4b418b3e_1_mulAdd(float _self01, float _self02, float _t15, float _t16, float _t19, float _t20, float _t21, float _t22, float _t24, float _t25, float _t27) {
        return (_t21 * _t22 - _t19 * _t20) * (_self01 * _t15) + ((_t19 * _t24 - _t25 * _t22) * (_self02 * _t16) + (_t25 * _t20 - _t21 * _t24) * _t27);
    }

    /** Part 2 of {@code toTransform}, split to fit the inline budget; reached only through it. */
    private static void toTransform_s4b418b3e_2(float[] dest, int destOffset, float _t18, float _t20, float _t25, float _t28, float _t32, float _t33, float _t43, float _t44, float _t50, float _t51, float _t52, float _t53, float _t58, float _t59, float _sp0, float _t61, float _t62, float _t63, float _sp1) {
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t63);
        dest[destOffset] = 0.0f;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = _t58 > 0.0f ? _sp0 * _t32 : _t44 > _t33 ? 0.5f * (float) java.lang.Math.sqrt(_t63) : _t25 > _t20 ? _sp1 * _t50 : _sp2 * _t51;
        dest[destOffset + 4] = _t58 > 0.0f ? _sp0 * _t52 : _t44 > _t33 ? _sp3 * _t50 : _t25 > _t20 ? 0.5f * (float) java.lang.Math.sqrt(_t61) : _sp2 * _t28;
        dest[destOffset + 5] = _t58 > 0.0f ? _sp0 * _t53 : _t44 > _t33 ? _sp3 * _t51 : _t25 > _t20 ? _sp1 * _t28 : 0.5f * (float) java.lang.Math.sqrt(_t62);
        toTransform_s4b418b3e_2_s96734817_1(dest, destOffset, _t18, _t20, _t25, _t32, _t33, _t43, _t44, _t52, _t53, _t58, _t59, _sp1, _sp2, _sp3);
    }

    /** Piece 2 of {@code toTransform_s4b418b3e_2}, split to fit the inline budget; reached only through it. */
    private static void toTransform_s4b418b3e_2_s96734817_1(float[] dest, int destOffset, float _t18, float _t20, float _t25, float _t32, float _t33, float _t43, float _t44, float _t52, float _t53, float _t58, float _t59, float _sp1, float _sp2, float _sp3) {
        dest[destOffset + 6] = _t58 > 0.0f ? 0.5f * (float) java.lang.Math.sqrt(_t59) : _t44 > _t33 ? _sp3 * _t32 : _t25 > _t20 ? _sp1 * _t52 : _sp2 * _t53;
        dest[destOffset + 7] = _t43 < 0.0f ? -_t18 : _t18;
    }

    /** Piece 2 of {@code toTransform}, split to fit the inline budget; reached only through it. */
    private static float[] toTransform_s4b418b3e_3_fma(float[] dest, int destOffset, float _self00, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t0, float _t1, float _t12, float _t13, float _t15, float _t16, float _t18, float _t17, float _t19, float _t20, float _t21, float _t22) {
        float _t24 = _self21 * _t15;
        float _t25 = _self11 * _t15;
        float _t27 = _self00 * _t17;
        float _t43 = toTransform_s4b418b3e_1_fma(_self01, _self02, _t15, _t16, _t19, _t20, _t21, _t22, _t24, _t25, _t27);
        float _t44, _t45, _t46;
        if (_t43 < 0.0f) {
            _t44 = -_t27;
            _t45 = -_t19;
            _t46 = -_t22;
        } else {
            _t44 = _t27;
            _t45 = _t19;
            _t46 = _t22;
        }
        float _t47 = 1.0f + _t44;
        float _t48 = 1.0f - _t44;
        return toTransform_s4b418b3e_3_fma_s1489985_1(dest, destOffset, _self01, _self11, _self21, _self02, _self12, _self22, _t0, _t1, _t12, _t13, _t15, _t16, _t18, _t20, _t21, _t24, _t25, _t43, _t44, _t45, _t46, _t47, _t48, java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_self22, _t16, _t47)), java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_t1, _t16, _t48)));
    }

    /** Piece 2 of {@code toTransform_s4b418b3e_3_fma}, split to fit the inline budget; reached only through it. */
    private static float[] toTransform_s4b418b3e_3_fma_s1489985_1(float[] dest, int destOffset, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t0, float _t1, float _t12, float _t13, float _t15, float _t16, float _t18, float _t20, float _t21, float _t24, float _t25, float _t43, float _t44, float _t45, float _t46, float _t47, float _t48, float _t59, float _t61) {
        toTransform_s4b418b3e_2(dest, destOffset, _t18, _t20, _t25, java.lang.Math.fma(_self12, _t16, _t24), java.lang.Math.fma(_self21, _t15, -_t21), Math.max(_t25, _t20), _t43, _t44, java.lang.Math.fma(_self01, _t15, _t45), java.lang.Math.fma(_self02, _t16, _t46), java.lang.Math.fma(_self02, _t16, -_t46), java.lang.Math.fma(-_self01, _t15, _t45), java.lang.Math.fma(_self11, _t15, java.lang.Math.fma(_self22, _t16, _t44)), _t59, 0.5f / (float) java.lang.Math.sqrt(_t59), _t61, java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_t0, _t15, _t48)), java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_t1, _t16, _t47)), 0.5f / (float) java.lang.Math.sqrt(_t61));
        dest[destOffset + 8] = (float) java.lang.Math.sqrt(_t12);
        dest[destOffset + 9] = (float) java.lang.Math.sqrt(_t13);
        return dest;
    }

    /** Piece 2 of {@code toTransform}, split to fit the inline budget; reached only through it. */
    private static float[] toTransform_s4b418b3e_3_mulAdd(float[] dest, int destOffset, float _self00, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t0, float _t1, float _t12, float _t13, float _t15, float _t16, float _t18, float _t17, float _t19, float _t20, float _t21, float _t22) {
        float _t24 = _self21 * _t15;
        float _t25 = _self11 * _t15;
        float _t27 = _self00 * _t17;
        float _t43 = toTransform_s4b418b3e_1_mulAdd(_self01, _self02, _t15, _t16, _t19, _t20, _t21, _t22, _t24, _t25, _t27);
        float _t44, _t45, _t46;
        if (_t43 < 0.0f) {
            _t44 = -_t27;
            _t45 = -_t19;
            _t46 = -_t22;
        } else {
            _t44 = _t27;
            _t45 = _t19;
            _t46 = _t22;
        }
        float _t47 = 1.0f + _t44;
        float _t48 = 1.0f - _t44;
        float _t59 = _self11 * _t15 + (_self22 * _t16 + _t47);
        float _t61 = _self11 * _t15 + (_t1 * _t16 + _t48);
        toTransform_s4b418b3e_2(dest, destOffset, _t18, _t20, _t25, _self12 * _t16 + _t24, _self21 * _t15 - _t21, Math.max(_t25, _t20), _t43, _t44, _self01 * _t15 + _t45, _self02 * _t16 + _t46, _self02 * _t16 - _t46, _t45 - _self01 * _t15, _self11 * _t15 + (_self22 * _t16 + _t44), _t59, 0.5f / (float) java.lang.Math.sqrt(_t59), _t61, _self22 * _t16 + (_t0 * _t15 + _t48), _t0 * _t15 + (_t1 * _t16 + _t47), 0.5f / (float) java.lang.Math.sqrt(_t61));
        dest[destOffset + 8] = (float) java.lang.Math.sqrt(_t12);
        dest[destOffset + 9] = (float) java.lang.Math.sqrt(_t13);
        return dest;
    }

    /** {@link #toTransform(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer toTransform(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.toTransform_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.toTransform_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #toTransform(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer toTransform(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.toTransform_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.toTransform_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #toTransform(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long toTransform(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.toTransform_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Extract the rotation part of this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the columns of this matrix must be linearly independent; the elements accessed
     * must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the quaternion starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] decomposeRotation(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return decomposeRotation_mulAdd(dest, destOffset, src, srcOffset);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _t0 = -_self20;
        float _t1 = -_self00;
        float _t2 = -_self10;
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10)));
        float _t17 = _t9 * _t9;
        float _t18 = java.lang.Math.fma(_self20, _self21, java.lang.Math.fma(_self00, _self01, _self10 * _self11)) * _t17;
        float _t22 = java.lang.Math.fma(_t0, _t18, _self21);
        float _t23 = java.lang.Math.fma(_t1, _t18, _self01);
        float _t24 = java.lang.Math.fma(_t2, _t18, _self11);
        float _t28 = java.lang.Math.fma(_self20, _t22, java.lang.Math.fma(_self00, _t23, _self10 * _t24)) * _t17;
        float _t32 = java.lang.Math.fma(_t0, _t28, _t22);
        float _t33 = java.lang.Math.fma(_t1, _t28, _t23);
        float _t34 = java.lang.Math.fma(_t2, _t28, _t24);
        float _t38 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t33, _t33, _t34 * _t34)));
        return decomposeRotation_sfe615416_1_fma(dest, destOffset, src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], _self00 * _t9, _self10 * _t9, _self20 * _t9, _t38 * _t34, _t38 * _t33, _t38 * _t32);
    }

    /** {@code decomposeRotation} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] decomposeRotation_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _t0 = -_self20;
        float _t1 = -_self00;
        float _t2 = -_self10;
        float _t9 = 1.0f / (float) java.lang.Math.sqrt(_self20 * _self20 + (_self00 * _self00 + _self10 * _self10));
        float _t17 = _t9 * _t9;
        float _t18 = (_self20 * _self21 + (_self00 * _self01 + _self10 * _self11)) * _t17;
        float _t22 = _t0 * _t18 + _self21;
        float _t23 = _t1 * _t18 + _self01;
        float _t24 = _t2 * _t18 + _self11;
        float _t28 = (_self20 * _t22 + (_self00 * _t23 + _self10 * _t24)) * _t17;
        float _t32 = _t0 * _t28 + _t22;
        float _t33 = _t1 * _t28 + _t23;
        float _t34 = _t2 * _t28 + _t24;
        float _t38 = 1.0f / (float) java.lang.Math.sqrt(_t32 * _t32 + (_t33 * _t33 + _t34 * _t34));
        return decomposeRotation_sfe615416_1_mulAdd(dest, destOffset, src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], _self00 * _t9, _self10 * _t9, _self20 * _t9, _t38 * _t34, _t38 * _t33, _t38 * _t32);
    }

    /** Piece 2 of {@code decomposeRotation}, split to fit the inline budget; reached only through it. */
    private static float[] decomposeRotation_sfe615416_1_fma(float[] dest, int destOffset, float _self02, float _self12, float _self22, float _t14, float _t15, float _t16, float _t42, float _t43, float _t44) {
        float _t51 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t43));
        float _t52 = java.lang.Math.fma(_t15, _t44, -(_t16 * _t42));
        float _t53 = java.lang.Math.fma(_t16, _t43, -(_t14 * _t44));
        float _t57, _t58, _t59, _t63, _t64, _t65;
        if (java.lang.Math.fma(_self22, _t51, java.lang.Math.fma(_self02, _t52, _self12 * _t53)) < 0.0f) {
            _t57 = -_t14;
            _t58 = -_t15;
            _t59 = -_t16;
            _t63 = -_t51;
            _t64 = -_t53;
            _t65 = -_t52;
        } else {
            _t57 = _t14;
            _t58 = _t15;
            _t59 = _t16;
            _t63 = _t51;
            _t64 = _t53;
            _t65 = _t52;
        }
        float _t60 = _t42 + _t57;
        float _t73 = _t60 + _t63;
        float _t77 = 1.0f + _t73;
        float _t78 = 1.0f + (_t57 - (_t42 + _t63));
        float _t79 = 1.0f + (_t42 - (_t57 + _t63));
        float _t80 = 1.0f + (_t63 - _t60);
        return decomposeRotation_sfe615416_2(dest, destOffset, _t42, _t57, _t63, _t43 + _t58, _t58 - _t43, _t44 - _t64, _t44 + _t64, _t59 + _t65, _t65 - _t59, _t73, _t77, _t78, _t79, _t80, 0.5f / (float) java.lang.Math.sqrt(_t77), 0.5f / (float) java.lang.Math.sqrt(_t79), 0.5f / (float) java.lang.Math.sqrt(_t80), 0.5f / (float) java.lang.Math.sqrt(_t78));
    }

    /** Piece 2 of {@code decomposeRotation}, split to fit the inline budget; reached only through it. */
    private static float[] decomposeRotation_sfe615416_1_mulAdd(float[] dest, int destOffset, float _self02, float _self12, float _self22, float _t14, float _t15, float _t16, float _t42, float _t43, float _t44) {
        float _t51 = _t14 * _t42 - _t15 * _t43;
        float _t52 = _t15 * _t44 - _t16 * _t42;
        float _t53 = _t16 * _t43 - _t14 * _t44;
        float _t57, _t58, _t59, _t63, _t64, _t65;
        if (_self22 * _t51 + (_self02 * _t52 + _self12 * _t53) < 0.0f) {
            _t57 = -_t14;
            _t58 = -_t15;
            _t59 = -_t16;
            _t63 = -_t51;
            _t64 = -_t53;
            _t65 = -_t52;
        } else {
            _t57 = _t14;
            _t58 = _t15;
            _t59 = _t16;
            _t63 = _t51;
            _t64 = _t53;
            _t65 = _t52;
        }
        float _t60 = _t42 + _t57;
        float _t73 = _t60 + _t63;
        float _t77 = 1.0f + _t73;
        float _t78 = 1.0f + (_t57 - (_t42 + _t63));
        float _t79 = 1.0f + (_t42 - (_t57 + _t63));
        float _t80 = 1.0f + (_t63 - _t60);
        return decomposeRotation_sfe615416_2(dest, destOffset, _t42, _t57, _t63, _t43 + _t58, _t58 - _t43, _t44 - _t64, _t44 + _t64, _t59 + _t65, _t65 - _t59, _t73, _t77, _t78, _t79, _t80, 0.5f / (float) java.lang.Math.sqrt(_t77), 0.5f / (float) java.lang.Math.sqrt(_t79), 0.5f / (float) java.lang.Math.sqrt(_t80), 0.5f / (float) java.lang.Math.sqrt(_t78));
    }

    /** Piece 3 of {@code decomposeRotation}, split to fit the inline budget; reached only through it. */
    private static float[] decomposeRotation_sfe615416_2(float[] dest, int destOffset, float _t42, float _t57, float _t63, float _t61, float _t62, float _t66, float _t69, float _t71, float _t72, float _t73, float _t77, float _t78, float _t79, float _t80, float _sp0, float _sp1, float _sp2, float _sp3) {
        if (_t73 > 0.0f) {
            dest[destOffset] = _sp0 * _t66;
            dest[destOffset + 1] = _sp0 * _t72;
            dest[destOffset + 2] = _sp0 * _t62;
            dest[destOffset + 3] = 0.5f * (float) java.lang.Math.sqrt(_t77);
        } else {
            if (_t57 > Math.max(_t42, _t63)) {
                dest[destOffset] = 0.5f * (float) java.lang.Math.sqrt(_t78);
                dest[destOffset + 1] = _sp3 * _t61;
                dest[destOffset + 2] = _sp3 * _t71;
                dest[destOffset + 3] = _sp3 * _t66;
            } else {
                if (_t42 > _t63) {
                    dest[destOffset] = _sp1 * _t61;
                    dest[destOffset + 1] = 0.5f * (float) java.lang.Math.sqrt(_t79);
                    dest[destOffset + 2] = _sp1 * _t69;
                    dest[destOffset + 3] = _sp1 * _t72;
                } else {
                    dest[destOffset] = _sp2 * _t71;
                    dest[destOffset + 1] = _sp2 * _t69;
                    dest[destOffset + 2] = 0.5f * (float) java.lang.Math.sqrt(_t80);
                    dest[destOffset + 3] = _sp2 * _t62;
                }
            }
        }
        return dest;
    }

    /** {@link #decomposeRotation(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer decomposeRotation(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.decomposeRotation_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.decomposeRotation_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #decomposeRotation(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer decomposeRotation(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.decomposeRotation_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.decomposeRotation_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #decomposeRotation(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long decomposeRotation(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.decomposeRotation_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Extract the scaling factors of this matrix via Gram-Schmidt orthogonalization (skew-aware;
     * the x factor carries the sign of a reflection when the determinant is negative) and store the
     * result in {@code dest}.
     * <p>
     * With linearly dependent columns, as with a zero scale, the determinant is zero but for
     * rounding, and the x factor can have either sign.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] decomposeScale(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return decomposeScale_mulAdd(dest, destOffset, src, srcOffset);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = -_self10;
        float _t1 = -_self20;
        float _t2 = -_self00;
        float _t7 = java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10));
        float _t10 = (float) java.lang.Math.sqrt(_t7);
        float _t13 = _t7 != 0.0f ? 1.0f / _t10 : 0.0f;
        float _t18 = _self00 * _t13;
        float _t19 = _self10 * _t13;
        float _t20 = _self20 * _t13;
        float _t22 = _t13 * _t13;
        float _t24 = java.lang.Math.fma(_self20, _self21, java.lang.Math.fma(_self00, _self01, _self10 * _self11)) * _t22;
        float _t33 = -java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self02, _t18, _self12 * _t19));
        return decomposeScale_se3fe734e_1_fma(dest, destOffset, _self00, _self10, _self20, _self02, _self12, _self22, _t0, _t1, _t2, _t10, _t18, _t19, _t20, _t22, java.lang.Math.fma(_t1, _t24, _self21), java.lang.Math.fma(_t2, _t24, _self01), java.lang.Math.fma(_t0, _t24, _self11), java.lang.Math.fma(_t33, _t20, _self22), java.lang.Math.fma(_t33, _t18, _self02), java.lang.Math.fma(_t33, _t19, _self12));
    }

    /** {@code decomposeScale} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] decomposeScale_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = -_self10;
        float _t1 = -_self20;
        float _t2 = -_self00;
        float _t7 = _self20 * _self20 + (_self00 * _self00 + _self10 * _self10);
        float _t10 = (float) java.lang.Math.sqrt(_t7);
        float _t13 = _t7 != 0.0f ? 1.0f / _t10 : 0.0f;
        float _t18 = _self00 * _t13;
        float _t19 = _self10 * _t13;
        float _t20 = _self20 * _t13;
        float _t22 = _t13 * _t13;
        float _t24 = (_self20 * _self21 + (_self00 * _self01 + _self10 * _self11)) * _t22;
        float _t33 = -(_self22 * _t20 + (_self02 * _t18 + _self12 * _t19));
        return decomposeScale_se3fe734e_1_mulAdd(dest, destOffset, _self00, _self10, _self20, _self02, _self12, _self22, _t0, _t1, _t2, _t10, _t18, _t19, _t20, _t22, _t1 * _t24 + _self21, _t2 * _t24 + _self01, _t0 * _t24 + _self11, _t33 * _t20 + _self22, _t33 * _t18 + _self02, _t33 * _t19 + _self12);
    }

    /** Piece 2 of {@code decomposeScale}, split to fit the inline budget; reached only through it. */
    private static float[] decomposeScale_se3fe734e_1_fma(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self02, float _self12, float _self22, float _t0, float _t1, float _t2, float _t10, float _t18, float _t19, float _t20, float _t22, float _t28, float _t29, float _t30, float _t37, float _t38, float _t39) {
        float _t42 = java.lang.Math.fma(_self20, _t28, java.lang.Math.fma(_self00, _t29, _self10 * _t30)) * _t22;
        float _t46 = java.lang.Math.fma(_t0, _t42, _t30);
        float _t47 = java.lang.Math.fma(_t1, _t42, _t28);
        float _t48 = java.lang.Math.fma(_t2, _t42, _t29);
        float _t51 = java.lang.Math.fma(_t47, _t47, java.lang.Math.fma(_t48, _t48, _t46 * _t46));
        float _t53 = (float) java.lang.Math.sqrt(_t51);
        float _t56 = _t51 != 0.0f ? 1.0f / _t53 : 0.0f;
        float _t60 = _t46 * _t56;
        float _t61 = _t48 * _t56;
        float _t62 = _t47 * _t56;
        float _t66 = -java.lang.Math.fma(_t37, _t62, java.lang.Math.fma(_t38, _t61, _t39 * _t60));
        float _t70 = java.lang.Math.fma(_t66, _t62, _t37);
        float _t71 = java.lang.Math.fma(_t66, _t61, _t38);
        float _t72 = java.lang.Math.fma(_t66, _t60, _t39);
        dest[destOffset] = java.lang.Math.fma(_self22, java.lang.Math.fma(_t18, _t60, -(_t19 * _t61)), java.lang.Math.fma(_self02, java.lang.Math.fma(_t19, _t62, -(_t20 * _t60)), _self12 * java.lang.Math.fma(_t20, _t61, -(_t18 * _t62)))) < 0.0f ? -_t10 : _t10;
        dest[destOffset + 1] = _t53;
        dest[destOffset + 2] = (float) java.lang.Math.sqrt(java.lang.Math.fma(_t70, _t70, java.lang.Math.fma(_t71, _t71, _t72 * _t72)));
        return dest;
    }

    /** Piece 2 of {@code decomposeScale}, split to fit the inline budget; reached only through it. */
    private static float[] decomposeScale_se3fe734e_1_mulAdd(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self02, float _self12, float _self22, float _t0, float _t1, float _t2, float _t10, float _t18, float _t19, float _t20, float _t22, float _t28, float _t29, float _t30, float _t37, float _t38, float _t39) {
        float _t42 = (_self20 * _t28 + (_self00 * _t29 + _self10 * _t30)) * _t22;
        float _t46 = _t0 * _t42 + _t30;
        float _t47 = _t1 * _t42 + _t28;
        float _t48 = _t2 * _t42 + _t29;
        float _t51 = _t47 * _t47 + (_t48 * _t48 + _t46 * _t46);
        float _t53 = (float) java.lang.Math.sqrt(_t51);
        float _t56 = _t51 != 0.0f ? 1.0f / _t53 : 0.0f;
        float _t60 = _t46 * _t56;
        float _t61 = _t48 * _t56;
        float _t62 = _t47 * _t56;
        float _t66 = -(_t37 * _t62 + (_t38 * _t61 + _t39 * _t60));
        float _t70 = _t66 * _t62 + _t37;
        float _t71 = _t66 * _t61 + _t38;
        float _t72 = _t66 * _t60 + _t39;
        dest[destOffset] = _self22 * (_t18 * _t60 - _t19 * _t61) + (_self02 * (_t19 * _t62 - _t20 * _t60) + _self12 * (_t20 * _t61 - _t18 * _t62)) < 0.0f ? -_t10 : _t10;
        dest[destOffset + 1] = _t53;
        dest[destOffset + 2] = (float) java.lang.Math.sqrt(_t70 * _t70 + (_t71 * _t71 + _t72 * _t72));
        return dest;
    }

    /** {@link #decomposeScale(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer decomposeScale(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.decomposeScale_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.decomposeScale_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #decomposeScale(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer decomposeScale(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.decomposeScale_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.decomposeScale_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #decomposeScale(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long decomposeScale(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.decomposeScale_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Extract the shear (skew) factors of this matrix via Gram-Schmidt orthogonalization, as
     * {@code (skewYZ, skewXZ, skewXY)} (all zero for a shear-free matrix), and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the columns of this matrix must be linearly independent; the elements accessed
     * must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] decomposeSkew(float[] dest, int destOffset, float[] src, int srcOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return decomposeSkew_mulAdd(dest, destOffset, src, srcOffset);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = -_self20;
        float _t1 = -_self00;
        float _t2 = -_self10;
        float _t8 = java.lang.Math.fma(_self20, _self21, java.lang.Math.fma(_self00, _self01, _self10 * _self11));
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_self20, _self20, java.lang.Math.fma(_self00, _self00, _self10 * _self10)));
        float _t17 = _self20 * _t12;
        float _t18 = _self00 * _t12;
        float _t19 = _self10 * _t12;
        float _t22 = _t12 * _t12;
        float _t24 = _t8 * _t22;
        float _t32 = java.lang.Math.fma(_self22, _t17, java.lang.Math.fma(_self02, _t18, _self12 * _t19));
        return decomposeSkew_s8ddf2286_1_fma(dest, destOffset, _self00, _self10, _self20, _self02, _self12, _self22, _t0, _t1, _t2, _t17, _t18, _t19, _t8 * _t12, _t22, java.lang.Math.fma(_t0, _t24, _self21), java.lang.Math.fma(_t1, _t24, _self01), java.lang.Math.fma(_t2, _t24, _self11), _t32, java.lang.Math.fma(-_t32, _t17, _self22), java.lang.Math.fma(-_t32, _t18, _self02), java.lang.Math.fma(-_t32, _t19, _self12));
    }

    /** {@code decomposeSkew} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] decomposeSkew_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = -_self20;
        float _t1 = -_self00;
        float _t2 = -_self10;
        float _t8 = _self20 * _self21 + (_self00 * _self01 + _self10 * _self11);
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_self20 * _self20 + (_self00 * _self00 + _self10 * _self10));
        float _t17 = _self20 * _t12;
        float _t18 = _self00 * _t12;
        float _t19 = _self10 * _t12;
        float _t22 = _t12 * _t12;
        float _t24 = _t8 * _t22;
        float _t32 = _self22 * _t17 + (_self02 * _t18 + _self12 * _t19);
        return decomposeSkew_s8ddf2286_1_mulAdd(dest, destOffset, _self00, _self10, _self20, _self02, _self12, _self22, _t0, _t1, _t2, _t17, _t18, _t19, _t8 * _t12, _t22, _t0 * _t24 + _self21, _t1 * _t24 + _self01, _t2 * _t24 + _self11, _t32, _self22 - _t32 * _t17, _self02 - _t32 * _t18, _self12 - _t32 * _t19);
    }

    /** Piece 2 of {@code decomposeSkew}, split to fit the inline budget; reached only through it. */
    private static float[] decomposeSkew_s8ddf2286_1_fma(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self02, float _self12, float _self22, float _t0, float _t1, float _t2, float _t17, float _t18, float _t19, float _t21, float _t22, float _t28, float _t29, float _t30, float _t32, float _t36, float _t37, float _t38) {
        float _t41 = java.lang.Math.fma(_self20, _t28, java.lang.Math.fma(_self00, _t29, _self10 * _t30)) * _t22;
        float _t45 = java.lang.Math.fma(_t0, _t41, _t28);
        float _t46 = java.lang.Math.fma(_t1, _t41, _t29);
        float _t47 = java.lang.Math.fma(_t2, _t41, _t30);
        float _t54 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t45, _t45, java.lang.Math.fma(_t46, _t46, _t47 * _t47)));
        float _t58 = _t45 * _t54;
        float _t59 = _t46 * _t54;
        float _t60 = _t47 * _t54;
        float _t73 = java.lang.Math.fma(_t36, _t58, java.lang.Math.fma(_t37, _t59, _t38 * _t60));
        float _t78 = java.lang.Math.fma(-_t73, _t58, _t36);
        float _t79 = java.lang.Math.fma(-_t73, _t59, _t37);
        float _t80 = java.lang.Math.fma(-_t73, _t60, _t38);
        float _t85 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t78, _t78, java.lang.Math.fma(_t79, _t79, _t80 * _t80)));
        if (java.lang.Math.fma(_self22, java.lang.Math.fma(_t18, _t60, -(_t19 * _t59)), java.lang.Math.fma(_self02, java.lang.Math.fma(_t19, _t58, -(_t17 * _t60)), _self12 * java.lang.Math.fma(_t17, _t59, -(_t18 * _t58)))) < 0.0f) {
            dest[destOffset + 1] = _t85 * -_t32;
            dest[destOffset + 2] = _t54 * -_t21;
        } else {
            dest[destOffset + 1] = _t85 * _t32;
            dest[destOffset + 2] = _t54 * _t21;
        }
        dest[destOffset] = _t73 * _t85;
        return dest;
    }

    /** Piece 2 of {@code decomposeSkew}, split to fit the inline budget; reached only through it. */
    private static float[] decomposeSkew_s8ddf2286_1_mulAdd(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self02, float _self12, float _self22, float _t0, float _t1, float _t2, float _t17, float _t18, float _t19, float _t21, float _t22, float _t28, float _t29, float _t30, float _t32, float _t36, float _t37, float _t38) {
        float _t41 = (_self20 * _t28 + (_self00 * _t29 + _self10 * _t30)) * _t22;
        float _t45 = _t0 * _t41 + _t28;
        float _t46 = _t1 * _t41 + _t29;
        float _t47 = _t2 * _t41 + _t30;
        float _t54 = 1.0f / (float) java.lang.Math.sqrt(_t45 * _t45 + (_t46 * _t46 + _t47 * _t47));
        float _t58 = _t45 * _t54;
        float _t59 = _t46 * _t54;
        float _t60 = _t47 * _t54;
        float _t73 = _t36 * _t58 + (_t37 * _t59 + _t38 * _t60);
        float _t78 = _t36 - _t73 * _t58;
        float _t79 = _t37 - _t73 * _t59;
        float _t80 = _t38 - _t73 * _t60;
        float _t85 = 1.0f / (float) java.lang.Math.sqrt(_t78 * _t78 + (_t79 * _t79 + _t80 * _t80));
        if (_self22 * (_t18 * _t60 - _t19 * _t59) + (_self02 * (_t19 * _t58 - _t17 * _t60) + _self12 * (_t17 * _t59 - _t18 * _t58)) < 0.0f) {
            dest[destOffset + 1] = _t85 * -_t32;
            dest[destOffset + 2] = _t54 * -_t21;
        } else {
            dest[destOffset + 1] = _t85 * _t32;
            dest[destOffset + 2] = _t54 * _t21;
        }
        dest[destOffset] = _t73 * _t85;
        return dest;
    }

    /** {@link #decomposeSkew(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer decomposeSkew(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.decomposeSkew_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.decomposeSkew_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #decomposeSkew(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer decomposeSkew(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.decomposeSkew_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.decomposeSkew_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #decomposeSkew(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long decomposeSkew(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.decomposeSkew_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to the identity.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] makeIdentity(float[] dest, int destOffset) {
        dest[destOffset] = 1.0f;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = 1.0f;
        dest[destOffset + 5] = 0.0f;
        dest[destOffset + 6] = 0.0f;
        dest[destOffset + 7] = 0.0f;
        dest[destOffset + 8] = 1.0f;
        return dest;
    }

    /** {@link #makeIdentity(float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeIdentity(java.nio.FloatBuffer dest, int destOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeIdentity_unsafe(dest, destOffset);
        return Float3x3OpsKernelsTypedBuffer.makeIdentity_api(dest, destOffset);
    }

    /** {@link #makeIdentity(float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeIdentity(java.nio.ByteBuffer dest, int destOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeIdentity_unsafe(dest, destOffset);
        return Float3x3OpsKernelsByteBuffer.makeIdentity_api(dest, destOffset);
    }

    /** {@link #makeIdentity(float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeIdentity(long dest) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeIdentity_unsafe(dest);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Linearly interpolate between this matrix and {@code other} using the interpolation factor
     * {@code t} and store the result in {@code dest}.
     * <p>
     * The interpolation starts at this matrix (interpolation factor {@code 0}) and ends at
     * {@code other} (interpolation factor {@code 1}). Each linearly interpolated component is
     * {@code this + (other - this) * t}, as in JOML and glMatrix: monotone in {@code t} and exact
     * at {@code 0}, but at {@code 1} exact only up to the rounding of {@code other - this}, which
     * shows when this component is much larger in magnitude than the other one (1e8 towards 1 ends
     * at 0).
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param other the storage holding the matrix to interpolate towards
     * @param otherOffset the element index in {@code other} at which the matrix starts
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @return {@code dest}
     */
    public static float[] lerp(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            for (int _i = 0; _i < 9; _i++) {
                float _eself = src[srcOffset + _i];
                dest[destOffset + _i] = java.lang.Math.fma(t, other[otherOffset + _i] - _eself, _eself);
            }
            return dest;
        } else {
            for (int _i = 0; _i < 9; _i++) {
                float _eself = src[srcOffset + _i];
                dest[destOffset + _i] = t * (other[otherOffset + _i] - _eself) + _eself;
            }
            return dest;
        }
    }

    /** {@link #lerp(float[], int, float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer lerp(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer other, int otherOffset, float t) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.lerp_unsafe(dest, destOffset, src, srcOffset, other, otherOffset, t);
        return Float3x3OpsKernelsTypedBuffer.lerp_api(dest, destOffset, src, srcOffset, other, otherOffset, t);
    }

    /** {@link #lerp(float[], int, float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer lerp(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, float t) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.lerp_unsafe(dest, destOffset, src, srcOffset, other, otherOffset, t);
        return Float3x3OpsKernelsByteBuffer.lerp_api(dest, destOffset, src, srcOffset, other, otherOffset, t);
    }

    /** {@link #lerp(float[], int, float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long lerp(long dest, long src, long other, float t) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.lerp_unsafe(dest, src, other, t);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Multiply this matrix by {@code right} and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the other
     * operand. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param right the storage holding the right operand
     * @param rightOffset the element index in {@code right} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] mul(float[] dest, int destOffset, float[] src, int srcOffset, float[] right, int rightOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mul_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            float _eright0 = right[rightOffset + _lo];
            float _eright1 = right[rightOffset + _lo + 1];
            float _eright2 = right[rightOffset + _lo + 2];
            dest[destOffset + _lo] = java.lang.Math.fma(_eright2, _self02, java.lang.Math.fma(_eright0, _self00, _eright1 * _self01));
            dest[destOffset + _lo + 1] = java.lang.Math.fma(_eright2, _self12, java.lang.Math.fma(_eright0, _self10, _eright1 * _self11));
            dest[destOffset + _lo + 2] = java.lang.Math.fma(_eright2, _self22, java.lang.Math.fma(_eright0, _self20, _eright1 * _self21));
        }
        return dest;
    }

    /** {@code mul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] mul_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] right, int rightOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            float _eright0 = right[rightOffset + _lo];
            float _eright1 = right[rightOffset + _lo + 1];
            float _eright2 = right[rightOffset + _lo + 2];
            dest[destOffset + _lo] = _eright2 * _self02 + (_eright0 * _self00 + _eright1 * _self01);
            dest[destOffset + _lo + 1] = _eright2 * _self12 + (_eright0 * _self10 + _eright1 * _self11);
            dest[destOffset + _lo + 2] = _eright2 * _self22 + (_eright0 * _self20 + _eright1 * _self21);
        }
        return dest;
    }

    /** {@link #mul(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer mul(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer right, int rightOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && right.isDirect() && right.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.mul_unsafe(dest, destOffset, src, srcOffset, right, rightOffset);
        return Float3x3OpsKernelsTypedBuffer.mul_api(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    /** {@link #mul(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer mul(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer right, int rightOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && right.isDirect() && right.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.mul_unsafe(dest, destOffset, src, srcOffset, right, rightOffset);
        return Float3x3OpsKernelsByteBuffer.mul_api(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    /** {@link #mul(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long mul(long dest, long src, long right) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.mul_unsafe(dest, src, right);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Multiply this matrix by {@code right} and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the other
     * operand. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * Fill missing entries of the other matrix from the identity matrix, multiply, then keep the
     * rows and columns that fit the result.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param right the storage holding the right operand
     * @param rightOffset the element index in {@code right} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] mulMat2x2(float[] dest, int destOffset, float[] src, int srcOffset, float[] right, int rightOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mulMat2x2_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _right00 = right[rightOffset];
        float _right10 = right[rightOffset + 1];
        float _right01 = right[rightOffset + 2];
        float _right11 = right[rightOffset + 3];
        dest[destOffset] = java.lang.Math.fma(_right00, _self00, _right10 * _self01);
        dest[destOffset + 1] = java.lang.Math.fma(_right00, _self10, _right10 * _self11);
        dest[destOffset + 2] = java.lang.Math.fma(_right00, _self20, _right10 * _self21);
        dest[destOffset + 3] = java.lang.Math.fma(_right01, _self00, _right11 * _self01);
        dest[destOffset + 4] = java.lang.Math.fma(_right01, _self10, _right11 * _self11);
        dest[destOffset + 5] = java.lang.Math.fma(_right01, _self20, _right11 * _self21);
        dest[destOffset + 6] = _self02;
        dest[destOffset + 7] = _self12;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@code mulMat2x2} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] mulMat2x2_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] right, int rightOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _right00 = right[rightOffset];
        float _right10 = right[rightOffset + 1];
        float _right01 = right[rightOffset + 2];
        float _right11 = right[rightOffset + 3];
        dest[destOffset] = _right00 * _self00 + _right10 * _self01;
        dest[destOffset + 1] = _right00 * _self10 + _right10 * _self11;
        dest[destOffset + 2] = _right00 * _self20 + _right10 * _self21;
        dest[destOffset + 3] = _right01 * _self00 + _right11 * _self01;
        dest[destOffset + 4] = _right01 * _self10 + _right11 * _self11;
        dest[destOffset + 5] = _right01 * _self20 + _right11 * _self21;
        dest[destOffset + 6] = _self02;
        dest[destOffset + 7] = _self12;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@link #mulMat2x2(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer mulMat2x2(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer right, int rightOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && right.isDirect() && right.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.mulMat2x2_unsafe(dest, destOffset, src, srcOffset, right, rightOffset);
        return Float3x3OpsKernelsTypedBuffer.mulMat2x2_api(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    /** {@link #mulMat2x2(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer mulMat2x2(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer right, int rightOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && right.isDirect() && right.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.mulMat2x2_unsafe(dest, destOffset, src, srcOffset, right, rightOffset);
        return Float3x3OpsKernelsByteBuffer.mulMat2x2_api(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    /** {@link #mulMat2x2(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long mulMat2x2(long dest, long src, long right) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.mulMat2x2_unsafe(dest, src, right);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Multiply this matrix by {@code right} and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the other
     * operand. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * Fill missing entries of the other matrix from the identity matrix, multiply, then keep the
     * rows and columns that fit the result.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param right the storage holding the right operand
     * @param rightOffset the element index in {@code right} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] mulMat2x3(float[] dest, int destOffset, float[] src, int srcOffset, float[] right, int rightOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mulMat2x3_mulAdd(dest, destOffset, src, srcOffset, right, rightOffset);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _right00 = right[rightOffset];
        float _right10 = right[rightOffset + 1];
        float _right01 = right[rightOffset + 2];
        float _right11 = right[rightOffset + 3];
        float _right02 = right[rightOffset + 4];
        float _right12 = right[rightOffset + 5];
        dest[destOffset] = java.lang.Math.fma(_right00, _self00, _right10 * _self01);
        dest[destOffset + 1] = java.lang.Math.fma(_right00, _self10, _right10 * _self11);
        dest[destOffset + 2] = java.lang.Math.fma(_right00, _self20, _right10 * _self21);
        dest[destOffset + 3] = java.lang.Math.fma(_right01, _self00, _right11 * _self01);
        dest[destOffset + 4] = java.lang.Math.fma(_right01, _self10, _right11 * _self11);
        dest[destOffset + 5] = java.lang.Math.fma(_right01, _self20, _right11 * _self21);
        dest[destOffset + 6] = java.lang.Math.fma(_right02, _self00, java.lang.Math.fma(_right12, _self01, _self02));
        dest[destOffset + 7] = java.lang.Math.fma(_right02, _self10, java.lang.Math.fma(_right12, _self11, _self12));
        dest[destOffset + 8] = java.lang.Math.fma(_right02, _self20, java.lang.Math.fma(_right12, _self21, _self22));
        return dest;
    }

    /** {@code mulMat2x3} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] mulMat2x3_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] right, int rightOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _right00 = right[rightOffset];
        float _right10 = right[rightOffset + 1];
        float _right01 = right[rightOffset + 2];
        float _right11 = right[rightOffset + 3];
        float _right02 = right[rightOffset + 4];
        float _right12 = right[rightOffset + 5];
        dest[destOffset] = _right00 * _self00 + _right10 * _self01;
        dest[destOffset + 1] = _right00 * _self10 + _right10 * _self11;
        dest[destOffset + 2] = _right00 * _self20 + _right10 * _self21;
        dest[destOffset + 3] = _right01 * _self00 + _right11 * _self01;
        dest[destOffset + 4] = _right01 * _self10 + _right11 * _self11;
        dest[destOffset + 5] = _right01 * _self20 + _right11 * _self21;
        dest[destOffset + 6] = _right02 * _self00 + (_right12 * _self01 + _self02);
        dest[destOffset + 7] = _right02 * _self10 + (_right12 * _self11 + _self12);
        dest[destOffset + 8] = _right02 * _self20 + (_right12 * _self21 + _self22);
        return dest;
    }

    /** {@link #mulMat2x3(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer mulMat2x3(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer right, int rightOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && right.isDirect() && right.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.mulMat2x3_unsafe(dest, destOffset, src, srcOffset, right, rightOffset);
        return Float3x3OpsKernelsTypedBuffer.mulMat2x3_api(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    /** {@link #mulMat2x3(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer mulMat2x3(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer right, int rightOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && right.isDirect() && right.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.mulMat2x3_unsafe(dest, destOffset, src, srcOffset, right, rightOffset);
        return Float3x3OpsKernelsByteBuffer.mulMat2x3_api(dest, destOffset, src, srcOffset, right, rightOffset);
    }

    /** {@link #mulMat2x3(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long mulMat2x3(long dest, long src, long right) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.mulMat2x3_unsafe(dest, src, right);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Pre-multiply the transformation {@code other} onto this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code T * M}, where {@code M} is this matrix and {@code T} is the given
     * transformation. In {@code T * M * v}, {@code T} acts last.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param other the storage holding the left operand
     * @param otherOffset the element index in {@code other} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] preMul(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMul_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        float _other00 = other[otherOffset];
        float _other10 = other[otherOffset + 1];
        float _other20 = other[otherOffset + 2];
        float _other01 = other[otherOffset + 3];
        float _other11 = other[otherOffset + 4];
        float _other21 = other[otherOffset + 5];
        float _other02 = other[otherOffset + 6];
        float _other12 = other[otherOffset + 7];
        float _other22 = other[otherOffset + 8];
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            float _eself0 = src[srcOffset + _lo];
            float _eself1 = src[srcOffset + _lo + 1];
            float _eself2 = src[srcOffset + _lo + 2];
            dest[destOffset + _lo] = java.lang.Math.fma(_other02, _eself2, java.lang.Math.fma(_other00, _eself0, _other01 * _eself1));
            dest[destOffset + _lo + 1] = java.lang.Math.fma(_other12, _eself2, java.lang.Math.fma(_other10, _eself0, _other11 * _eself1));
            dest[destOffset + _lo + 2] = java.lang.Math.fma(_other22, _eself2, java.lang.Math.fma(_other20, _eself0, _other21 * _eself1));
        }
        return dest;
    }

    /** {@code preMul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] preMul_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        float _other00 = other[otherOffset];
        float _other10 = other[otherOffset + 1];
        float _other20 = other[otherOffset + 2];
        float _other01 = other[otherOffset + 3];
        float _other11 = other[otherOffset + 4];
        float _other21 = other[otherOffset + 5];
        float _other02 = other[otherOffset + 6];
        float _other12 = other[otherOffset + 7];
        float _other22 = other[otherOffset + 8];
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            float _eself0 = src[srcOffset + _lo];
            float _eself1 = src[srcOffset + _lo + 1];
            float _eself2 = src[srcOffset + _lo + 2];
            dest[destOffset + _lo] = _other02 * _eself2 + (_other00 * _eself0 + _other01 * _eself1);
            dest[destOffset + _lo + 1] = _other12 * _eself2 + (_other10 * _eself0 + _other11 * _eself1);
            dest[destOffset + _lo + 2] = _other22 * _eself2 + (_other20 * _eself0 + _other21 * _eself1);
        }
        return dest;
    }

    /** {@link #preMul(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preMul(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer other, int otherOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preMul_unsafe(dest, destOffset, src, srcOffset, other, otherOffset);
        return Float3x3OpsKernelsTypedBuffer.preMul_api(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@link #preMul(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preMul(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preMul_unsafe(dest, destOffset, src, srcOffset, other, otherOffset);
        return Float3x3OpsKernelsByteBuffer.preMul_api(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@link #preMul(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preMul(long dest, long src, long other) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.preMul_unsafe(dest, src, other);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Multiply this matrix on the left by {@code other} and store the result in {@code dest}.
     * <p>
     * The result is {@code R * M}, where {@code M} is this matrix and {@code R} is the other
     * operand. In {@code R * M * v}, {@code R} acts last.
     * <p>
     * Fill missing entries of the other matrix from the identity matrix, multiply, then keep the
     * rows and columns that fit the result.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param other the storage holding the left operand
     * @param otherOffset the element index in {@code other} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] preMulMat2x2(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _other00 = other[otherOffset];
            float _other10 = other[otherOffset + 1];
            float _other01 = other[otherOffset + 2];
            float _other11 = other[otherOffset + 3];
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 3;
                float _eself0 = src[srcOffset + _lo];
                float _eself1 = src[srcOffset + _lo + 1];
                float _eself2 = src[srcOffset + _lo + 2];
                dest[destOffset + _lo] = java.lang.Math.fma(_other00, _eself0, _other01 * _eself1);
                dest[destOffset + _lo + 1] = java.lang.Math.fma(_other10, _eself0, _other11 * _eself1);
                dest[destOffset + _lo + 2] = _eself2;
            }
            return dest;
        } else {
            float _other00 = other[otherOffset];
            float _other10 = other[otherOffset + 1];
            float _other01 = other[otherOffset + 2];
            float _other11 = other[otherOffset + 3];
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 3;
                float _eself0 = src[srcOffset + _lo];
                float _eself1 = src[srcOffset + _lo + 1];
                float _eself2 = src[srcOffset + _lo + 2];
                dest[destOffset + _lo] = _other00 * _eself0 + _other01 * _eself1;
                dest[destOffset + _lo + 1] = _other10 * _eself0 + _other11 * _eself1;
                dest[destOffset + _lo + 2] = _eself2;
            }
            return dest;
        }
    }

    /** {@link #preMulMat2x2(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preMulMat2x2(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer other, int otherOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preMulMat2x2_unsafe(dest, destOffset, src, srcOffset, other, otherOffset);
        return Float3x3OpsKernelsTypedBuffer.preMulMat2x2_api(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@link #preMulMat2x2(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preMulMat2x2(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preMulMat2x2_unsafe(dest, destOffset, src, srcOffset, other, otherOffset);
        return Float3x3OpsKernelsByteBuffer.preMulMat2x2_api(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@link #preMulMat2x2(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preMulMat2x2(long dest, long src, long other) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.preMulMat2x2_unsafe(dest, src, other);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Multiply this matrix on the left by {@code other} and store the result in {@code dest}.
     * <p>
     * The result is {@code R * M}, where {@code M} is this matrix and {@code R} is the other
     * operand. In {@code R * M * v}, {@code R} acts last.
     * <p>
     * Fill missing entries of the other matrix from the identity matrix, multiply, then keep the
     * rows and columns that fit the result.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param other the storage holding the left operand
     * @param otherOffset the element index in {@code other} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] preMulMat2x3(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMulMat2x3_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset);
        float _other00 = other[otherOffset];
        float _other10 = other[otherOffset + 1];
        float _other01 = other[otherOffset + 2];
        float _other11 = other[otherOffset + 3];
        float _other02 = other[otherOffset + 4];
        float _other12 = other[otherOffset + 5];
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            float _eself0 = src[srcOffset + _lo];
            float _eself1 = src[srcOffset + _lo + 1];
            float _eself2 = src[srcOffset + _lo + 2];
            dest[destOffset + _lo] = java.lang.Math.fma(_other02, _eself2, java.lang.Math.fma(_other00, _eself0, _other01 * _eself1));
            dest[destOffset + _lo + 1] = java.lang.Math.fma(_other12, _eself2, java.lang.Math.fma(_other10, _eself0, _other11 * _eself1));
            dest[destOffset + _lo + 2] = _eself2;
        }
        return dest;
    }

    /** {@code preMulMat2x3} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] preMulMat2x3_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset) {
        float _other00 = other[otherOffset];
        float _other10 = other[otherOffset + 1];
        float _other01 = other[otherOffset + 2];
        float _other11 = other[otherOffset + 3];
        float _other02 = other[otherOffset + 4];
        float _other12 = other[otherOffset + 5];
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            float _eself0 = src[srcOffset + _lo];
            float _eself1 = src[srcOffset + _lo + 1];
            float _eself2 = src[srcOffset + _lo + 2];
            dest[destOffset + _lo] = _other02 * _eself2 + (_other00 * _eself0 + _other01 * _eself1);
            dest[destOffset + _lo + 1] = _other12 * _eself2 + (_other10 * _eself0 + _other11 * _eself1);
            dest[destOffset + _lo + 2] = _eself2;
        }
        return dest;
    }

    /** {@link #preMulMat2x3(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preMulMat2x3(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer other, int otherOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preMulMat2x3_unsafe(dest, destOffset, src, srcOffset, other, otherOffset);
        return Float3x3OpsKernelsTypedBuffer.preMulMat2x3_api(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@link #preMulMat2x3(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preMulMat2x3(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preMulMat2x3_unsafe(dest, destOffset, src, srcOffset, other, otherOffset);
        return Float3x3OpsKernelsByteBuffer.preMulMat2x3_api(dest, destOffset, src, srcOffset, other, otherOffset);
    }

    /** {@link #preMulMat2x3(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preMulMat2x3(long dest, long src, long other) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.preMulMat2x3_unsafe(dest, src, other);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Add {@code other} scaled by {@code weight} to this matrix and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param other the storage holding the matrix to scale and add
     * @param otherOffset the element index in {@code other} at which the matrix starts
     * @param weight the factor to scale {@code other} by before adding
     * @return {@code dest}
     */
    public static float[] addScaled(float[] dest, int destOffset, float[] src, int srcOffset, float[] other, int otherOffset, float weight) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            for (int _i = 0; _i < 9; _i++) {
                dest[destOffset + _i] = java.lang.Math.fma(weight, other[otherOffset + _i], src[srcOffset + _i]);
            }
            return dest;
        } else {
            for (int _i = 0; _i < 9; _i++) {
                dest[destOffset + _i] = weight * other[otherOffset + _i] + src[srcOffset + _i];
            }
            return dest;
        }
    }

    /** {@link #addScaled(float[], int, float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer addScaled(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer other, int otherOffset, float weight) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.addScaled_unsafe(dest, destOffset, src, srcOffset, other, otherOffset, weight);
        return Float3x3OpsKernelsTypedBuffer.addScaled_api(dest, destOffset, src, srcOffset, other, otherOffset, weight);
    }

    /** {@link #addScaled(float[], int, float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer addScaled(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer other, int otherOffset, float weight) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && other.isDirect() && other.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.addScaled_unsafe(dest, destOffset, src, srcOffset, other, otherOffset, weight);
        return Float3x3OpsKernelsByteBuffer.addScaled_api(dest, destOffset, src, srcOffset, other, otherOffset, weight);
    }

    /** {@link #addScaled(float[], int, float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long addScaled(long dest, long src, long other, float weight) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.addScaled_unsafe(dest, src, other, weight);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to the outer product of ({@code colX}, {@code colY}, {@code colZ}) and
     * ({@code rowX}, {@code rowY}, {@code rowZ}).
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param colX the {@code x} component of the vector {@code (colX, colY, colZ)}
     * @param colY the {@code y} component of the vector {@code (colX, colY, colZ)}
     * @param colZ the {@code z} component of the vector {@code (colX, colY, colZ)}
     * @param rowX the {@code x} component of the vector {@code (rowX, rowY, rowZ)}
     * @param rowY the {@code y} component of the vector {@code (rowX, rowY, rowZ)}
     * @param rowZ the {@code z} component of the vector {@code (rowX, rowY, rowZ)}
     * @return {@code dest}
     */
    public static float[] makeOuterProduct(float[] dest, int destOffset, float colX, float colY, float colZ, float rowX, float rowY, float rowZ) {
        dest[destOffset] = colX * rowX;
        dest[destOffset + 1] = colY * rowX;
        dest[destOffset + 2] = colZ * rowX;
        dest[destOffset + 3] = colX * rowY;
        dest[destOffset + 4] = colY * rowY;
        dest[destOffset + 5] = colZ * rowY;
        dest[destOffset + 6] = colX * rowZ;
        dest[destOffset + 7] = colY * rowZ;
        dest[destOffset + 8] = colZ * rowZ;
        return dest;
    }

    /** {@link #makeOuterProduct(float[], int, float, float, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeOuterProduct(java.nio.FloatBuffer dest, int destOffset, float colX, float colY, float colZ, float rowX, float rowY, float rowZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeOuterProduct_unsafe(dest, destOffset, colX, colY, colZ, rowX, rowY, rowZ);
        return Float3x3OpsKernelsTypedBuffer.makeOuterProduct_api(dest, destOffset, colX, colY, colZ, rowX, rowY, rowZ);
    }

    /** {@link #makeOuterProduct(float[], int, float, float, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeOuterProduct(java.nio.ByteBuffer dest, int destOffset, float colX, float colY, float colZ, float rowX, float rowY, float rowZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeOuterProduct_unsafe(dest, destOffset, colX, colY, colZ, rowX, rowY, rowZ);
        return Float3x3OpsKernelsByteBuffer.makeOuterProduct_api(dest, destOffset, colX, colY, colZ, rowX, rowY, rowZ);
    }

    /** {@link #makeOuterProduct(float[], int, float, float, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeOuterProduct(long dest, float colX, float colY, float colZ, float rowX, float rowY, float rowZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeOuterProduct_unsafe(dest, colX, colY, colZ, rowX, rowY, rowZ);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to the outer product of {@code col} and {@code row}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param col the storage holding the column vector (left operand)
     * @param colOffset the element index in {@code col} at which the vector starts
     * @param row the storage holding the row vector (right operand)
     * @param rowOffset the element index in {@code row} at which the vector starts
     * @return {@code dest}
     */
    public static float[] makeOuterProduct(float[] dest, int destOffset, float[] col, int colOffset, float[] row, int rowOffset) {
        float _colx = col[colOffset];
        float _coly = col[colOffset + 1];
        float _colz = col[colOffset + 2];
        float _rowx = row[rowOffset];
        float _rowy = row[rowOffset + 1];
        float _rowz = row[rowOffset + 2];
        dest[destOffset] = _colx * _rowx;
        dest[destOffset + 1] = _coly * _rowx;
        dest[destOffset + 2] = _colz * _rowx;
        dest[destOffset + 3] = _colx * _rowy;
        dest[destOffset + 4] = _coly * _rowy;
        dest[destOffset + 5] = _colz * _rowy;
        dest[destOffset + 6] = _colx * _rowz;
        dest[destOffset + 7] = _coly * _rowz;
        dest[destOffset + 8] = _colz * _rowz;
        return dest;
    }

    /** {@link #makeOuterProduct(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeOuterProduct(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer col, int colOffset, java.nio.FloatBuffer row, int rowOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && col.isDirect() && col.order() == java.nio.ByteOrder.nativeOrder() && row.isDirect() && row.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeOuterProduct_unsafe(dest, destOffset, col, colOffset, row, rowOffset);
        return Float3x3OpsKernelsTypedBuffer.makeOuterProduct_api(dest, destOffset, col, colOffset, row, rowOffset);
    }

    /** {@link #makeOuterProduct(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeOuterProduct(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer col, int colOffset, java.nio.ByteBuffer row, int rowOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && col.isDirect() && col.order() == java.nio.ByteOrder.nativeOrder() && row.isDirect() && row.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeOuterProduct_unsafe(dest, destOffset, col, colOffset, row, rowOffset);
        return Float3x3OpsKernelsByteBuffer.makeOuterProduct_api(dest, destOffset, col, colOffset, row, rowOffset);
    }

    /** {@link #makeOuterProduct(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeOuterProduct(long dest, long col, long row) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeOuterProduct_unsafe(dest, col, row);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * L}, where {@code M} is this matrix and {@code L} is the "look
     * along". In {@code M * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within an angle of about
     * 32 units in the last place of 1) or zero, or a zero view direction - gives the look-along
     * factor zero rows for the axes it leaves undetermined.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @param handedness the handedness of the coordinate system to map into
     * @return {@code dest}
     */
    public static float[] lookAlong(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsArray.lookAlong_lh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
            default: return Float3x3OpsKernelsArray.lookAlong_rh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        }
    }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * L}, where {@code M} is this matrix and {@code L} is the "look
     * along". In {@code M * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within an angle of about
     * 32 units in the last place of 1) or zero, or a zero view direction - gives the look-along
     * factor zero rows for the axes it leaves undetermined.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @return {@code dest}
     */
    public static float[] lookAlong(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsArray.lookAlong_lh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
            default: return Float3x3OpsKernelsArray.lookAlong_rh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float, float, float, float, float, float, Handedness)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer lookAlong(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsTypedBuffer.lookAlong_lh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
            default: return Float3x3OpsKernelsTypedBuffer.lookAlong_rh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float, float, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer lookAlong(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsTypedBuffer.lookAlong_lh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
            default: return Float3x3OpsKernelsTypedBuffer.lookAlong_rh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float, float, float, float, float, float, Handedness)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer lookAlong(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsByteBuffer.lookAlong_lh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
            default: return Float3x3OpsKernelsByteBuffer.lookAlong_rh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float, float, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer lookAlong(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsByteBuffer.lookAlong_lh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
            default: return Float3x3OpsKernelsByteBuffer.lookAlong_rh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float, float, float, float, float, float, Handedness)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long lookAlong(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsAddress.lookAlong_lh(dest, src, dirX, dirY, dirZ, upX, upY, upZ);
            default: return Float3x3OpsKernelsAddress.lookAlong_rh(dest, src, dirX, dirY, dirZ, upX, upY, upZ);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float, float, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long lookAlong(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsAddress.lookAlong_lh(dest, src, dirX, dirY, dirZ, upX, upY, upZ);
            default: return Float3x3OpsKernelsAddress.lookAlong_rh(dest, src, dirX, dirY, dirZ, upX, upY, upZ);
        }
    }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this matrix and store the
     * result in {@code dest}.
     * <p>
     * The result is {@code M * L}, where {@code M} is this matrix and {@code L} is the "look
     * along". In {@code M * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within an angle of about
     * 32 units in the last place of 1) or zero, or a zero view direction - gives the look-along
     * factor zero rows for the axes it leaves undetermined.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param dir the storage holding the direction to look along, i.e. the direction mapped to
     *        {@code -z} (right-handed) or {@code +z} (left-handed)
     * @param dirOffset the element index in {@code dir} at which the vector starts
     * @param up the storage holding the direction of "up"
     * @param upOffset the element index in {@code up} at which the vector starts
     * @param handedness the handedness of the coordinate system to map into
     * @return {@code dest}
     */
    public static float[] lookAlong(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsArray.lookAlong_lh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
            default: return Float3x3OpsKernelsArray.lookAlong_rh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        }
    }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this matrix and store the
     * result in {@code dest}.
     * <p>
     * The result is {@code M * L}, where {@code M} is this matrix and {@code L} is the "look
     * along". In {@code M * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within an angle of about
     * 32 units in the last place of 1) or zero, or a zero view direction - gives the look-along
     * factor zero rows for the axes it leaves undetermined.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param dir the storage holding the direction to look along, i.e. the direction mapped to
     *        {@code -z} (right-handed) or {@code +z} (left-handed)
     * @param dirOffset the element index in {@code dir} at which the vector starts
     * @param up the storage holding the direction of "up"
     * @param upOffset the element index in {@code up} at which the vector starts
     * @return {@code dest}
     */
    public static float[] lookAlong(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsArray.lookAlong_lh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
            default: return Float3x3OpsKernelsArray.lookAlong_rh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float[], int, float[], int, Handedness)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer lookAlong(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer dir, int dirOffset, java.nio.FloatBuffer up, int upOffset, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsTypedBuffer.lookAlong_lh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
            default: return Float3x3OpsKernelsTypedBuffer.lookAlong_rh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer lookAlong(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer dir, int dirOffset, java.nio.FloatBuffer up, int upOffset) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsTypedBuffer.lookAlong_lh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
            default: return Float3x3OpsKernelsTypedBuffer.lookAlong_rh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float[], int, float[], int, Handedness)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer lookAlong(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsByteBuffer.lookAlong_lh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
            default: return Float3x3OpsKernelsByteBuffer.lookAlong_rh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer lookAlong(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsByteBuffer.lookAlong_lh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
            default: return Float3x3OpsKernelsByteBuffer.lookAlong_rh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float[], int, float[], int, Handedness)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long lookAlong(long dest, long src, long dir, long up, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsAddress.lookAlong_lh(dest, src, dir, up);
            default: return Float3x3OpsKernelsAddress.lookAlong_rh(dest, src, dir, up);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long lookAlong(long dest, long src, long dir, long up) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsAddress.lookAlong_lh(dest, src, dir, up);
            default: return Float3x3OpsKernelsAddress.lookAlong_rh(dest, src, dir, up);
        }
    }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * L}, where {@code M} is this matrix and {@code L} is the "look
     * along". In {@code M * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within the angle whose
     * squared sine is {@code epsilon}) or zero, or a zero view direction - gives the look-along
     * factor zero rows for the axes it leaves undetermined.
     * <p>
     * Valid input: {@code epsilon} must not be negative; the elements accessed must lie within the
     * given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (the kernel then writes zero rows for the axes it cannot
     *        determine); the overload without it uses {@code 2^-36}
     * @param handedness the handedness of the coordinate system to map into
     * @return {@code dest}
     */
    public static float[] lookAlong(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsArray.lookAlong_lh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            default: return Float3x3OpsKernelsArray.lookAlong_rh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        }
    }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * L}, where {@code M} is this matrix and {@code L} is the "look
     * along". In {@code M * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within the angle whose
     * squared sine is {@code epsilon}) or zero, or a zero view direction - gives the look-along
     * factor zero rows for the axes it leaves undetermined.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: {@code epsilon} must not be negative; the elements accessed must lie within the
     * given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (the kernel then writes zero rows for the axes it cannot
     *        determine); the overload without it uses {@code 2^-36}
     * @return {@code dest}
     */
    public static float[] lookAlong(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsArray.lookAlong_lh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            default: return Float3x3OpsKernelsArray.lookAlong_rh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float, float, float, float, float, float, float, Handedness)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer lookAlong(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsTypedBuffer.lookAlong_lh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            default: return Float3x3OpsKernelsTypedBuffer.lookAlong_rh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float, float, float, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer lookAlong(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsTypedBuffer.lookAlong_lh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            default: return Float3x3OpsKernelsTypedBuffer.lookAlong_rh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float, float, float, float, float, float, float, Handedness)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer lookAlong(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsByteBuffer.lookAlong_lh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            default: return Float3x3OpsKernelsByteBuffer.lookAlong_rh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float, float, float, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer lookAlong(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsByteBuffer.lookAlong_lh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            default: return Float3x3OpsKernelsByteBuffer.lookAlong_rh(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float, float, float, float, float, float, float, Handedness)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long lookAlong(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsAddress.lookAlong_lh(dest, src, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            default: return Float3x3OpsKernelsAddress.lookAlong_rh(dest, src, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float, float, float, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long lookAlong(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsAddress.lookAlong_lh(dest, src, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            default: return Float3x3OpsKernelsAddress.lookAlong_rh(dest, src, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        }
    }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this matrix and store the
     * result in {@code dest}.
     * <p>
     * The result is {@code M * L}, where {@code M} is this matrix and {@code L} is the "look
     * along". In {@code M * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within the angle whose
     * squared sine is {@code epsilon}) or zero, or a zero view direction - gives the look-along
     * factor zero rows for the axes it leaves undetermined.
     * <p>
     * Valid input: {@code epsilon} must not be negative; the elements accessed must lie within the
     * given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param dir the storage holding the direction to look along, i.e. the direction mapped to
     *        {@code -z} (right-handed) or {@code +z} (left-handed)
     * @param dirOffset the element index in {@code dir} at which the vector starts
     * @param up the storage holding the direction of "up"
     * @param upOffset the element index in {@code up} at which the vector starts
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (the kernel then writes zero rows for the axes it cannot
     *        determine); the overload without it uses {@code 2^-36}
     * @param handedness the handedness of the coordinate system to map into
     * @return {@code dest}
     */
    public static float[] lookAlong(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsArray.lookAlong_lh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
            default: return Float3x3OpsKernelsArray.lookAlong_rh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        }
    }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this matrix and store the
     * result in {@code dest}.
     * <p>
     * The result is {@code M * L}, where {@code M} is this matrix and {@code L} is the "look
     * along". In {@code M * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within the angle whose
     * squared sine is {@code epsilon}) or zero, or a zero view direction - gives the look-along
     * factor zero rows for the axes it leaves undetermined.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: {@code epsilon} must not be negative; the elements accessed must lie within the
     * given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param dir the storage holding the direction to look along, i.e. the direction mapped to
     *        {@code -z} (right-handed) or {@code +z} (left-handed)
     * @param dirOffset the element index in {@code dir} at which the vector starts
     * @param up the storage holding the direction of "up"
     * @param upOffset the element index in {@code up} at which the vector starts
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (the kernel then writes zero rows for the axes it cannot
     *        determine); the overload without it uses {@code 2^-36}
     * @return {@code dest}
     */
    public static float[] lookAlong(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsArray.lookAlong_lh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
            default: return Float3x3OpsKernelsArray.lookAlong_rh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float[], int, float[], int, float, Handedness)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer lookAlong(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer dir, int dirOffset, java.nio.FloatBuffer up, int upOffset, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsTypedBuffer.lookAlong_lh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
            default: return Float3x3OpsKernelsTypedBuffer.lookAlong_rh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer lookAlong(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer dir, int dirOffset, java.nio.FloatBuffer up, int upOffset, float epsilon) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsTypedBuffer.lookAlong_lh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
            default: return Float3x3OpsKernelsTypedBuffer.lookAlong_rh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float[], int, float[], int, float, Handedness)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer lookAlong(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsByteBuffer.lookAlong_lh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
            default: return Float3x3OpsKernelsByteBuffer.lookAlong_rh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer lookAlong(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, float epsilon) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsByteBuffer.lookAlong_lh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
            default: return Float3x3OpsKernelsByteBuffer.lookAlong_rh(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float[], int, float[], int, float, Handedness)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long lookAlong(long dest, long src, long dir, long up, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsAddress.lookAlong_lh(dest, src, dir, up, epsilon);
            default: return Float3x3OpsKernelsAddress.lookAlong_rh(dest, src, dir, up, epsilon);
        }
    }

    /** {@link #lookAlong(float[], int, float[], int, float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long lookAlong(long dest, long src, long dir, long up, float epsilon) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsAddress.lookAlong_lh(dest, src, dir, up, epsilon);
            default: return Float3x3OpsKernelsAddress.lookAlong_rh(dest, src, dir, up, epsilon);
        }
    }

    /**
     * Set this matrix to the rotation part of the unit dual quaternion ({@code dqRX}, {@code dqRY},
     * {@code dqRZ}, {@code dqRW}, {@code dqDX}, {@code dqDY}, {@code dqDZ}, {@code dqDW}) (the
     * encoded translation is dropped).
     * <p>
     * Valid input: {@code (dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW)} must be a unit dual
     * quaternion; the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param dqRX the {@code rX} component of the dual quaternion
     *        {@code (dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW)}
     * @param dqRY the {@code rY} component of the dual quaternion
     *        {@code (dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW)}
     * @param dqRZ the {@code rZ} component of the dual quaternion
     *        {@code (dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW)}
     * @param dqRW the {@code rW} component of the dual quaternion
     *        {@code (dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW)}
     * @param dqDX the {@code dX} component of the dual quaternion
     *        {@code (dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW)}
     * @param dqDY the {@code dY} component of the dual quaternion
     *        {@code (dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW)}
     * @param dqDZ the {@code dZ} component of the dual quaternion
     *        {@code (dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW)}
     * @param dqDW the {@code dW} component of the dual quaternion
     *        {@code (dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW)}
     * @return {@code dest}
     */
    public static float[] makeFromDualQuat(float[] dest, int destOffset, float dqRX, float dqRY, float dqRZ, float dqRW, float dqDX, float dqDY, float dqDZ, float dqDW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeFromRigid_mulAdd(dest, destOffset, dqRX, dqRY, dqRZ, dqRW);
        float _t0 = -dqRY;
        float _t2 = -dqRX;
        float _t3 = dqRY + dqRY;
        float _t4 = dqRZ + dqRZ;
        float _t5 = dqRX + dqRX;
        float _t6 = dqRW * _t4;
        float _t7 = dqRW * _t3;
        float _t8 = dqRW * _t5;
        float _t9 = java.lang.Math.fma(-dqRZ, _t4, 1.0f);
        dest[destOffset] = java.lang.Math.fma(_t0, _t3, _t9);
        dest[destOffset + 1] = java.lang.Math.fma(dqRY, _t5, _t6);
        dest[destOffset + 2] = java.lang.Math.fma(dqRZ, _t5, -_t7);
        dest[destOffset + 3] = java.lang.Math.fma(dqRY, _t5, -_t6);
        dest[destOffset + 4] = java.lang.Math.fma(_t2, _t5, _t9);
        dest[destOffset + 5] = java.lang.Math.fma(dqRZ, _t3, _t8);
        dest[destOffset + 6] = java.lang.Math.fma(dqRZ, _t5, _t7);
        dest[destOffset + 7] = java.lang.Math.fma(dqRZ, _t3, -_t8);
        dest[destOffset + 8] = java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0f));
        return dest;
    }

    /** {@link #makeFromDualQuat(float[], int, float, float, float, float, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeFromDualQuat(java.nio.FloatBuffer dest, int destOffset, float dqRX, float dqRY, float dqRZ, float dqRW, float dqDX, float dqDY, float dqDZ, float dqDW) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeFromDualQuat_unsafe(dest, destOffset, dqRX, dqRY, dqRZ, dqRW);
        return Float3x3OpsKernelsTypedBuffer.makeFromDualQuat_api(dest, destOffset, dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW);
    }

    /** {@link #makeFromDualQuat(float[], int, float, float, float, float, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeFromDualQuat(java.nio.ByteBuffer dest, int destOffset, float dqRX, float dqRY, float dqRZ, float dqRW, float dqDX, float dqDY, float dqDZ, float dqDW) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeFromDualQuat_unsafe(dest, destOffset, dqRX, dqRY, dqRZ, dqRW);
        return Float3x3OpsKernelsByteBuffer.makeFromDualQuat_api(dest, destOffset, dqRX, dqRY, dqRZ, dqRW);
    }

    /** {@link #makeFromDualQuat(float[], int, float, float, float, float, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeFromDualQuat(long dest, float dqRX, float dqRY, float dqRZ, float dqRW, float dqDX, float dqDY, float dqDZ, float dqDW) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeFromDualQuat_unsafe(dest, dqRX, dqRY, dqRZ, dqRW);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to the 2D orthographic projection that maps the rectangle
     * {@code [left, right] x [bottom, top]} onto {@code [-1, +1] x [-1, +1]}.
     * <p>
     * Valid input: {@code left} and {@code right} must differ; {@code bottom} and {@code top} must
     * differ; the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param left the x coordinate of the left edge of the view rectangle
     * @param right the x coordinate of the right edge of the view rectangle
     * @param bottom the y coordinate of the bottom edge of the view rectangle
     * @param top the y coordinate of the top edge of the view rectangle
     * @return {@code dest}
     */
    public static float[] makeOrtho(float[] dest, int destOffset, float left, float right, float bottom, float top) {
        float _t0_inv = 1.0f / (right - left);
        float _t1_inv = 1.0f / (top - bottom);
        dest[destOffset] = _t0_inv + _t0_inv;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = _t1_inv + _t1_inv;
        dest[destOffset + 5] = 0.0f;
        dest[destOffset + 6] = -(left + right) * _t0_inv;
        dest[destOffset + 7] = -(bottom + top) * _t1_inv;
        dest[destOffset + 8] = 1.0f;
        return dest;
    }

    /** {@link #makeOrtho(float[], int, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeOrtho(java.nio.FloatBuffer dest, int destOffset, float left, float right, float bottom, float top) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeOrtho_unsafe(dest, destOffset, left, right, bottom, top);
        return Float3x3OpsKernelsTypedBuffer.makeOrtho_api(dest, destOffset, left, right, bottom, top);
    }

    /** {@link #makeOrtho(float[], int, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeOrtho(java.nio.ByteBuffer dest, int destOffset, float left, float right, float bottom, float top) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeOrtho_unsafe(dest, destOffset, left, right, bottom, top);
        return Float3x3OpsKernelsByteBuffer.makeOrtho_api(dest, destOffset, left, right, bottom, top);
    }

    /** {@link #makeOrtho(float[], int, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeOrtho(long dest, float left, float right, float bottom, float top) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeOrtho_unsafe(dest, left, right, bottom, top);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a rotation by {@code angle}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param angle the angle in radians
     * @return {@code dest}
     */
    public static float[] makeRotation(float[] dest, int destOffset, float angle) {
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        dest[destOffset] = _t0;
        dest[destOffset + 1] = _t1;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = -_t1;
        dest[destOffset + 4] = _t0;
        dest[destOffset + 5] = 0.0f;
        dest[destOffset + 6] = 0.0f;
        dest[destOffset + 7] = 0.0f;
        dest[destOffset + 8] = 1.0f;
        return dest;
    }

    /** {@link #makeRotation(float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotation(java.nio.FloatBuffer dest, int destOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeRotation_unsafe(dest, destOffset, angle);
        return Float3x3OpsKernelsTypedBuffer.makeRotation_api(dest, destOffset, angle);
    }

    /** {@link #makeRotation(float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotation(java.nio.ByteBuffer dest, int destOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeRotation_unsafe(dest, destOffset, angle);
        return Float3x3OpsKernelsByteBuffer.makeRotation_api(dest, destOffset, angle);
    }

    /** {@link #makeRotation(float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotation(long dest, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeRotation_unsafe(dest, angle);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a rotation of {@code angle} radians about the axis ({@code axisX},
     * {@code axisY}, {@code axisZ}).
     * <p>
     * Valid input: {@code (axisX, axisY, axisZ)} must have unit length; the elements accessed must
     * lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param angle the angle in radians
     * @param axisX the {@code x} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisY the {@code y} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisZ the {@code z} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @return {@code dest}
     */
    public static float[] makeRotationAxis(float[] dest, int destOffset, float angle, float axisX, float axisY, float axisZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationAxis_mulAdd(dest, destOffset, angle, axisX, axisY, axisZ);
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _t7 = axisZ * _t1;
        float _t8 = axisY * _t1;
        float _t9 = axisX * _t1;
        float _t12 = java.lang.Math.fma(-axisX, _t0, axisX);
        float _t13 = java.lang.Math.fma(-axisY, _t0, axisY);
        dest[destOffset] = java.lang.Math.fma(axisX, _t12, _t0);
        dest[destOffset + 1] = java.lang.Math.fma(axisY, _t12, _t7);
        dest[destOffset + 2] = java.lang.Math.fma(axisZ, _t12, -_t8);
        dest[destOffset + 3] = java.lang.Math.fma(axisY, _t12, -_t7);
        dest[destOffset + 4] = java.lang.Math.fma(axisY, _t13, _t0);
        dest[destOffset + 5] = java.lang.Math.fma(axisZ, _t13, _t9);
        dest[destOffset + 6] = java.lang.Math.fma(axisZ, _t12, _t8);
        dest[destOffset + 7] = java.lang.Math.fma(axisZ, _t13, -_t9);
        dest[destOffset + 8] = java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0);
        return dest;
    }

    /** {@code makeRotationAxis} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationAxis_mulAdd(float[] dest, int destOffset, float angle, float axisX, float axisY, float axisZ) {
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _t7 = axisZ * _t1;
        float _t8 = axisY * _t1;
        float _t9 = axisX * _t1;
        float _t12 = axisX * (1 - _t0);
        float _t13 = axisY * (1 - _t0);
        dest[destOffset] = axisX * _t12 + _t0;
        dest[destOffset + 1] = axisY * _t12 + _t7;
        dest[destOffset + 2] = axisZ * _t12 - _t8;
        dest[destOffset + 3] = axisY * _t12 - _t7;
        dest[destOffset + 4] = axisY * _t13 + _t0;
        dest[destOffset + 5] = axisZ * _t13 + _t9;
        dest[destOffset + 6] = axisZ * _t12 + _t8;
        dest[destOffset + 7] = axisZ * _t13 - _t9;
        dest[destOffset + 8] = axisZ * (axisZ * (1 - _t0)) + _t0;
        return dest;
    }

    /** {@link #makeRotationAxis(float[], int, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationAxis(java.nio.FloatBuffer dest, int destOffset, float angle, float axisX, float axisY, float axisZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeRotationAxis_unsafe(dest, destOffset, angle, axisX, axisY, axisZ);
        return Float3x3OpsKernelsTypedBuffer.makeRotationAxis_api(dest, destOffset, angle, axisX, axisY, axisZ);
    }

    /** {@link #makeRotationAxis(float[], int, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationAxis(java.nio.ByteBuffer dest, int destOffset, float angle, float axisX, float axisY, float axisZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeRotationAxis_unsafe(dest, destOffset, angle, axisX, axisY, axisZ);
        return Float3x3OpsKernelsByteBuffer.makeRotationAxis_api(dest, destOffset, angle, axisX, axisY, axisZ);
    }

    /** {@link #makeRotationAxis(float[], int, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationAxis(long dest, float angle, float axisX, float axisY, float axisZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeRotationAxis_unsafe(dest, angle, axisX, axisY, axisZ);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a rotation of {@code angle} radians about the axis {@code axis}.
     * <p>
     * Valid input: {@code axis} must have unit length; the elements accessed must lie within the
     * given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param axis the storage holding the rotation axis
     * @param axisOffset the element index in {@code axis} at which the vector starts
     * @param angle the angle in radians
     * @return {@code dest}
     */
    public static float[] makeRotationAxis(float[] dest, int destOffset, float[] axis, int axisOffset, float angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationAxis_mulAdd(dest, destOffset, axis, axisOffset, angle);
        float _axisx = axis[axisOffset];
        float _axisy = axis[axisOffset + 1];
        float _axisz = axis[axisOffset + 2];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _t7 = _axisz * _t1;
        float _t8 = _axisy * _t1;
        float _t9 = _axisx * _t1;
        float _t12 = java.lang.Math.fma(-_axisx, _t0, _axisx);
        float _t13 = java.lang.Math.fma(-_axisy, _t0, _axisy);
        dest[destOffset] = java.lang.Math.fma(_axisx, _t12, _t0);
        dest[destOffset + 1] = java.lang.Math.fma(_axisy, _t12, _t7);
        dest[destOffset + 2] = java.lang.Math.fma(_axisz, _t12, -_t8);
        dest[destOffset + 3] = java.lang.Math.fma(_axisy, _t12, -_t7);
        dest[destOffset + 4] = java.lang.Math.fma(_axisy, _t13, _t0);
        dest[destOffset + 5] = java.lang.Math.fma(_axisz, _t13, _t9);
        dest[destOffset + 6] = java.lang.Math.fma(_axisz, _t12, _t8);
        dest[destOffset + 7] = java.lang.Math.fma(_axisz, _t13, -_t9);
        dest[destOffset + 8] = java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0);
        return dest;
    }

    /** {@code makeRotationAxis} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationAxis_mulAdd(float[] dest, int destOffset, float[] axis, int axisOffset, float angle) {
        float _axisx = axis[axisOffset];
        float _axisy = axis[axisOffset + 1];
        float _axisz = axis[axisOffset + 2];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _t7 = _axisz * _t1;
        float _t8 = _axisy * _t1;
        float _t9 = _axisx * _t1;
        float _t12 = _axisx * (1 - _t0);
        float _t13 = _axisy * (1 - _t0);
        dest[destOffset] = _axisx * _t12 + _t0;
        dest[destOffset + 1] = _axisy * _t12 + _t7;
        dest[destOffset + 2] = _axisz * _t12 - _t8;
        dest[destOffset + 3] = _axisy * _t12 - _t7;
        dest[destOffset + 4] = _axisy * _t13 + _t0;
        dest[destOffset + 5] = _axisz * _t13 + _t9;
        dest[destOffset + 6] = _axisz * _t12 + _t8;
        dest[destOffset + 7] = _axisz * _t13 - _t9;
        dest[destOffset + 8] = _axisz * (_axisz * (1 - _t0)) + _t0;
        return dest;
    }

    /** {@link #makeRotationAxis(float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationAxis(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer axis, int axisOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && axis.isDirect() && axis.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeRotationAxis_unsafe(dest, destOffset, axis, axisOffset, angle);
        return Float3x3OpsKernelsTypedBuffer.makeRotationAxis_api(dest, destOffset, axis, axisOffset, angle);
    }

    /** {@link #makeRotationAxis(float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationAxis(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer axis, int axisOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && axis.isDirect() && axis.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeRotationAxis_unsafe(dest, destOffset, axis, axisOffset, angle);
        return Float3x3OpsKernelsByteBuffer.makeRotationAxis_api(dest, destOffset, axis, axisOffset, angle);
    }

    /** {@link #makeRotationAxis(float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationAxis(long dest, long axis, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeRotationAxis_unsafe(dest, axis, angle);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ})
     * from the origin.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within an angle of about
     * 32 units in the last place of 1) or zero, or a zero view direction - writes zero rows for the
     * axes it leaves undetermined.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @param handedness the handedness of the coordinate system to map into
     * @return {@code dest}
     */
    public static float[] makeRotationLookAlong(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsArray.makeRotationLookAlong_lh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
            default: return Float3x3OpsKernelsArray.makeRotationLookAlong_rh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        }
    }

    /**
     * Set this matrix to a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ})
     * from the origin.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within an angle of about
     * 32 units in the last place of 1) or zero, or a zero view direction - writes zero rows for the
     * axes it leaves undetermined.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @return {@code dest}
     */
    public static float[] makeRotationLookAlong(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsArray.makeRotationLookAlong_lh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
            default: return Float3x3OpsKernelsArray.makeRotationLookAlong_rh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float, float, float, float, float, float, Handedness)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationLookAlong(java.nio.FloatBuffer dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
            default: return Float3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float, float, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationLookAlong(java.nio.FloatBuffer dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
            default: return Float3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float, float, float, float, float, float, Handedness)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationLookAlong(java.nio.ByteBuffer dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsByteBuffer.makeRotationLookAlong_lh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
            default: return Float3x3OpsKernelsByteBuffer.makeRotationLookAlong_rh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float, float, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationLookAlong(java.nio.ByteBuffer dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsByteBuffer.makeRotationLookAlong_lh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
            default: return Float3x3OpsKernelsByteBuffer.makeRotationLookAlong_rh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float, float, float, float, float, float, Handedness)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationLookAlong(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsAddress.makeRotationLookAlong_lh(dest, dirX, dirY, dirZ, upX, upY, upZ);
            default: return Float3x3OpsKernelsAddress.makeRotationLookAlong_rh(dest, dirX, dirY, dirZ, upX, upY, upZ);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float, float, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationLookAlong(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsAddress.makeRotationLookAlong_lh(dest, dirX, dirY, dirZ, upX, upY, upZ);
            default: return Float3x3OpsKernelsAddress.makeRotationLookAlong_rh(dest, dirX, dirY, dirZ, upX, upY, upZ);
        }
    }

    /**
     * Set this matrix to a view rotation looking along {@code dir} from the origin.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within an angle of about
     * 32 units in the last place of 1) or zero, or a zero view direction - writes zero rows for the
     * axes it leaves undetermined.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param dir the storage holding the direction to look along, i.e. the direction mapped to
     *        {@code -z} (right-handed) or {@code +z} (left-handed)
     * @param dirOffset the element index in {@code dir} at which the vector starts
     * @param up the storage holding the direction of "up"
     * @param upOffset the element index in {@code up} at which the vector starts
     * @param handedness the handedness of the coordinate system to map into
     * @return {@code dest}
     */
    public static float[] makeRotationLookAlong(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsArray.makeRotationLookAlong_lh(dest, destOffset, dir, dirOffset, up, upOffset);
            default: return Float3x3OpsKernelsArray.makeRotationLookAlong_rh(dest, destOffset, dir, dirOffset, up, upOffset);
        }
    }

    /**
     * Set this matrix to a view rotation looking along {@code dir} from the origin.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within an angle of about
     * 32 units in the last place of 1) or zero, or a zero view direction - writes zero rows for the
     * axes it leaves undetermined.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param dir the storage holding the direction to look along, i.e. the direction mapped to
     *        {@code -z} (right-handed) or {@code +z} (left-handed)
     * @param dirOffset the element index in {@code dir} at which the vector starts
     * @param up the storage holding the direction of "up"
     * @param upOffset the element index in {@code up} at which the vector starts
     * @return {@code dest}
     */
    public static float[] makeRotationLookAlong(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsArray.makeRotationLookAlong_lh(dest, destOffset, dir, dirOffset, up, upOffset);
            default: return Float3x3OpsKernelsArray.makeRotationLookAlong_rh(dest, destOffset, dir, dirOffset, up, upOffset);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float[], int, float[], int, Handedness)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationLookAlong(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer dir, int dirOffset, java.nio.FloatBuffer up, int upOffset, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh(dest, destOffset, dir, dirOffset, up, upOffset);
            default: return Float3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh(dest, destOffset, dir, dirOffset, up, upOffset);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationLookAlong(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer dir, int dirOffset, java.nio.FloatBuffer up, int upOffset) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh(dest, destOffset, dir, dirOffset, up, upOffset);
            default: return Float3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh(dest, destOffset, dir, dirOffset, up, upOffset);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float[], int, float[], int, Handedness)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationLookAlong(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsByteBuffer.makeRotationLookAlong_lh(dest, destOffset, dir, dirOffset, up, upOffset);
            default: return Float3x3OpsKernelsByteBuffer.makeRotationLookAlong_rh(dest, destOffset, dir, dirOffset, up, upOffset);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationLookAlong(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsByteBuffer.makeRotationLookAlong_lh(dest, destOffset, dir, dirOffset, up, upOffset);
            default: return Float3x3OpsKernelsByteBuffer.makeRotationLookAlong_rh(dest, destOffset, dir, dirOffset, up, upOffset);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float[], int, float[], int, Handedness)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationLookAlong(long dest, long dir, long up, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsAddress.makeRotationLookAlong_lh(dest, dir, up);
            default: return Float3x3OpsKernelsAddress.makeRotationLookAlong_rh(dest, dir, up);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationLookAlong(long dest, long dir, long up) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsAddress.makeRotationLookAlong_lh(dest, dir, up);
            default: return Float3x3OpsKernelsAddress.makeRotationLookAlong_rh(dest, dir, up);
        }
    }

    /**
     * Set this matrix to a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ})
     * from the origin.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within the angle whose
     * squared sine is {@code epsilon}) or zero, or a zero view direction - writes zero rows for the
     * axes it leaves undetermined.
     * <p>
     * Valid input: {@code epsilon} must not be negative; the elements accessed must lie within the
     * given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (the kernel then writes zero rows for the axes it cannot
     *        determine); the overload without it uses {@code 2^-36}
     * @param handedness the handedness of the coordinate system to map into
     * @return {@code dest}
     */
    public static float[] makeRotationLookAlong(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsArray.makeRotationLookAlong_lh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            default: return Float3x3OpsKernelsArray.makeRotationLookAlong_rh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        }
    }

    /**
     * Set this matrix to a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ})
     * from the origin.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within the angle whose
     * squared sine is {@code epsilon}) or zero, or a zero view direction - writes zero rows for the
     * axes it leaves undetermined.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: {@code epsilon} must not be negative; the elements accessed must lie within the
     * given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (the kernel then writes zero rows for the axes it cannot
     *        determine); the overload without it uses {@code 2^-36}
     * @return {@code dest}
     */
    public static float[] makeRotationLookAlong(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsArray.makeRotationLookAlong_lh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            default: return Float3x3OpsKernelsArray.makeRotationLookAlong_rh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float, float, float, float, float, float, float, Handedness)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationLookAlong(java.nio.FloatBuffer dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            default: return Float3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float, float, float, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationLookAlong(java.nio.FloatBuffer dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            default: return Float3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float, float, float, float, float, float, float, Handedness)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationLookAlong(java.nio.ByteBuffer dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsByteBuffer.makeRotationLookAlong_lh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            default: return Float3x3OpsKernelsByteBuffer.makeRotationLookAlong_rh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float, float, float, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationLookAlong(java.nio.ByteBuffer dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsByteBuffer.makeRotationLookAlong_lh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            default: return Float3x3OpsKernelsByteBuffer.makeRotationLookAlong_rh(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float, float, float, float, float, float, float, Handedness)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationLookAlong(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsAddress.makeRotationLookAlong_lh(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            default: return Float3x3OpsKernelsAddress.makeRotationLookAlong_rh(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float, float, float, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationLookAlong(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsAddress.makeRotationLookAlong_lh(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
            default: return Float3x3OpsKernelsAddress.makeRotationLookAlong_rh(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        }
    }

    /**
     * Set this matrix to a view rotation looking along {@code dir} from the origin.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within the angle whose
     * squared sine is {@code epsilon}) or zero, or a zero view direction - writes zero rows for the
     * axes it leaves undetermined.
     * <p>
     * Valid input: {@code epsilon} must not be negative; the elements accessed must lie within the
     * given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param dir the storage holding the direction to look along, i.e. the direction mapped to
     *        {@code -z} (right-handed) or {@code +z} (left-handed)
     * @param dirOffset the element index in {@code dir} at which the vector starts
     * @param up the storage holding the direction of "up"
     * @param upOffset the element index in {@code up} at which the vector starts
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (the kernel then writes zero rows for the axes it cannot
     *        determine); the overload without it uses {@code 2^-36}
     * @param handedness the handedness of the coordinate system to map into
     * @return {@code dest}
     */
    public static float[] makeRotationLookAlong(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsArray.makeRotationLookAlong_lh(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
            default: return Float3x3OpsKernelsArray.makeRotationLookAlong_rh(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        }
    }

    /**
     * Set this matrix to a view rotation looking along {@code dir} from the origin.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within the angle whose
     * squared sine is {@code epsilon}) or zero, or a zero view direction - writes zero rows for the
     * axes it leaves undetermined.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: {@code epsilon} must not be negative; the elements accessed must lie within the
     * given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param dir the storage holding the direction to look along, i.e. the direction mapped to
     *        {@code -z} (right-handed) or {@code +z} (left-handed)
     * @param dirOffset the element index in {@code dir} at which the vector starts
     * @param up the storage holding the direction of "up"
     * @param upOffset the element index in {@code up} at which the vector starts
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (the kernel then writes zero rows for the axes it cannot
     *        determine); the overload without it uses {@code 2^-36}
     * @return {@code dest}
     */
    public static float[] makeRotationLookAlong(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsArray.makeRotationLookAlong_lh(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
            default: return Float3x3OpsKernelsArray.makeRotationLookAlong_rh(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float[], int, float[], int, float, Handedness)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationLookAlong(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer dir, int dirOffset, java.nio.FloatBuffer up, int upOffset, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
            default: return Float3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationLookAlong(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer dir, int dirOffset, java.nio.FloatBuffer up, int upOffset, float epsilon) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsTypedBuffer.makeRotationLookAlong_lh(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
            default: return Float3x3OpsKernelsTypedBuffer.makeRotationLookAlong_rh(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float[], int, float[], int, float, Handedness)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationLookAlong(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsByteBuffer.makeRotationLookAlong_lh(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
            default: return Float3x3OpsKernelsByteBuffer.makeRotationLookAlong_rh(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationLookAlong(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, float epsilon) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsByteBuffer.makeRotationLookAlong_lh(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
            default: return Float3x3OpsKernelsByteBuffer.makeRotationLookAlong_rh(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float[], int, float[], int, float, Handedness)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationLookAlong(long dest, long dir, long up, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED: return Float3x3OpsKernelsAddress.makeRotationLookAlong_lh(dest, dir, up, epsilon);
            default: return Float3x3OpsKernelsAddress.makeRotationLookAlong_rh(dest, dir, up, epsilon);
        }
    }

    /** {@link #makeRotationLookAlong(float[], int, float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationLookAlong(long dest, long dir, long up, float epsilon) {
        switch (Handedness.RIGHT_HANDED) {
            case LEFT_HANDED: return Float3x3OpsKernelsAddress.makeRotationLookAlong_lh(dest, dir, up, epsilon);
            default: return Float3x3OpsKernelsAddress.makeRotationLookAlong_rh(dest, dir, up, epsilon);
        }
    }

    /**
     * Set this matrix to the rotation represented by the quaternion ({@code qX}, {@code qY},
     * {@code qZ}, {@code qW}).
     * <p>
     * Valid input: {@code (qX, qY, qZ, qW)} must have unit length; the elements accessed must lie
     * within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param qX the {@code x} component of the quaternion {@code (qX, qY, qZ, qW)}
     * @param qY the {@code y} component of the quaternion {@code (qX, qY, qZ, qW)}
     * @param qZ the {@code z} component of the quaternion {@code (qX, qY, qZ, qW)}
     * @param qW the {@code w} component of the quaternion {@code (qX, qY, qZ, qW)}
     * @return {@code dest}
     */
    public static float[] makeRotationQuat(float[] dest, int destOffset, float qX, float qY, float qZ, float qW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationQuat_mulAdd(dest, destOffset, qX, qY, qZ, qW);
        float _t0 = -qY;
        float _t2 = -qX;
        float _t3 = qY + qY;
        float _t4 = qZ + qZ;
        float _t5 = qX + qX;
        float _t6 = qW * _t4;
        float _t7 = qW * _t3;
        float _t8 = qW * _t5;
        float _t9 = java.lang.Math.fma(-qZ, _t4, 1.0f);
        dest[destOffset] = java.lang.Math.fma(_t0, _t3, _t9);
        dest[destOffset + 1] = java.lang.Math.fma(qY, _t5, _t6);
        dest[destOffset + 2] = java.lang.Math.fma(qZ, _t5, -_t7);
        dest[destOffset + 3] = java.lang.Math.fma(qY, _t5, -_t6);
        dest[destOffset + 4] = java.lang.Math.fma(_t2, _t5, _t9);
        dest[destOffset + 5] = java.lang.Math.fma(qZ, _t3, _t8);
        dest[destOffset + 6] = java.lang.Math.fma(qZ, _t5, _t7);
        dest[destOffset + 7] = java.lang.Math.fma(qZ, _t3, -_t8);
        dest[destOffset + 8] = java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0f));
        return dest;
    }

    /** {@code makeRotationQuat} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationQuat_mulAdd(float[] dest, int destOffset, float qX, float qY, float qZ, float qW) {
        float _t0 = -qY;
        float _t2 = -qX;
        float _t3 = qY + qY;
        float _t4 = qZ + qZ;
        float _t5 = qX + qX;
        float _t6 = qW * _t4;
        float _t7 = qW * _t3;
        float _t8 = qW * _t5;
        float _t9 = 1.0f - qZ * _t4;
        dest[destOffset] = _t0 * _t3 + _t9;
        dest[destOffset + 1] = qY * _t5 + _t6;
        dest[destOffset + 2] = qZ * _t5 - _t7;
        dest[destOffset + 3] = qY * _t5 - _t6;
        dest[destOffset + 4] = _t2 * _t5 + _t9;
        dest[destOffset + 5] = qZ * _t3 + _t8;
        dest[destOffset + 6] = qZ * _t5 + _t7;
        dest[destOffset + 7] = qZ * _t3 - _t8;
        dest[destOffset + 8] = _t2 * _t5 + (_t0 * _t3 + 1.0f);
        return dest;
    }

    /** {@link #makeRotationQuat(float[], int, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationQuat(java.nio.FloatBuffer dest, int destOffset, float qX, float qY, float qZ, float qW) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeRotationQuat_unsafe(dest, destOffset, qX, qY, qZ, qW);
        return Float3x3OpsKernelsTypedBuffer.makeRotationQuat_api(dest, destOffset, qX, qY, qZ, qW);
    }

    /** {@link #makeRotationQuat(float[], int, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationQuat(java.nio.ByteBuffer dest, int destOffset, float qX, float qY, float qZ, float qW) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeRotationQuat_unsafe(dest, destOffset, qX, qY, qZ, qW);
        return Float3x3OpsKernelsByteBuffer.makeRotationQuat_api(dest, destOffset, qX, qY, qZ, qW);
    }

    /** {@link #makeRotationQuat(float[], int, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationQuat(long dest, float qX, float qY, float qZ, float qW) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeRotationQuat_unsafe(dest, qX, qY, qZ, qW);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to the rotation represented by the quaternion {@code q}.
     * <p>
     * Valid input: {@code q} must have unit length; the elements accessed must lie within the given
     * storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param q the storage holding the rotation quaternion
     * @param qOffset the element index in {@code q} at which the quaternion starts
     * @return {@code dest}
     */
    public static float[] makeRotationQuat(float[] dest, int destOffset, float[] q, int qOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationQuat_mulAdd(dest, destOffset, q, qOffset);
        float _qx = q[qOffset];
        float _qy = q[qOffset + 1];
        float _qz = q[qOffset + 2];
        float _qw = q[qOffset + 3];
        float _t0 = -_qy;
        float _t2 = -_qx;
        float _t3 = _qy + _qy;
        float _t4 = _qz + _qz;
        float _t5 = _qx + _qx;
        float _t6 = _qw * _t4;
        float _t7 = _qw * _t3;
        float _t8 = _qw * _t5;
        float _t9 = java.lang.Math.fma(-_qz, _t4, 1.0f);
        dest[destOffset] = java.lang.Math.fma(_t0, _t3, _t9);
        dest[destOffset + 1] = java.lang.Math.fma(_qy, _t5, _t6);
        dest[destOffset + 2] = java.lang.Math.fma(_qz, _t5, -_t7);
        dest[destOffset + 3] = java.lang.Math.fma(_qy, _t5, -_t6);
        dest[destOffset + 4] = java.lang.Math.fma(_t2, _t5, _t9);
        dest[destOffset + 5] = java.lang.Math.fma(_qz, _t3, _t8);
        dest[destOffset + 6] = java.lang.Math.fma(_qz, _t5, _t7);
        dest[destOffset + 7] = java.lang.Math.fma(_qz, _t3, -_t8);
        dest[destOffset + 8] = java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0f));
        return dest;
    }

    /** {@code makeRotationQuat} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationQuat_mulAdd(float[] dest, int destOffset, float[] q, int qOffset) {
        float _qx = q[qOffset];
        float _qy = q[qOffset + 1];
        float _qz = q[qOffset + 2];
        float _qw = q[qOffset + 3];
        float _t0 = -_qy;
        float _t2 = -_qx;
        float _t3 = _qy + _qy;
        float _t4 = _qz + _qz;
        float _t5 = _qx + _qx;
        float _t6 = _qw * _t4;
        float _t7 = _qw * _t3;
        float _t8 = _qw * _t5;
        float _t9 = 1.0f - _qz * _t4;
        dest[destOffset] = _t0 * _t3 + _t9;
        dest[destOffset + 1] = _qy * _t5 + _t6;
        dest[destOffset + 2] = _qz * _t5 - _t7;
        dest[destOffset + 3] = _qy * _t5 - _t6;
        dest[destOffset + 4] = _t2 * _t5 + _t9;
        dest[destOffset + 5] = _qz * _t3 + _t8;
        dest[destOffset + 6] = _qz * _t5 + _t7;
        dest[destOffset + 7] = _qz * _t3 - _t8;
        dest[destOffset + 8] = _t2 * _t5 + (_t0 * _t3 + 1.0f);
        return dest;
    }

    /** {@link #makeRotationQuat(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationQuat(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer q, int qOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && q.isDirect() && q.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeRotationQuat_unsafe(dest, destOffset, q, qOffset);
        return Float3x3OpsKernelsTypedBuffer.makeRotationQuat_api(dest, destOffset, q, qOffset);
    }

    /** {@link #makeRotationQuat(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationQuat(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer q, int qOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && q.isDirect() && q.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeRotationQuat_unsafe(dest, destOffset, q, qOffset);
        return Float3x3OpsKernelsByteBuffer.makeRotationQuat_api(dest, destOffset, q, qOffset);
    }

    /** {@link #makeRotationQuat(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationQuat(long dest, long q) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeRotationQuat_unsafe(dest, q);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a rotation that makes {@code +z} point along ({@code dirX}, {@code dirY},
     * {@code dirZ}).
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within an angle of about
     * 32 units in the last place of 1) or zero, or a zero view direction - writes zero columns for
     * the axes it leaves undetermined.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @return {@code dest}
     */
    public static float[] makeRotationTowards(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTowards_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationTowards_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@code makeRotationTowards} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationTowards_fma(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t12 = dirY * _t11;
        float _t13 = dirZ * _t11;
        float _t18 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t19 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t19 * _t25;
        float _t28 = _t20 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t28;
        dest[destOffset + 2] = _t27;
        dest[destOffset + 3] = java.lang.Math.fma(_t12, _t27, -(_t13 * _t28));
        return makeRotationTowards_fma_sd442f3f8_1(dest, destOffset, _t12, _t13, dirX * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_fma}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationTowards_fma_sd442f3f8_1(float[] dest, int destOffset, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28) {
        dest[destOffset + 4] = java.lang.Math.fma(_t13, _t26, -(_t14 * _t27));
        dest[destOffset + 5] = java.lang.Math.fma(_t14, _t28, -(_t12 * _t26));
        dest[destOffset + 6] = _t14;
        dest[destOffset + 7] = _t12;
        dest[destOffset + 8] = _t13;
        return dest;
    }

    /** {@code makeRotationTowards} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationTowards_mulAdd(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t12 = dirY * _t11;
        float _t13 = dirZ * _t11;
        float _t14 = dirX * _t11;
        float _t18 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t19 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        float _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t19 * _t25;
        float _t28 = _t20 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t28;
        dest[destOffset + 2] = _t27;
        dest[destOffset + 3] = _t12 * _t27 - _t13 * _t28;
        dest[destOffset + 4] = _t13 * _t26 - _t14 * _t27;
        dest[destOffset + 5] = _t14 * _t28 - _t12 * _t26;
        dest[destOffset + 6] = _t14;
        dest[destOffset + 7] = _t12;
        dest[destOffset + 8] = _t13;
        return dest;
    }

    /** {@link #makeRotationTowards(float[], int, float, float, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationTowards(java.nio.FloatBuffer dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeRotationTowards_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return Float3x3OpsKernelsTypedBuffer.makeRotationTowards_api(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@link #makeRotationTowards(float[], int, float, float, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationTowards(java.nio.ByteBuffer dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeRotationTowards_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return Float3x3OpsKernelsByteBuffer.makeRotationTowards_api(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@link #makeRotationTowards(float[], int, float, float, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationTowards(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeRotationTowards_unsafe(dest, dirX, dirY, dirZ, upX, upY, upZ);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a rotation that makes {@code +z} point along {@code dir}.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within an angle of about
     * 32 units in the last place of 1) or zero, or a zero view direction - writes zero columns for
     * the axes it leaves undetermined.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param dir the storage holding the direction the local {@code +z} axis is mapped to
     * @param dirOffset the element index in {@code dir} at which the vector starts
     * @param up the storage holding the direction of "up"
     * @param upOffset the element index in {@code up} at which the vector starts
     * @return {@code dest}
     */
    public static float[] makeRotationTowards(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        return makeRotationTowards(dest, destOffset, dir[dirOffset], dir[dirOffset + 1], dir[dirOffset + 2], up[upOffset], up[upOffset + 1], up[upOffset + 2]);
    }

    /** {@link #makeRotationTowards(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationTowards(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer dir, int dirOffset, java.nio.FloatBuffer up, int upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeRotationTowards_unsafe(dest, destOffset, dir, dirOffset, up, upOffset);
        return Float3x3OpsKernelsTypedBuffer.makeRotationTowards_api(dest, destOffset, dir, dirOffset, up, upOffset);
    }

    /** {@link #makeRotationTowards(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationTowards(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeRotationTowards_unsafe(dest, destOffset, dir, dirOffset, up, upOffset);
        return Float3x3OpsKernelsByteBuffer.makeRotationTowards_api(dest, destOffset, dir, dirOffset, up, upOffset);
    }

    /** {@link #makeRotationTowards(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationTowards(long dest, long dir, long up) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeRotationTowards_unsafe(dest, dir, up);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a rotation that makes {@code +z} point along ({@code dirX}, {@code dirY},
     * {@code dirZ}).
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within the angle whose
     * squared sine is {@code epsilon}) or zero, or a zero view direction - writes zero columns for
     * the axes it leaves undetermined.
     * <p>
     * Valid input: {@code epsilon} must not be negative; the elements accessed must lie within the
     * given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (the kernel then writes zero columns for the axes it
     *        cannot determine); the overload without it uses {@code 2^-36}
     * @return {@code dest}
     */
    public static float[] makeRotationTowards(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationTowards_fma(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationTowards_mulAdd(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@code makeRotationTowards} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationTowards_fma(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t12 = dirY * _t11;
        float _t13 = dirZ * _t11;
        float _t18 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t19 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t18, _t18, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t19 * _t25;
        float _t28 = _t20 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t28;
        dest[destOffset + 2] = _t27;
        dest[destOffset + 3] = java.lang.Math.fma(_t12, _t27, -(_t13 * _t28));
        return makeRotationTowards_fma_s42dd532c_1(dest, destOffset, _t12, _t13, dirX * _t11, _t26, _t27, _t28);
    }

    /** Piece 2 of {@code makeRotationTowards_fma}, split to fit the inline budget; reached only through it. */
    private static float[] makeRotationTowards_fma_s42dd532c_1(float[] dest, int destOffset, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28) {
        dest[destOffset + 4] = java.lang.Math.fma(_t13, _t26, -(_t14 * _t27));
        dest[destOffset + 5] = java.lang.Math.fma(_t14, _t28, -(_t12 * _t26));
        dest[destOffset + 6] = _t14;
        dest[destOffset + 7] = _t12;
        dest[destOffset + 8] = _t13;
        return dest;
    }

    /** {@code makeRotationTowards} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationTowards_mulAdd(float[] dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t12 = dirY * _t11;
        float _t13 = dirZ * _t11;
        float _t14 = dirX * _t11;
        float _t18 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t19 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = _t19 * _t19 + (_t18 * _t18 + _t20 * _t20);
        float _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        float _t26 = _t18 * _t25;
        float _t27 = _t19 * _t25;
        float _t28 = _t20 * _t25;
        dest[destOffset] = _t26;
        dest[destOffset + 1] = _t28;
        dest[destOffset + 2] = _t27;
        dest[destOffset + 3] = _t12 * _t27 - _t13 * _t28;
        dest[destOffset + 4] = _t13 * _t26 - _t14 * _t27;
        dest[destOffset + 5] = _t14 * _t28 - _t12 * _t26;
        dest[destOffset + 6] = _t14;
        dest[destOffset + 7] = _t12;
        dest[destOffset + 8] = _t13;
        return dest;
    }

    /** {@link #makeRotationTowards(float[], int, float, float, float, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationTowards(java.nio.FloatBuffer dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeRotationTowards_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return Float3x3OpsKernelsTypedBuffer.makeRotationTowards_api(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@link #makeRotationTowards(float[], int, float, float, float, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationTowards(java.nio.ByteBuffer dest, int destOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeRotationTowards_unsafe(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return Float3x3OpsKernelsByteBuffer.makeRotationTowards_api(dest, destOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@link #makeRotationTowards(float[], int, float, float, float, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationTowards(long dest, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeRotationTowards_unsafe(dest, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a rotation that makes {@code +z} point along {@code dir}.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within the angle whose
     * squared sine is {@code epsilon}) or zero, or a zero view direction - writes zero columns for
     * the axes it leaves undetermined.
     * <p>
     * Valid input: {@code epsilon} must not be negative; the elements accessed must lie within the
     * given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param dir the storage holding the direction the local {@code +z} axis is mapped to
     * @param dirOffset the element index in {@code dir} at which the vector starts
     * @param up the storage holding the direction of "up"
     * @param upOffset the element index in {@code up} at which the vector starts
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (the kernel then writes zero columns for the axes it
     *        cannot determine); the overload without it uses {@code 2^-36}
     * @return {@code dest}
     */
    public static float[] makeRotationTowards(float[] dest, int destOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        return makeRotationTowards(dest, destOffset, dir[dirOffset], dir[dirOffset + 1], dir[dirOffset + 2], up[upOffset], up[upOffset + 1], up[upOffset + 2], epsilon);
    }

    /** {@link #makeRotationTowards(float[], int, float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationTowards(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer dir, int dirOffset, java.nio.FloatBuffer up, int upOffset, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeRotationTowards_unsafe(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return Float3x3OpsKernelsTypedBuffer.makeRotationTowards_api(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@link #makeRotationTowards(float[], int, float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationTowards(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeRotationTowards_unsafe(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
        return Float3x3OpsKernelsByteBuffer.makeRotationTowards_api(dest, destOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@link #makeRotationTowards(float[], int, float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationTowards(long dest, long dir, long up, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeRotationTowards_unsafe(dest, dir, up, epsilon);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a rotation of {@code angle} radians about the X axis.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param angle the angle in radians
     * @return {@code dest}
     */
    public static float[] makeRotationX(float[] dest, int destOffset, float angle) {
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        dest[destOffset] = 1.0f;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = _t0;
        dest[destOffset + 5] = _t1;
        dest[destOffset + 6] = 0.0f;
        dest[destOffset + 7] = -_t1;
        dest[destOffset + 8] = _t0;
        return dest;
    }

    /** {@link #makeRotationX(float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationX(java.nio.FloatBuffer dest, int destOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeRotationX_unsafe(dest, destOffset, angle);
        return Float3x3OpsKernelsTypedBuffer.makeRotationX_api(dest, destOffset, angle);
    }

    /** {@link #makeRotationX(float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationX(java.nio.ByteBuffer dest, int destOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeRotationX_unsafe(dest, destOffset, angle);
        return Float3x3OpsKernelsByteBuffer.makeRotationX_api(dest, destOffset, angle);
    }

    /** {@link #makeRotationX(float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationX(long dest, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeRotationX_unsafe(dest, angle);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a rotation of {@code angleX}, {@code angleY} and {@code angleZ} radians
     * about the X, Y and Z axes, in that order (intrinsic rotations, each about the axes the
     * previous ones turned: the matrix product {@code Rx * Ry * Rz}, so a vector is rotated about
     * the fixed Z axis first, then Y, then X).
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @return {@code dest}
     */
    public static float[] makeRotationXYZ(float[] dest, int destOffset, float angleX, float angleY, float angleZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationXYZ_mulAdd(dest, destOffset, angleX, angleY, angleZ);
        float _t0 = Math.cosWithSin(angleY);
        float _t1 = Math.cosWithSin(angleZ);
        float _t2 = Math.sinWithCos(angleZ);
        float _t3 = Math.sinWithCos(angleY);
        float _t4 = Math.sinWithCos(angleX);
        float _t5 = Math.cosWithSin(angleX);
        float _t6 = _t4 * _t1;
        float _t7 = _t2 * _t5;
        float _t8 = _t4 * _t2;
        float _t9 = _t5 * _t1;
        dest[destOffset] = _t0 * _t1;
        dest[destOffset + 1] = java.lang.Math.fma(_t6, _t3, _t7);
        dest[destOffset + 2] = java.lang.Math.fma(_t9, -_t3, _t8);
        dest[destOffset + 3] = _t2 * -_t0;
        dest[destOffset + 4] = java.lang.Math.fma(_t8, -_t3, _t9);
        dest[destOffset + 5] = java.lang.Math.fma(_t7, _t3, _t6);
        dest[destOffset + 6] = _t3;
        dest[destOffset + 7] = _t4 * -_t0;
        dest[destOffset + 8] = _t5 * _t0;
        return dest;
    }

    /** {@code makeRotationXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationXYZ_mulAdd(float[] dest, int destOffset, float angleX, float angleY, float angleZ) {
        float _t0 = Math.cosWithSin(angleY);
        float _t1 = Math.cosWithSin(angleZ);
        float _t2 = Math.sinWithCos(angleZ);
        float _t3 = Math.sinWithCos(angleY);
        float _t4 = Math.sinWithCos(angleX);
        float _t5 = Math.cosWithSin(angleX);
        float _t6 = _t4 * _t1;
        float _t7 = _t2 * _t5;
        float _t8 = _t4 * _t2;
        float _t9 = _t5 * _t1;
        dest[destOffset] = _t0 * _t1;
        dest[destOffset + 1] = _t6 * _t3 + _t7;
        dest[destOffset + 2] = _t8 - _t9 * _t3;
        dest[destOffset + 3] = _t2 * -_t0;
        dest[destOffset + 4] = _t9 - _t8 * _t3;
        dest[destOffset + 5] = _t7 * _t3 + _t6;
        dest[destOffset + 6] = _t3;
        dest[destOffset + 7] = _t4 * -_t0;
        dest[destOffset + 8] = _t5 * _t0;
        return dest;
    }

    /** {@link #makeRotationXYZ(float[], int, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationXYZ(java.nio.FloatBuffer dest, int destOffset, float angleX, float angleY, float angleZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeRotationXYZ_unsafe(dest, destOffset, angleX, angleY, angleZ);
        return Float3x3OpsKernelsTypedBuffer.makeRotationXYZ_api(dest, destOffset, angleX, angleY, angleZ);
    }

    /** {@link #makeRotationXYZ(float[], int, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationXYZ(java.nio.ByteBuffer dest, int destOffset, float angleX, float angleY, float angleZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeRotationXYZ_unsafe(dest, destOffset, angleX, angleY, angleZ);
        return Float3x3OpsKernelsByteBuffer.makeRotationXYZ_api(dest, destOffset, angleX, angleY, angleZ);
    }

    /** {@link #makeRotationXYZ(float[], int, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationXYZ(long dest, float angleX, float angleY, float angleZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeRotationXYZ_unsafe(dest, angleX, angleY, angleZ);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a rotation of {@code angleX}, {@code angleZ} and {@code angleY} radians
     * about the X, Z and Y axes, in that order (intrinsic rotations, each about the axes the
     * previous ones turned: the matrix product {@code Rx * Rz * Ry}, so a vector is rotated about
     * the fixed Y axis first, then Z, then X).
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @return {@code dest}
     */
    public static float[] makeRotationXZY(float[] dest, int destOffset, float angleX, float angleZ, float angleY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationXZY_mulAdd(dest, destOffset, angleX, angleZ, angleY);
        float _t0 = Math.cosWithSin(angleY);
        float _t1 = Math.cosWithSin(angleZ);
        float _t2 = Math.sinWithCos(angleZ);
        float _t3 = Math.sinWithCos(angleY);
        float _t4 = Math.cosWithSin(angleX);
        float _t5 = Math.sinWithCos(angleX);
        float _t6 = _t4 * _t0;
        float _t7 = _t5 * _t3;
        float _t8 = _t3 * _t4;
        float _t9 = _t5 * _t0;
        dest[destOffset] = _t0 * _t1;
        dest[destOffset + 1] = java.lang.Math.fma(_t6, _t2, _t7);
        dest[destOffset + 2] = java.lang.Math.fma(_t9, _t2, -_t8);
        dest[destOffset + 3] = -_t2;
        dest[destOffset + 4] = _t4 * _t1;
        dest[destOffset + 5] = _t5 * _t1;
        dest[destOffset + 6] = _t3 * _t1;
        dest[destOffset + 7] = java.lang.Math.fma(_t8, _t2, -_t9);
        dest[destOffset + 8] = java.lang.Math.fma(_t7, _t2, _t6);
        return dest;
    }

    /** {@code makeRotationXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationXZY_mulAdd(float[] dest, int destOffset, float angleX, float angleZ, float angleY) {
        float _t0 = Math.cosWithSin(angleY);
        float _t1 = Math.cosWithSin(angleZ);
        float _t2 = Math.sinWithCos(angleZ);
        float _t3 = Math.sinWithCos(angleY);
        float _t4 = Math.cosWithSin(angleX);
        float _t5 = Math.sinWithCos(angleX);
        float _t6 = _t4 * _t0;
        float _t7 = _t5 * _t3;
        float _t8 = _t3 * _t4;
        float _t9 = _t5 * _t0;
        dest[destOffset] = _t0 * _t1;
        dest[destOffset + 1] = _t6 * _t2 + _t7;
        dest[destOffset + 2] = _t9 * _t2 - _t8;
        dest[destOffset + 3] = -_t2;
        dest[destOffset + 4] = _t4 * _t1;
        dest[destOffset + 5] = _t5 * _t1;
        dest[destOffset + 6] = _t3 * _t1;
        dest[destOffset + 7] = _t8 * _t2 - _t9;
        dest[destOffset + 8] = _t7 * _t2 + _t6;
        return dest;
    }

    /** {@link #makeRotationXZY(float[], int, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationXZY(java.nio.FloatBuffer dest, int destOffset, float angleX, float angleZ, float angleY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeRotationXZY_unsafe(dest, destOffset, angleX, angleZ, angleY);
        return Float3x3OpsKernelsTypedBuffer.makeRotationXZY_api(dest, destOffset, angleX, angleZ, angleY);
    }

    /** {@link #makeRotationXZY(float[], int, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationXZY(java.nio.ByteBuffer dest, int destOffset, float angleX, float angleZ, float angleY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeRotationXZY_unsafe(dest, destOffset, angleX, angleZ, angleY);
        return Float3x3OpsKernelsByteBuffer.makeRotationXZY_api(dest, destOffset, angleX, angleZ, angleY);
    }

    /** {@link #makeRotationXZY(float[], int, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationXZY(long dest, float angleX, float angleZ, float angleY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeRotationXZY_unsafe(dest, angleX, angleZ, angleY);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a rotation of {@code angle} radians about the Y axis.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param angle the angle in radians
     * @return {@code dest}
     */
    public static float[] makeRotationY(float[] dest, int destOffset, float angle) {
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        dest[destOffset] = _t0;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = -_t1;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = 1.0f;
        dest[destOffset + 5] = 0.0f;
        dest[destOffset + 6] = _t1;
        dest[destOffset + 7] = 0.0f;
        dest[destOffset + 8] = _t0;
        return dest;
    }

    /** {@link #makeRotationY(float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationY(java.nio.FloatBuffer dest, int destOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeRotationY_unsafe(dest, destOffset, angle);
        return Float3x3OpsKernelsTypedBuffer.makeRotationY_api(dest, destOffset, angle);
    }

    /** {@link #makeRotationY(float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationY(java.nio.ByteBuffer dest, int destOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeRotationY_unsafe(dest, destOffset, angle);
        return Float3x3OpsKernelsByteBuffer.makeRotationY_api(dest, destOffset, angle);
    }

    /** {@link #makeRotationY(float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationY(long dest, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeRotationY_unsafe(dest, angle);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a rotation of {@code angleY}, {@code angleX} and {@code angleZ} radians
     * about the Y, X and Z axes, in that order (intrinsic rotations, each about the axes the
     * previous ones turned: the matrix product {@code Ry * Rx * Rz}, so a vector is rotated about
     * the fixed Z axis first, then X, then Y).
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @return {@code dest}
     */
    public static float[] makeRotationYXZ(float[] dest, int destOffset, float angleY, float angleX, float angleZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationYXZ_mulAdd(dest, destOffset, angleY, angleX, angleZ);
        float _t0 = Math.sinWithCos(angleY);
        float _t1 = Math.sinWithCos(angleZ);
        float _t2 = Math.sinWithCos(angleX);
        float _t3 = Math.cosWithSin(angleY);
        float _t4 = Math.cosWithSin(angleZ);
        float _t5 = Math.cosWithSin(angleX);
        float _t6 = _t0 * _t1;
        float _t7 = _t3 * _t4;
        float _t8 = _t0 * _t4;
        float _t9 = _t1 * _t3;
        dest[destOffset] = java.lang.Math.fma(_t6, _t2, _t7);
        dest[destOffset + 1] = _t1 * _t5;
        dest[destOffset + 2] = java.lang.Math.fma(_t9, _t2, -_t8);
        dest[destOffset + 3] = java.lang.Math.fma(_t8, _t2, -_t9);
        dest[destOffset + 4] = _t5 * _t4;
        dest[destOffset + 5] = java.lang.Math.fma(_t7, _t2, _t6);
        dest[destOffset + 6] = _t0 * _t5;
        dest[destOffset + 7] = -_t2;
        dest[destOffset + 8] = _t5 * _t3;
        return dest;
    }

    /** {@code makeRotationYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationYXZ_mulAdd(float[] dest, int destOffset, float angleY, float angleX, float angleZ) {
        float _t0 = Math.sinWithCos(angleY);
        float _t1 = Math.sinWithCos(angleZ);
        float _t2 = Math.sinWithCos(angleX);
        float _t3 = Math.cosWithSin(angleY);
        float _t4 = Math.cosWithSin(angleZ);
        float _t5 = Math.cosWithSin(angleX);
        float _t6 = _t0 * _t1;
        float _t7 = _t3 * _t4;
        float _t8 = _t0 * _t4;
        float _t9 = _t1 * _t3;
        dest[destOffset] = _t6 * _t2 + _t7;
        dest[destOffset + 1] = _t1 * _t5;
        dest[destOffset + 2] = _t9 * _t2 - _t8;
        dest[destOffset + 3] = _t8 * _t2 - _t9;
        dest[destOffset + 4] = _t5 * _t4;
        dest[destOffset + 5] = _t7 * _t2 + _t6;
        dest[destOffset + 6] = _t0 * _t5;
        dest[destOffset + 7] = -_t2;
        dest[destOffset + 8] = _t5 * _t3;
        return dest;
    }

    /** {@link #makeRotationYXZ(float[], int, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationYXZ(java.nio.FloatBuffer dest, int destOffset, float angleY, float angleX, float angleZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeRotationYXZ_unsafe(dest, destOffset, angleY, angleX, angleZ);
        return Float3x3OpsKernelsTypedBuffer.makeRotationYXZ_api(dest, destOffset, angleY, angleX, angleZ);
    }

    /** {@link #makeRotationYXZ(float[], int, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationYXZ(java.nio.ByteBuffer dest, int destOffset, float angleY, float angleX, float angleZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeRotationYXZ_unsafe(dest, destOffset, angleY, angleX, angleZ);
        return Float3x3OpsKernelsByteBuffer.makeRotationYXZ_api(dest, destOffset, angleY, angleX, angleZ);
    }

    /** {@link #makeRotationYXZ(float[], int, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationYXZ(long dest, float angleY, float angleX, float angleZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeRotationYXZ_unsafe(dest, angleY, angleX, angleZ);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a rotation of {@code angleY}, {@code angleZ} and {@code angleX} radians
     * about the Y, Z and X axes, in that order (intrinsic rotations, each about the axes the
     * previous ones turned: the matrix product {@code Ry * Rz * Rx}, so a vector is rotated about
     * the fixed X axis first, then Z, then Y).
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @return {@code dest}
     */
    public static float[] makeRotationYZX(float[] dest, int destOffset, float angleY, float angleZ, float angleX) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationYZX_mulAdd(dest, destOffset, angleY, angleZ, angleX);
        float _t0 = Math.cosWithSin(angleY);
        float _t1 = Math.cosWithSin(angleZ);
        float _t2 = Math.cosWithSin(angleX);
        float _t3 = Math.sinWithCos(angleZ);
        float _t4 = Math.sinWithCos(angleX);
        float _t5 = Math.sinWithCos(angleY);
        float _t6 = _t2 * _t0;
        float _t7 = _t4 * _t5;
        float _t8 = _t4 * _t0;
        float _t9 = _t5 * _t2;
        dest[destOffset] = _t0 * _t1;
        dest[destOffset + 1] = _t3;
        dest[destOffset + 2] = _t5 * -_t1;
        dest[destOffset + 3] = java.lang.Math.fma(_t6, -_t3, _t7);
        dest[destOffset + 4] = _t2 * _t1;
        dest[destOffset + 5] = java.lang.Math.fma(_t9, _t3, _t8);
        dest[destOffset + 6] = java.lang.Math.fma(_t8, _t3, _t9);
        dest[destOffset + 7] = _t4 * -_t1;
        dest[destOffset + 8] = java.lang.Math.fma(_t7, -_t3, _t6);
        return dest;
    }

    /** {@code makeRotationYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationYZX_mulAdd(float[] dest, int destOffset, float angleY, float angleZ, float angleX) {
        float _t0 = Math.cosWithSin(angleY);
        float _t1 = Math.cosWithSin(angleZ);
        float _t2 = Math.cosWithSin(angleX);
        float _t3 = Math.sinWithCos(angleZ);
        float _t4 = Math.sinWithCos(angleX);
        float _t5 = Math.sinWithCos(angleY);
        float _t6 = _t2 * _t0;
        float _t7 = _t4 * _t5;
        float _t8 = _t4 * _t0;
        float _t9 = _t5 * _t2;
        dest[destOffset] = _t0 * _t1;
        dest[destOffset + 1] = _t3;
        dest[destOffset + 2] = _t5 * -_t1;
        dest[destOffset + 3] = _t7 - _t6 * _t3;
        dest[destOffset + 4] = _t2 * _t1;
        dest[destOffset + 5] = _t9 * _t3 + _t8;
        dest[destOffset + 6] = _t8 * _t3 + _t9;
        dest[destOffset + 7] = _t4 * -_t1;
        dest[destOffset + 8] = _t6 - _t7 * _t3;
        return dest;
    }

    /** {@link #makeRotationYZX(float[], int, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationYZX(java.nio.FloatBuffer dest, int destOffset, float angleY, float angleZ, float angleX) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeRotationYZX_unsafe(dest, destOffset, angleY, angleZ, angleX);
        return Float3x3OpsKernelsTypedBuffer.makeRotationYZX_api(dest, destOffset, angleY, angleZ, angleX);
    }

    /** {@link #makeRotationYZX(float[], int, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationYZX(java.nio.ByteBuffer dest, int destOffset, float angleY, float angleZ, float angleX) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeRotationYZX_unsafe(dest, destOffset, angleY, angleZ, angleX);
        return Float3x3OpsKernelsByteBuffer.makeRotationYZX_api(dest, destOffset, angleY, angleZ, angleX);
    }

    /** {@link #makeRotationYZX(float[], int, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationYZX(long dest, float angleY, float angleZ, float angleX) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeRotationYZX_unsafe(dest, angleY, angleZ, angleX);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a rotation of {@code angle} radians about the Z axis.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param angle the angle in radians
     * @return {@code dest}
     */
    public static float[] makeRotationZ(float[] dest, int destOffset, float angle) {
        return Float3x3Ops.makeRotation(dest, destOffset, angle);
    }

    /** {@link #makeRotationZ(float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationZ(java.nio.FloatBuffer dest, int destOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeRotation_unsafe(dest, destOffset, angle);
        return Float3x3OpsKernelsTypedBuffer.makeRotation_api(dest, destOffset, angle);
    }

    /** {@link #makeRotationZ(float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationZ(java.nio.ByteBuffer dest, int destOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeRotation_unsafe(dest, destOffset, angle);
        return Float3x3OpsKernelsByteBuffer.makeRotation_api(dest, destOffset, angle);
    }

    /** {@link #makeRotationZ(float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationZ(long dest, float angle) {
        return Float3x3Ops.makeRotation(dest, angle);
    }

    /**
     * Set this matrix to a rotation of {@code angleZ}, {@code angleX} and {@code angleY} radians
     * about the Z, X and Y axes, in that order (intrinsic rotations, each about the axes the
     * previous ones turned: the matrix product {@code Rz * Rx * Ry}, so a vector is rotated about
     * the fixed Y axis first, then X, then Z).
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @return {@code dest}
     */
    public static float[] makeRotationZXY(float[] dest, int destOffset, float angleZ, float angleX, float angleY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationZXY_mulAdd(dest, destOffset, angleZ, angleX, angleY);
        float _t0 = Math.sinWithCos(angleY);
        float _t1 = Math.sinWithCos(angleZ);
        float _t2 = Math.sinWithCos(angleX);
        float _t3 = Math.cosWithSin(angleY);
        float _t4 = Math.cosWithSin(angleZ);
        float _t5 = Math.cosWithSin(angleX);
        float _t6 = _t0 * _t1;
        float _t7 = _t3 * _t4;
        float _t8 = _t1 * _t3;
        float _t9 = _t0 * _t4;
        dest[destOffset] = java.lang.Math.fma(_t6, -_t2, _t7);
        dest[destOffset + 1] = java.lang.Math.fma(_t9, _t2, _t8);
        dest[destOffset + 2] = _t0 * -_t5;
        dest[destOffset + 3] = _t1 * -_t5;
        dest[destOffset + 4] = _t5 * _t4;
        dest[destOffset + 5] = _t2;
        dest[destOffset + 6] = java.lang.Math.fma(_t8, _t2, _t9);
        dest[destOffset + 7] = java.lang.Math.fma(_t7, -_t2, _t6);
        dest[destOffset + 8] = _t5 * _t3;
        return dest;
    }

    /** {@code makeRotationZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationZXY_mulAdd(float[] dest, int destOffset, float angleZ, float angleX, float angleY) {
        float _t0 = Math.sinWithCos(angleY);
        float _t1 = Math.sinWithCos(angleZ);
        float _t2 = Math.sinWithCos(angleX);
        float _t3 = Math.cosWithSin(angleY);
        float _t4 = Math.cosWithSin(angleZ);
        float _t5 = Math.cosWithSin(angleX);
        float _t6 = _t0 * _t1;
        float _t7 = _t3 * _t4;
        float _t8 = _t1 * _t3;
        float _t9 = _t0 * _t4;
        dest[destOffset] = _t7 - _t6 * _t2;
        dest[destOffset + 1] = _t9 * _t2 + _t8;
        dest[destOffset + 2] = _t0 * -_t5;
        dest[destOffset + 3] = _t1 * -_t5;
        dest[destOffset + 4] = _t5 * _t4;
        dest[destOffset + 5] = _t2;
        dest[destOffset + 6] = _t8 * _t2 + _t9;
        dest[destOffset + 7] = _t6 - _t7 * _t2;
        dest[destOffset + 8] = _t5 * _t3;
        return dest;
    }

    /** {@link #makeRotationZXY(float[], int, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationZXY(java.nio.FloatBuffer dest, int destOffset, float angleZ, float angleX, float angleY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeRotationZXY_unsafe(dest, destOffset, angleZ, angleX, angleY);
        return Float3x3OpsKernelsTypedBuffer.makeRotationZXY_api(dest, destOffset, angleZ, angleX, angleY);
    }

    /** {@link #makeRotationZXY(float[], int, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationZXY(java.nio.ByteBuffer dest, int destOffset, float angleZ, float angleX, float angleY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeRotationZXY_unsafe(dest, destOffset, angleZ, angleX, angleY);
        return Float3x3OpsKernelsByteBuffer.makeRotationZXY_api(dest, destOffset, angleZ, angleX, angleY);
    }

    /** {@link #makeRotationZXY(float[], int, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationZXY(long dest, float angleZ, float angleX, float angleY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeRotationZXY_unsafe(dest, angleZ, angleX, angleY);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a rotation of {@code angleZ}, {@code angleY} and {@code angleX} radians
     * about the Z, Y and X axes, in that order (intrinsic rotations, each about the axes the
     * previous ones turned: the matrix product {@code Rz * Ry * Rx}, so a vector is rotated about
     * the fixed X axis first, then Y, then Z).
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @return {@code dest}
     */
    public static float[] makeRotationZYX(float[] dest, int destOffset, float angleZ, float angleY, float angleX) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return makeRotationZYX_mulAdd(dest, destOffset, angleZ, angleY, angleX);
        float _t0 = Math.cosWithSin(angleY);
        float _t1 = Math.cosWithSin(angleZ);
        float _t2 = Math.sinWithCos(angleX);
        float _t3 = Math.sinWithCos(angleY);
        float _t4 = Math.sinWithCos(angleZ);
        float _t5 = Math.cosWithSin(angleX);
        float _t6 = _t2 * _t1;
        float _t7 = _t4 * _t5;
        float _t8 = _t5 * _t1;
        float _t9 = _t2 * _t4;
        dest[destOffset] = _t0 * _t1;
        dest[destOffset + 1] = _t4 * _t0;
        dest[destOffset + 2] = -_t3;
        dest[destOffset + 3] = java.lang.Math.fma(_t6, _t3, -_t7);
        dest[destOffset + 4] = java.lang.Math.fma(_t9, _t3, _t8);
        dest[destOffset + 5] = _t2 * _t0;
        dest[destOffset + 6] = java.lang.Math.fma(_t8, _t3, _t9);
        dest[destOffset + 7] = java.lang.Math.fma(_t7, _t3, -_t6);
        dest[destOffset + 8] = _t5 * _t0;
        return dest;
    }

    /** {@code makeRotationZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] makeRotationZYX_mulAdd(float[] dest, int destOffset, float angleZ, float angleY, float angleX) {
        float _t0 = Math.cosWithSin(angleY);
        float _t1 = Math.cosWithSin(angleZ);
        float _t2 = Math.sinWithCos(angleX);
        float _t3 = Math.sinWithCos(angleY);
        float _t4 = Math.sinWithCos(angleZ);
        float _t5 = Math.cosWithSin(angleX);
        float _t6 = _t2 * _t1;
        float _t7 = _t4 * _t5;
        float _t8 = _t5 * _t1;
        float _t9 = _t2 * _t4;
        dest[destOffset] = _t0 * _t1;
        dest[destOffset + 1] = _t4 * _t0;
        dest[destOffset + 2] = -_t3;
        dest[destOffset + 3] = _t6 * _t3 - _t7;
        dest[destOffset + 4] = _t9 * _t3 + _t8;
        dest[destOffset + 5] = _t2 * _t0;
        dest[destOffset + 6] = _t8 * _t3 + _t9;
        dest[destOffset + 7] = _t7 * _t3 - _t6;
        dest[destOffset + 8] = _t5 * _t0;
        return dest;
    }

    /** {@link #makeRotationZYX(float[], int, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeRotationZYX(java.nio.FloatBuffer dest, int destOffset, float angleZ, float angleY, float angleX) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeRotationZYX_unsafe(dest, destOffset, angleZ, angleY, angleX);
        return Float3x3OpsKernelsTypedBuffer.makeRotationZYX_api(dest, destOffset, angleZ, angleY, angleX);
    }

    /** {@link #makeRotationZYX(float[], int, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeRotationZYX(java.nio.ByteBuffer dest, int destOffset, float angleZ, float angleY, float angleX) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeRotationZYX_unsafe(dest, destOffset, angleZ, angleY, angleX);
        return Float3x3OpsKernelsByteBuffer.makeRotationZYX_api(dest, destOffset, angleZ, angleY, angleX);
    }

    /** {@link #makeRotationZYX(float[], int, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeRotationZYX(long dest, float angleZ, float angleY, float angleX) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeRotationZYX_unsafe(dest, angleZ, angleY, angleX);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a scaling by ({@code vX}, {@code vY}).
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param vX the {@code x} component of the vector {@code (vX, vY)}
     * @param vY the {@code y} component of the vector {@code (vX, vY)}
     * @return {@code dest}
     */
    public static float[] makeScaling(float[] dest, int destOffset, float vX, float vY) {
        dest[destOffset] = vX;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = vY;
        dest[destOffset + 5] = 0.0f;
        dest[destOffset + 6] = 0.0f;
        dest[destOffset + 7] = 0.0f;
        dest[destOffset + 8] = 1.0f;
        return dest;
    }

    /** {@link #makeScaling(float[], int, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeScaling(java.nio.FloatBuffer dest, int destOffset, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeScaling_unsafe(dest, destOffset, vX, vY);
        return Float3x3OpsKernelsTypedBuffer.makeScaling_api(dest, destOffset, vX, vY);
    }

    /** {@link #makeScaling(float[], int, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeScaling(java.nio.ByteBuffer dest, int destOffset, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeScaling_unsafe(dest, destOffset, vX, vY);
        return Float3x3OpsKernelsByteBuffer.makeScaling_api(dest, destOffset, vX, vY);
    }

    /** {@link #makeScaling(float[], int, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeScaling(long dest, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeScaling_unsafe(dest, vX, vY);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a scaling by {@code v}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param v the storage holding the scale factors
     * @param vOffset the element index in {@code v} at which the vector starts
     * @return {@code dest}
     */
    public static float[] makeScaling(float[] dest, int destOffset, float[] v, int vOffset) {
        float _vy = v[vOffset + 1];
        dest[destOffset] = v[vOffset];
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = _vy;
        dest[destOffset + 5] = 0.0f;
        dest[destOffset + 6] = 0.0f;
        dest[destOffset + 7] = 0.0f;
        dest[destOffset + 8] = 1.0f;
        return dest;
    }

    /** {@link #makeScaling(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeScaling(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeScaling_unsafe(dest, destOffset, v, vOffset);
        return Float3x3OpsKernelsTypedBuffer.makeScaling_api(dest, destOffset, v, vOffset);
    }

    /** {@link #makeScaling(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeScaling(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeScaling_unsafe(dest, destOffset, v, vOffset);
        return Float3x3OpsKernelsByteBuffer.makeScaling_api(dest, destOffset, v, vOffset);
    }

    /** {@link #makeScaling(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeScaling(long dest, long v) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeScaling_unsafe(dest, v);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a scaling by {@code s} of the x and y axes only (the 2D homogeneous
     * {@code diag(s, s, 1)}: the third row and column are left unscaled).
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param s the uniform scale factor
     * @return {@code dest}
     */
    public static float[] makeScaling(float[] dest, int destOffset, float s) {
        dest[destOffset] = s;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = s;
        dest[destOffset + 5] = 0.0f;
        dest[destOffset + 6] = 0.0f;
        dest[destOffset + 7] = 0.0f;
        dest[destOffset + 8] = 1.0f;
        return dest;
    }

    /** {@link #makeScaling(float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeScaling(java.nio.FloatBuffer dest, int destOffset, float s) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeScaling_unsafe(dest, destOffset, s);
        return Float3x3OpsKernelsTypedBuffer.makeScaling_api(dest, destOffset, s);
    }

    /** {@link #makeScaling(float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeScaling(java.nio.ByteBuffer dest, int destOffset, float s) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeScaling_unsafe(dest, destOffset, s);
        return Float3x3OpsKernelsByteBuffer.makeScaling_api(dest, destOffset, s);
    }

    /** {@link #makeScaling(float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeScaling(long dest, float s) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeScaling_unsafe(dest, s);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a translation by ({@code vX}, {@code vY}).
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param vX the {@code x} component of the translation offsets {@code (vX, vY)}
     * @param vY the {@code y} component of the translation offsets {@code (vX, vY)}
     * @return {@code dest}
     */
    public static float[] makeTranslation(float[] dest, int destOffset, float vX, float vY) {
        dest[destOffset] = 1.0f;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = 1.0f;
        dest[destOffset + 5] = 0.0f;
        dest[destOffset + 6] = vX;
        dest[destOffset + 7] = vY;
        dest[destOffset + 8] = 1.0f;
        return dest;
    }

    /** {@link #makeTranslation(float[], int, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeTranslation(java.nio.FloatBuffer dest, int destOffset, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeTranslation_unsafe(dest, destOffset, vX, vY);
        return Float3x3OpsKernelsTypedBuffer.makeTranslation_api(dest, destOffset, vX, vY);
    }

    /** {@link #makeTranslation(float[], int, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeTranslation(java.nio.ByteBuffer dest, int destOffset, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeTranslation_unsafe(dest, destOffset, vX, vY);
        return Float3x3OpsKernelsByteBuffer.makeTranslation_api(dest, destOffset, vX, vY);
    }

    /** {@link #makeTranslation(float[], int, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeTranslation(long dest, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeTranslation_unsafe(dest, vX, vY);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Set this matrix to a translation by {@code v}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param v the storage holding the translation offsets
     * @param vOffset the element index in {@code v} at which the vector starts
     * @return {@code dest}
     */
    public static float[] makeTranslation(float[] dest, int destOffset, float[] v, int vOffset) {
        float _vx = v[vOffset];
        float _vy = v[vOffset + 1];
        dest[destOffset] = 1.0f;
        dest[destOffset + 1] = 0.0f;
        dest[destOffset + 2] = 0.0f;
        dest[destOffset + 3] = 0.0f;
        dest[destOffset + 4] = 1.0f;
        dest[destOffset + 5] = 0.0f;
        dest[destOffset + 6] = _vx;
        dest[destOffset + 7] = _vy;
        dest[destOffset + 8] = 1.0f;
        return dest;
    }

    /** {@link #makeTranslation(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer makeTranslation(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.makeTranslation_unsafe(dest, destOffset, v, vOffset);
        return Float3x3OpsKernelsTypedBuffer.makeTranslation_api(dest, destOffset, v, vOffset);
    }

    /** {@link #makeTranslation(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer makeTranslation(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.makeTranslation_unsafe(dest, destOffset, v, vOffset);
        return Float3x3OpsKernelsByteBuffer.makeTranslation_api(dest, destOffset, v, vOffset);
    }

    /** {@link #makeTranslation(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long makeTranslation(long dest, long v) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.makeTranslation_unsafe(dest, v);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a 2D orthographic projection that maps the rectangle
     * {@code [left, right] x [bottom, top]} onto {@code [-1, +1] x [-1, +1]} to this matrix and
     * store the result in {@code dest}.
     * <p>
     * The result is {@code M * O}, where {@code M} is this matrix and {@code O} is the orthographic
     * projection. In {@code M * O * v}, {@code O} acts first.
     * <p>
     * Valid input: {@code left} and {@code right} must differ; {@code bottom} and {@code top} must
     * differ; the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param left the x coordinate of the left edge of the view rectangle
     * @param right the x coordinate of the right edge of the view rectangle
     * @param bottom the y coordinate of the bottom edge of the view rectangle
     * @param top the y coordinate of the top edge of the view rectangle
     * @return {@code dest}
     */
    public static float[] ortho(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return ortho_mulAdd(dest, destOffset, src, srcOffset, left, right, bottom, top);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp0 * _self10;
        dest[destOffset + 2] = _sp0 * _self20;
        dest[destOffset + 3] = _sp1 * _self01;
        dest[destOffset + 4] = _sp1 * _self11;
        dest[destOffset + 5] = _sp1 * _self21;
        dest[destOffset + 6] = java.lang.Math.fma(_self01, -_sp3, java.lang.Math.fma(-_self00, _sp2, _self02));
        dest[destOffset + 7] = java.lang.Math.fma(_self11, -_sp3, java.lang.Math.fma(-_self10, _sp2, _self12));
        dest[destOffset + 8] = java.lang.Math.fma(_self21, -_sp3, java.lang.Math.fma(-_self20, _sp2, _self22));
        return dest;
    }

    /** {@code ortho} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] ortho_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float left, float right, float bottom, float top) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0_inv = 1.0f / (right - left);
        float _sp0 = _t0_inv + _t0_inv;
        float _t1_inv = 1.0f / (top - bottom);
        float _sp1 = _t1_inv + _t1_inv;
        float _sp2 = _t0_inv * (left + right);
        float _sp3 = _t1_inv * (bottom + top);
        dest[destOffset] = _sp0 * _self00;
        dest[destOffset + 1] = _sp0 * _self10;
        dest[destOffset + 2] = _sp0 * _self20;
        dest[destOffset + 3] = _sp1 * _self01;
        dest[destOffset + 4] = _sp1 * _self11;
        dest[destOffset + 5] = _sp1 * _self21;
        dest[destOffset + 6] = _self02 - _self00 * _sp2 - _self01 * _sp3;
        dest[destOffset + 7] = _self12 - _self10 * _sp2 - _self11 * _sp3;
        dest[destOffset + 8] = _self22 - _self20 * _sp2 - _self21 * _sp3;
        return dest;
    }

    /** {@link #ortho(float[], int, float[], int, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer ortho(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float left, float right, float bottom, float top) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.ortho_unsafe(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return Float3x3OpsKernelsTypedBuffer.ortho_api(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    /** {@link #ortho(float[], int, float[], int, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer ortho(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float left, float right, float bottom, float top) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.ortho_unsafe(dest, destOffset, src, srcOffset, left, right, bottom, top);
        return Float3x3OpsKernelsByteBuffer.ortho_api(dest, destOffset, src, srcOffset, left, right, bottom, top);
    }

    /** {@link #ortho(float[], int, float[], int, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long ortho(long dest, long src, float left, float right, float bottom, float top) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.ortho_unsafe(dest, src, left, right, bottom, top);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Pre-multiply a rotation by {@code angle} onto this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code R * M}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code R * M * v}, {@code R} acts last.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param angle the angle in radians
     * @return {@code dest}
     */
    public static float[] preRotate(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotate_mulAdd(dest, destOffset, src, srcOffset, angle);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        dest[destOffset] = java.lang.Math.fma(_self00, _t0, -(_self10 * _t1));
        dest[destOffset + 1] = java.lang.Math.fma(_self00, _t1, _self10 * _t0);
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = java.lang.Math.fma(_self01, _t0, -(_self11 * _t1));
        dest[destOffset + 4] = java.lang.Math.fma(_self01, _t1, _self11 * _t0);
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t0, -(_self12 * _t1));
        dest[destOffset + 7] = java.lang.Math.fma(_self02, _t1, _self12 * _t0);
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@code preRotate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] preRotate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        dest[destOffset] = _self00 * _t0 - _self10 * _t1;
        dest[destOffset + 1] = _self00 * _t1 + _self10 * _t0;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = _self01 * _t0 - _self11 * _t1;
        dest[destOffset + 4] = _self01 * _t1 + _self11 * _t0;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = _self02 * _t0 - _self12 * _t1;
        dest[destOffset + 7] = _self02 * _t1 + _self12 * _t0;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@link #preRotate(float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preRotate(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preRotate_unsafe(dest, destOffset, src, srcOffset, angle);
        return Float3x3OpsKernelsTypedBuffer.preRotate_api(dest, destOffset, src, srcOffset, angle);
    }

    /** {@link #preRotate(float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preRotate(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preRotate_unsafe(dest, destOffset, src, srcOffset, angle);
        return Float3x3OpsKernelsByteBuffer.preRotate_api(dest, destOffset, src, srcOffset, angle);
    }

    /** {@link #preRotate(float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preRotate(long dest, long src, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.preRotate_unsafe(dest, src, angle);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Pre-multiply the rotation {@code angle} about the pivot point ({@code pivotX},
     * {@code pivotY}) onto this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code R * M}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code R * M * v}, {@code R} acts last.
     * <p>
     * The pivot sandwich {@code translate(pivot) * R * translate(-pivot)} is evaluated so that its
     * translation part, {@code pivot - R * pivot}, keeps its accuracy for pivots far from the
     * origin.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param angle the angle in radians
     * @param pivotX the {@code x} component of the vector {@code (pivotX, pivotY)}
     * @param pivotY the {@code y} component of the vector {@code (pivotX, pivotY)}
     * @return {@code dest}
     */
    public static float[] preRotateAround(float[] dest, int destOffset, float[] src, int srcOffset, float angle, float pivotX, float pivotY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAround_fma(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
        return preRotateAround_mulAdd(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
    }

    /** {@code preRotateAround} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] preRotateAround_fma(float[] dest, int destOffset, float[] src, int srcOffset, float angle, float pivotX, float pivotY) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _t9 = _t0 > 0.0f ? _t1 * _t1 / (1.0f + _t0) : 1.0f - _t0;
        float _t10 = java.lang.Math.fma(pivotX, _t9, pivotY * _t1);
        float _t11 = java.lang.Math.fma(pivotY, _t9, -(pivotX * _t1));
        dest[destOffset] = java.lang.Math.fma(_self20, _t10, java.lang.Math.fma(_self00, _t0, -(_self10 * _t1)));
        dest[destOffset + 1] = java.lang.Math.fma(_self20, _t11, java.lang.Math.fma(_self00, _t1, _self10 * _t0));
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = java.lang.Math.fma(_self21, _t10, java.lang.Math.fma(_self01, _t0, -(_self11 * _t1)));
        dest[destOffset + 4] = java.lang.Math.fma(_self21, _t11, java.lang.Math.fma(_self01, _t1, _self11 * _t0));
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = java.lang.Math.fma(_self22, _t10, java.lang.Math.fma(_self02, _t0, -(_self12 * _t1)));
        dest[destOffset + 7] = java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self02, _t1, _self12 * _t0));
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@code preRotateAround} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] preRotateAround_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angle, float pivotX, float pivotY) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _t9 = _t0 > 0.0f ? _t1 * _t1 / (1.0f + _t0) : 1.0f - _t0;
        float _t10 = pivotX * _t9 + pivotY * _t1;
        float _t11 = pivotY * _t9 - pivotX * _t1;
        dest[destOffset] = _self20 * _t10 + (_self00 * _t0 - _self10 * _t1);
        dest[destOffset + 1] = _self20 * _t11 + (_self00 * _t1 + _self10 * _t0);
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = _self21 * _t10 + (_self01 * _t0 - _self11 * _t1);
        dest[destOffset + 4] = _self21 * _t11 + (_self01 * _t1 + _self11 * _t0);
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = _self22 * _t10 + (_self02 * _t0 - _self12 * _t1);
        dest[destOffset + 7] = _self22 * _t11 + (_self02 * _t1 + _self12 * _t0);
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@link #preRotateAround(float[], int, float[], int, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preRotateAround(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float angle, float pivotX, float pivotY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preRotateAround_unsafe(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
        return Float3x3OpsKernelsTypedBuffer.preRotateAround_api(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
    }

    /** {@link #preRotateAround(float[], int, float[], int, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preRotateAround(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float angle, float pivotX, float pivotY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preRotateAround_unsafe(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
        return Float3x3OpsKernelsByteBuffer.preRotateAround_api(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
    }

    /** {@link #preRotateAround(float[], int, float[], int, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preRotateAround(long dest, long src, float angle, float pivotX, float pivotY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.preRotateAround_unsafe(dest, src, angle, pivotX, pivotY);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Pre-multiply the rotation {@code angle} about the pivot point {@code pivot} onto this matrix
     * and store the result in {@code dest}.
     * <p>
     * The result is {@code R * M}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code R * M * v}, {@code R} acts last.
     * <p>
     * The pivot sandwich {@code translate(pivot) * R * translate(-pivot)} is evaluated so that its
     * translation part, {@code pivot - R * pivot}, keeps its accuracy for pivots far from the
     * origin.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param pivot the storage holding the pivot point
     * @param pivotOffset the element index in {@code pivot} at which the vector starts
     * @param angle the angle in radians
     * @return {@code dest}
     */
    public static float[] preRotateAround(float[] dest, int destOffset, float[] src, int srcOffset, float[] pivot, int pivotOffset, float angle) {
        return preRotateAround(dest, destOffset, src, srcOffset, angle, pivot[pivotOffset], pivot[pivotOffset + 1]);
    }

    /** {@link #preRotateAround(float[], int, float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preRotateAround(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer pivot, int pivotOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && pivot.isDirect() && pivot.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preRotateAround_unsafe(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
        return Float3x3OpsKernelsTypedBuffer.preRotateAround_api(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
    }

    /** {@link #preRotateAround(float[], int, float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preRotateAround(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && pivot.isDirect() && pivot.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preRotateAround_unsafe(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
        return Float3x3OpsKernelsByteBuffer.preRotateAround_api(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
    }

    /** {@link #preRotateAround(float[], int, float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preRotateAround(long dest, long src, long pivot, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.preRotateAround_unsafe(dest, src, pivot, angle);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Pre-multiply a rotation of {@code angle} radians about the axis ({@code axisX},
     * {@code axisY}, {@code axisZ}) onto this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code R * M}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code R * M * v}, {@code R} acts last.
     * <p>
     * Valid input: {@code (axisX, axisY, axisZ)} must have unit length; the elements accessed must
     * lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param angle the angle in radians
     * @param axisX the {@code x} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisY the {@code y} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisZ the {@code z} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @return {@code dest}
     */
    public static float[] preRotateAxis(float[] dest, int destOffset, float[] src, int srcOffset, float angle, float axisX, float axisY, float axisZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAxis_mulAdd(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t8 = axisY * _t1;
        float _t9 = axisZ * _t1;
        float _t10 = axisX * _t1;
        float _t14 = java.lang.Math.fma(-axisX, _t0, axisX);
        float _t15 = java.lang.Math.fma(-axisY, _t0, axisY);
        float _t17 = java.lang.Math.fma(axisX, _t14, _t0);
        float _t20 = java.lang.Math.fma(axisZ, _t14, _t8);
        float _t23 = java.lang.Math.fma(axisY, _t14, -_t9);
        dest[destOffset] = java.lang.Math.fma(_self20, _t20, java.lang.Math.fma(_self00, _t17, _self10 * _t23));
        return preRotateAxis_s8145de89_1_fma(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t17, java.lang.Math.fma(axisY, _t15, _t0), java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0), _t20, java.lang.Math.fma(axisY, _t14, _t9), java.lang.Math.fma(axisZ, _t15, _t10), _t23, java.lang.Math.fma(axisZ, _t15, -_t10), java.lang.Math.fma(axisZ, _t14, -_t8));
    }

    /** {@code preRotateAxis} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] preRotateAxis_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angle, float axisX, float axisY, float axisZ) {
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t8 = axisY * _t1;
        float _t9 = axisZ * _t1;
        float _t10 = axisX * _t1;
        float _t14 = axisX * (1 - _t0);
        float _t15 = axisY * (1 - _t0);
        float _t17 = axisX * _t14 + _t0;
        float _t20 = axisZ * _t14 + _t8;
        float _t23 = axisY * _t14 - _t9;
        dest[destOffset] = _self20 * _t20 + (_self00 * _t17 + _self10 * _t23);
        return preRotateAxis_s8145de89_1_mulAdd(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t17, axisY * _t15 + _t0, axisZ * (axisZ * (1 - _t0)) + _t0, _t20, axisY * _t14 + _t9, axisZ * _t15 + _t10, _t23, axisZ * _t15 - _t10, axisZ * _t14 - _t8);
    }

    /** Piece 2 of {@code preRotateAxis}, split to fit the inline budget; reached only through it. */
    private static float[] preRotateAxis_s8145de89_1_fma(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t24, float _t25) {
        dest[destOffset + 1] = java.lang.Math.fma(_self20, _t24, java.lang.Math.fma(_self00, _t21, _self10 * _t18));
        dest[destOffset + 2] = java.lang.Math.fma(_self20, _t19, java.lang.Math.fma(_self00, _t25, _self10 * _t22));
        dest[destOffset + 3] = java.lang.Math.fma(_self21, _t20, java.lang.Math.fma(_self01, _t17, _self11 * _t23));
        dest[destOffset + 4] = java.lang.Math.fma(_self21, _t24, java.lang.Math.fma(_self01, _t21, _self11 * _t18));
        dest[destOffset + 5] = java.lang.Math.fma(_self21, _t19, java.lang.Math.fma(_self01, _t25, _self11 * _t22));
        dest[destOffset + 6] = java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self02, _t17, _self12 * _t23));
        dest[destOffset + 7] = java.lang.Math.fma(_self22, _t24, java.lang.Math.fma(_self02, _t21, _self12 * _t18));
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self02, _t25, _self12 * _t22));
        return dest;
    }

    /** Piece 2 of {@code preRotateAxis}, split to fit the inline budget; reached only through it. */
    private static float[] preRotateAxis_s8145de89_1_mulAdd(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t24, float _t25) {
        dest[destOffset + 1] = _self20 * _t24 + (_self00 * _t21 + _self10 * _t18);
        dest[destOffset + 2] = _self20 * _t19 + (_self00 * _t25 + _self10 * _t22);
        dest[destOffset + 3] = _self21 * _t20 + (_self01 * _t17 + _self11 * _t23);
        dest[destOffset + 4] = _self21 * _t24 + (_self01 * _t21 + _self11 * _t18);
        dest[destOffset + 5] = _self21 * _t19 + (_self01 * _t25 + _self11 * _t22);
        dest[destOffset + 6] = _self22 * _t20 + (_self02 * _t17 + _self12 * _t23);
        dest[destOffset + 7] = _self22 * _t24 + (_self02 * _t21 + _self12 * _t18);
        dest[destOffset + 8] = _self22 * _t19 + (_self02 * _t25 + _self12 * _t22);
        return dest;
    }

    /** {@link #preRotateAxis(float[], int, float[], int, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preRotateAxis(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float angle, float axisX, float axisY, float axisZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preRotateAxis_unsafe(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        return Float3x3OpsKernelsTypedBuffer.preRotateAxis_api(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
    }

    /** {@link #preRotateAxis(float[], int, float[], int, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preRotateAxis(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float angle, float axisX, float axisY, float axisZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preRotateAxis_unsafe(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        return Float3x3OpsKernelsByteBuffer.preRotateAxis_api(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
    }

    /** {@link #preRotateAxis(float[], int, float[], int, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preRotateAxis(long dest, long src, float angle, float axisX, float axisY, float axisZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.preRotateAxis_unsafe(dest, src, angle, axisX, axisY, axisZ);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Pre-multiply a rotation of {@code angle} radians about the axis {@code axis} onto this matrix
     * and store the result in {@code dest}.
     * <p>
     * The result is {@code R * M}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code R * M * v}, {@code R} acts last.
     * <p>
     * Valid input: {@code axis} must have unit length; the elements accessed must lie within the
     * given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param axis the storage holding the rotation axis
     * @param axisOffset the element index in {@code axis} at which the vector starts
     * @param angle the angle in radians
     * @return {@code dest}
     */
    public static float[] preRotateAxis(float[] dest, int destOffset, float[] src, int srcOffset, float[] axis, int axisOffset, float angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateAxis_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _axisx = axis[axisOffset];
        float _axisy = axis[axisOffset + 1];
        float _axisz = axis[axisOffset + 2];
        float _t8 = _axisy * _t1;
        float _t9 = _axisz * _t1;
        float _t10 = _axisx * _t1;
        float _t14 = java.lang.Math.fma(-_axisx, _t0, _axisx);
        float _t15 = java.lang.Math.fma(-_axisy, _t0, _axisy);
        return preRotateAxis_s960bd87d_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], java.lang.Math.fma(_axisx, _t14, _t0), java.lang.Math.fma(_axisy, _t15, _t0), java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0), java.lang.Math.fma(_axisz, _t14, _t8), java.lang.Math.fma(_axisy, _t14, _t9), java.lang.Math.fma(_axisz, _t15, _t10), java.lang.Math.fma(_axisy, _t14, -_t9), java.lang.Math.fma(_axisz, _t15, -_t10), java.lang.Math.fma(_axisz, _t14, -_t8));
    }

    /** {@code preRotateAxis} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] preRotateAxis_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] axis, int axisOffset, float angle) {
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _axisx = axis[axisOffset];
        float _axisy = axis[axisOffset + 1];
        float _axisz = axis[axisOffset + 2];
        float _t8 = _axisy * _t1;
        float _t9 = _axisz * _t1;
        float _t10 = _axisx * _t1;
        float _t14 = _axisx * (1 - _t0);
        float _t15 = _axisy * (1 - _t0);
        return preRotateAxis_s960bd87d_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], _axisx * _t14 + _t0, _axisy * _t15 + _t0, _axisz * (_axisz * (1 - _t0)) + _t0, _axisz * _t14 + _t8, _axisy * _t14 + _t9, _axisz * _t15 + _t10, _axisy * _t14 - _t9, _axisz * _t15 - _t10, _axisz * _t14 - _t8);
    }

    /** Piece 2 of {@code preRotateAxis}, split to fit the inline budget; reached only through it. */
    private static float[] preRotateAxis_s960bd87d_1_fma(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t24, float _t25) {
        dest[destOffset] = java.lang.Math.fma(_self20, _t20, java.lang.Math.fma(_self00, _t17, _self10 * _t23));
        dest[destOffset + 1] = java.lang.Math.fma(_self20, _t24, java.lang.Math.fma(_self00, _t21, _self10 * _t18));
        dest[destOffset + 2] = java.lang.Math.fma(_self20, _t19, java.lang.Math.fma(_self00, _t25, _self10 * _t22));
        dest[destOffset + 3] = java.lang.Math.fma(_self21, _t20, java.lang.Math.fma(_self01, _t17, _self11 * _t23));
        dest[destOffset + 4] = java.lang.Math.fma(_self21, _t24, java.lang.Math.fma(_self01, _t21, _self11 * _t18));
        dest[destOffset + 5] = java.lang.Math.fma(_self21, _t19, java.lang.Math.fma(_self01, _t25, _self11 * _t22));
        dest[destOffset + 6] = java.lang.Math.fma(_self22, _t20, java.lang.Math.fma(_self02, _t17, _self12 * _t23));
        dest[destOffset + 7] = java.lang.Math.fma(_self22, _t24, java.lang.Math.fma(_self02, _t21, _self12 * _t18));
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self02, _t25, _self12 * _t22));
        return dest;
    }

    /** Piece 2 of {@code preRotateAxis}, split to fit the inline budget; reached only through it. */
    private static float[] preRotateAxis_s960bd87d_1_mulAdd(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t24, float _t25) {
        dest[destOffset] = _self20 * _t20 + (_self00 * _t17 + _self10 * _t23);
        dest[destOffset + 1] = _self20 * _t24 + (_self00 * _t21 + _self10 * _t18);
        dest[destOffset + 2] = _self20 * _t19 + (_self00 * _t25 + _self10 * _t22);
        dest[destOffset + 3] = _self21 * _t20 + (_self01 * _t17 + _self11 * _t23);
        dest[destOffset + 4] = _self21 * _t24 + (_self01 * _t21 + _self11 * _t18);
        dest[destOffset + 5] = _self21 * _t19 + (_self01 * _t25 + _self11 * _t22);
        dest[destOffset + 6] = _self22 * _t20 + (_self02 * _t17 + _self12 * _t23);
        dest[destOffset + 7] = _self22 * _t24 + (_self02 * _t21 + _self12 * _t18);
        dest[destOffset + 8] = _self22 * _t19 + (_self02 * _t25 + _self12 * _t22);
        return dest;
    }

    /** {@link #preRotateAxis(float[], int, float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preRotateAxis(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer axis, int axisOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && axis.isDirect() && axis.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preRotateAxis_unsafe(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        return Float3x3OpsKernelsTypedBuffer.preRotateAxis_api(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
    }

    /** {@link #preRotateAxis(float[], int, float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preRotateAxis(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer axis, int axisOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && axis.isDirect() && axis.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preRotateAxis_unsafe(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        return Float3x3OpsKernelsByteBuffer.preRotateAxis_api(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
    }

    /** {@link #preRotateAxis(float[], int, float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preRotateAxis(long dest, long src, long axis, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.preRotateAxis_unsafe(dest, src, axis, angle);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Pre-multiply a rotation of {@code angle} radians about the X axis onto this matrix and store
     * the result in {@code dest}.
     * <p>
     * The result is {@code R * M}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code R * M * v}, {@code R} acts last.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param angle the angle in radians
     * @return {@code dest}
     */
    public static float[] preRotateX(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateX_mulAdd(dest, destOffset, src, srcOffset, angle);
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = java.lang.Math.fma(_self10, _t0, -(_self20 * _t1));
        dest[destOffset + 2] = java.lang.Math.fma(_self10, _t1, _self20 * _t0);
        dest[destOffset + 3] = _self01;
        dest[destOffset + 4] = java.lang.Math.fma(_self11, _t0, -(_self21 * _t1));
        dest[destOffset + 5] = java.lang.Math.fma(_self11, _t1, _self21 * _t0);
        dest[destOffset + 6] = _self02;
        dest[destOffset + 7] = java.lang.Math.fma(_self12, _t0, -(_self22 * _t1));
        dest[destOffset + 8] = java.lang.Math.fma(_self12, _t1, _self22 * _t0);
        return dest;
    }

    /** {@code preRotateX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] preRotateX_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self10 * _t0 - _self20 * _t1;
        dest[destOffset + 2] = _self10 * _t1 + _self20 * _t0;
        dest[destOffset + 3] = _self01;
        dest[destOffset + 4] = _self11 * _t0 - _self21 * _t1;
        dest[destOffset + 5] = _self11 * _t1 + _self21 * _t0;
        dest[destOffset + 6] = _self02;
        dest[destOffset + 7] = _self12 * _t0 - _self22 * _t1;
        dest[destOffset + 8] = _self12 * _t1 + _self22 * _t0;
        return dest;
    }

    /** {@link #preRotateX(float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preRotateX(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preRotateX_unsafe(dest, destOffset, src, srcOffset, angle);
        return Float3x3OpsKernelsTypedBuffer.preRotateX_api(dest, destOffset, src, srcOffset, angle);
    }

    /** {@link #preRotateX(float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preRotateX(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preRotateX_unsafe(dest, destOffset, src, srcOffset, angle);
        return Float3x3OpsKernelsByteBuffer.preRotateX_api(dest, destOffset, src, srcOffset, angle);
    }

    /** {@link #preRotateX(float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preRotateX(long dest, long src, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.preRotateX_unsafe(dest, src, angle);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Pre-multiply a rotation of {@code angle} radians about the Y axis onto this matrix and store
     * the result in {@code dest}.
     * <p>
     * The result is {@code R * M}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code R * M * v}, {@code R} acts last.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param angle the angle in radians
     * @return {@code dest}
     */
    public static float[] preRotateY(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preRotateY_mulAdd(dest, destOffset, src, srcOffset, angle);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        dest[destOffset] = java.lang.Math.fma(_self00, _t0, _self20 * _t1);
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = java.lang.Math.fma(_self20, _t0, -(_self00 * _t1));
        dest[destOffset + 3] = java.lang.Math.fma(_self01, _t0, _self21 * _t1);
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = java.lang.Math.fma(_self21, _t0, -(_self01 * _t1));
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t0, _self22 * _t1);
        dest[destOffset + 7] = _self12;
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t0, -(_self02 * _t1));
        return dest;
    }

    /** {@code preRotateY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] preRotateY_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        dest[destOffset] = _self00 * _t0 + _self20 * _t1;
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self20 * _t0 - _self00 * _t1;
        dest[destOffset + 3] = _self01 * _t0 + _self21 * _t1;
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = _self21 * _t0 - _self01 * _t1;
        dest[destOffset + 6] = _self02 * _t0 + _self22 * _t1;
        dest[destOffset + 7] = _self12;
        dest[destOffset + 8] = _self22 * _t0 - _self02 * _t1;
        return dest;
    }

    /** {@link #preRotateY(float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preRotateY(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preRotateY_unsafe(dest, destOffset, src, srcOffset, angle);
        return Float3x3OpsKernelsTypedBuffer.preRotateY_api(dest, destOffset, src, srcOffset, angle);
    }

    /** {@link #preRotateY(float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preRotateY(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preRotateY_unsafe(dest, destOffset, src, srcOffset, angle);
        return Float3x3OpsKernelsByteBuffer.preRotateY_api(dest, destOffset, src, srcOffset, angle);
    }

    /** {@link #preRotateY(float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preRotateY(long dest, long src, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.preRotateY_unsafe(dest, src, angle);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Pre-multiply a rotation of {@code angle} radians about the Z axis onto this matrix and store
     * the result in {@code dest}.
     * <p>
     * The result is {@code R * M}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code R * M * v}, {@code R} acts last.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param angle the angle in radians
     * @return {@code dest}
     */
    public static float[] preRotateZ(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        return Float3x3Ops.preRotate(dest, destOffset, src, srcOffset, angle);
    }

    /** {@link #preRotateZ(float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preRotateZ(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preRotate_unsafe(dest, destOffset, src, srcOffset, angle);
        return Float3x3OpsKernelsTypedBuffer.preRotate_api(dest, destOffset, src, srcOffset, angle);
    }

    /** {@link #preRotateZ(float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preRotateZ(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preRotate_unsafe(dest, destOffset, src, srcOffset, angle);
        return Float3x3OpsKernelsByteBuffer.preRotate_api(dest, destOffset, src, srcOffset, angle);
    }

    /** {@link #preRotateZ(float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preRotateZ(long dest, long src, float angle) {
        return Float3x3Ops.preRotate(dest, src, angle);
    }

    /**
     * Pre-multiply a scaling by ({@code vX}, {@code vY}) onto this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code S * M}, where {@code M} is this matrix and {@code S} is the scaling. In
     * {@code S * M * v}, {@code S} acts last.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param vX the {@code x} component of the vector {@code (vX, vY)}
     * @param vY the {@code y} component of the vector {@code (vX, vY)}
     * @return {@code dest}
     */
    public static float[] preScale(float[] dest, int destOffset, float[] src, int srcOffset, float vX, float vY) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            float _eself1 = src[srcOffset + _lo + 1];
            float _eself2 = src[srcOffset + _lo + 2];
            dest[destOffset + _lo] = src[srcOffset + _lo] * vX;
            dest[destOffset + _lo + 1] = _eself1 * vY;
            dest[destOffset + _lo + 2] = _eself2;
        }
        return dest;
    }

    /** {@link #preScale(float[], int, float[], int, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preScale(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preScale_unsafe(dest, destOffset, src, srcOffset, vX, vY);
        return Float3x3OpsKernelsTypedBuffer.preScale_api(dest, destOffset, src, srcOffset, vX, vY);
    }

    /** {@link #preScale(float[], int, float[], int, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preScale(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preScale_unsafe(dest, destOffset, src, srcOffset, vX, vY);
        return Float3x3OpsKernelsByteBuffer.preScale_api(dest, destOffset, src, srcOffset, vX, vY);
    }

    /** {@link #preScale(float[], int, float[], int, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preScale(long dest, long src, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.preScale_unsafe(dest, src, vX, vY);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Pre-multiply a scaling by {@code v} onto this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code S * M}, where {@code M} is this matrix and {@code S} is the scaling. In
     * {@code S * M * p}, {@code S} acts last.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param v the storage holding the scale factors
     * @param vOffset the element index in {@code v} at which the vector starts
     * @return {@code dest}
     */
    public static float[] preScale(float[] dest, int destOffset, float[] src, int srcOffset, float[] v, int vOffset) {
        float _vx = v[vOffset];
        float _vy = v[vOffset + 1];
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            float _eself1 = src[srcOffset + _lo + 1];
            float _eself2 = src[srcOffset + _lo + 2];
            dest[destOffset + _lo] = src[srcOffset + _lo] * _vx;
            dest[destOffset + _lo + 1] = _eself1 * _vy;
            dest[destOffset + _lo + 2] = _eself2;
        }
        return dest;
    }

    /** {@link #preScale(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preScale(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preScale_unsafe(dest, destOffset, src, srcOffset, v, vOffset);
        return Float3x3OpsKernelsTypedBuffer.preScale_api(dest, destOffset, src, srcOffset, v, vOffset);
    }

    /** {@link #preScale(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preScale(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preScale_unsafe(dest, destOffset, src, srcOffset, v, vOffset);
        return Float3x3OpsKernelsByteBuffer.preScale_api(dest, destOffset, src, srcOffset, v, vOffset);
    }

    /** {@link #preScale(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preScale(long dest, long src, long v) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.preScale_unsafe(dest, src, v);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Pre-multiply a scaling by {@code s} of the x and y axes only (the 2D homogeneous
     * {@code diag(s, s, 1)}: the third row and column are left unscaled) onto this matrix and store
     * the result in {@code dest}.
     * <p>
     * The result is {@code S * M}, where {@code M} is this matrix and {@code S} is the scaling. In
     * {@code S * M * v}, {@code S} acts last.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param s the uniform scale factor
     * @return {@code dest}
     */
    public static float[] preScale(float[] dest, int destOffset, float[] src, int srcOffset, float s) {
        for (int _l = 0; _l < 3; _l++) {
            int _lo = _l * 3;
            float _eself1 = src[srcOffset + _lo + 1];
            float _eself2 = src[srcOffset + _lo + 2];
            dest[destOffset + _lo] = s * src[srcOffset + _lo];
            dest[destOffset + _lo + 1] = s * _eself1;
            dest[destOffset + _lo + 2] = _eself2;
        }
        return dest;
    }

    /** {@link #preScale(float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preScale(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float s) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preScale_unsafe(dest, destOffset, src, srcOffset, s);
        return Float3x3OpsKernelsTypedBuffer.preScale_api(dest, destOffset, src, srcOffset, s);
    }

    /** {@link #preScale(float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preScale(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float s) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preScale_unsafe(dest, destOffset, src, srcOffset, s);
        return Float3x3OpsKernelsByteBuffer.preScale_api(dest, destOffset, src, srcOffset, s);
    }

    /** {@link #preScale(float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preScale(long dest, long src, float s) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.preScale_unsafe(dest, src, s);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Pre-multiply a scaling by {@code s} of the x and y axes only (the 2D homogeneous
     * {@code diag(s, s, 1)}: the third row and column are left unscaled) about the pivot point
     * ({@code pivotX}, {@code pivotY}) onto this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code S * M}, where {@code M} is this matrix and {@code S} is the scaling. In
     * {@code S * M * v}, {@code S} acts last.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param s the uniform scale factor
     * @param pivotX the {@code x} component of the vector {@code (pivotX, pivotY)}
     * @param pivotY the {@code y} component of the vector {@code (pivotX, pivotY)}
     * @return {@code dest}
     */
    public static float[] preScaleAround(float[] dest, int destOffset, float[] src, int srcOffset, float s, float pivotX, float pivotY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_mulAdd(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = 1.0f - s;
        float _t1 = pivotX * _t0;
        float _t2 = pivotY * _t0;
        dest[destOffset] = java.lang.Math.fma(s, src[srcOffset], _self20 * _t1);
        dest[destOffset + 1] = java.lang.Math.fma(s, _self10, _self20 * _t2);
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = java.lang.Math.fma(s, _self01, _self21 * _t1);
        dest[destOffset + 4] = java.lang.Math.fma(s, _self11, _self21 * _t2);
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = java.lang.Math.fma(s, _self02, _self22 * _t1);
        dest[destOffset + 7] = java.lang.Math.fma(s, _self12, _self22 * _t2);
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@code preScaleAround} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] preScaleAround_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float s, float pivotX, float pivotY) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = 1.0f - s;
        float _t1 = pivotX * _t0;
        float _t2 = pivotY * _t0;
        dest[destOffset] = s * src[srcOffset] + _self20 * _t1;
        dest[destOffset + 1] = s * _self10 + _self20 * _t2;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = s * _self01 + _self21 * _t1;
        dest[destOffset + 4] = s * _self11 + _self21 * _t2;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = s * _self02 + _self22 * _t1;
        dest[destOffset + 7] = s * _self12 + _self22 * _t2;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@link #preScaleAround(float[], int, float[], int, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preScaleAround(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float s, float pivotX, float pivotY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preScaleAround_unsafe(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
        return Float3x3OpsKernelsTypedBuffer.preScaleAround_api(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
    }

    /** {@link #preScaleAround(float[], int, float[], int, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preScaleAround(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float s, float pivotX, float pivotY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preScaleAround_unsafe(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
        return Float3x3OpsKernelsByteBuffer.preScaleAround_api(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
    }

    /** {@link #preScaleAround(float[], int, float[], int, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preScaleAround(long dest, long src, float s, float pivotX, float pivotY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.preScaleAround_unsafe(dest, src, s, pivotX, pivotY);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Pre-multiply a scaling by {@code s} of the x and y axes only (the 2D homogeneous
     * {@code diag(s, s, 1)}: the third row and column are left unscaled) about the pivot point
     * {@code pivot} onto this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code S * M}, where {@code M} is this matrix and {@code S} is the scaling. In
     * {@code S * M * v}, {@code S} acts last.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param pivot the storage holding the pivot point
     * @param pivotOffset the element index in {@code pivot} at which the vector starts
     * @param s the uniform scale factor
     * @return {@code dest}
     */
    public static float[] preScaleAround(float[] dest, int destOffset, float[] src, int srcOffset, float[] pivot, int pivotOffset, float s) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = 1.0f - s;
        float _t1 = pivot[pivotOffset] * _t0;
        float _t2 = pivot[pivotOffset + 1] * _t0;
        dest[destOffset] = java.lang.Math.fma(s, src[srcOffset], _self20 * _t1);
        dest[destOffset + 1] = java.lang.Math.fma(s, _self10, _self20 * _t2);
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = java.lang.Math.fma(s, _self01, _self21 * _t1);
        dest[destOffset + 4] = java.lang.Math.fma(s, _self11, _self21 * _t2);
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = java.lang.Math.fma(s, _self02, _self22 * _t1);
        dest[destOffset + 7] = java.lang.Math.fma(s, _self12, _self22 * _t2);
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@code preScaleAround} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] preScaleAround_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] pivot, int pivotOffset, float s) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = 1.0f - s;
        float _t1 = pivot[pivotOffset] * _t0;
        float _t2 = pivot[pivotOffset + 1] * _t0;
        dest[destOffset] = s * src[srcOffset] + _self20 * _t1;
        dest[destOffset + 1] = s * _self10 + _self20 * _t2;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = s * _self01 + _self21 * _t1;
        dest[destOffset + 4] = s * _self11 + _self21 * _t2;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = s * _self02 + _self22 * _t1;
        dest[destOffset + 7] = s * _self12 + _self22 * _t2;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@link #preScaleAround(float[], int, float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preScaleAround(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer pivot, int pivotOffset, float s) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && pivot.isDirect() && pivot.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preScaleAround_unsafe(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
        return Float3x3OpsKernelsTypedBuffer.preScaleAround_api(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
    }

    /** {@link #preScaleAround(float[], int, float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preScaleAround(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, float s) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && pivot.isDirect() && pivot.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preScaleAround_unsafe(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
        return Float3x3OpsKernelsByteBuffer.preScaleAround_api(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
    }

    /** {@link #preScaleAround(float[], int, float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preScaleAround(long dest, long src, long pivot, float s) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.preScaleAround_unsafe(dest, src, pivot, s);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Pre-multiply a scaling by ({@code sX}, {@code sY}) about the pivot point ({@code pivotX},
     * {@code pivotY}) onto this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code S * M}, where {@code M} is this matrix and {@code S} is the scaling. In
     * {@code S * M * v}, {@code S} acts last.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param sX the {@code x} component of the vector {@code (sX, sY)}
     * @param sY the {@code y} component of the vector {@code (sX, sY)}
     * @param pivotX the {@code x} component of the vector {@code (pivotX, pivotY)}
     * @param pivotY the {@code y} component of the vector {@code (pivotX, pivotY)}
     * @return {@code dest}
     */
    public static float[] preScaleAround(float[] dest, int destOffset, float[] src, int srcOffset, float sX, float sY, float pivotX, float pivotY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_mulAdd(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t2 = java.lang.Math.fma(-pivotX, sX, pivotX);
        float _t3 = java.lang.Math.fma(-pivotY, sY, pivotY);
        dest[destOffset] = java.lang.Math.fma(sX, src[srcOffset], _self20 * _t2);
        dest[destOffset + 1] = java.lang.Math.fma(sY, _self10, _self20 * _t3);
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = java.lang.Math.fma(sX, _self01, _self21 * _t2);
        dest[destOffset + 4] = java.lang.Math.fma(sY, _self11, _self21 * _t3);
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = java.lang.Math.fma(sX, _self02, _self22 * _t2);
        dest[destOffset + 7] = java.lang.Math.fma(sY, _self12, _self22 * _t3);
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@code preScaleAround} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] preScaleAround_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float sX, float sY, float pivotX, float pivotY) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t2 = pivotX * (1 - sX);
        float _t3 = pivotY * (1 - sY);
        dest[destOffset] = sX * src[srcOffset] + _self20 * _t2;
        dest[destOffset + 1] = sY * _self10 + _self20 * _t3;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = sX * _self01 + _self21 * _t2;
        dest[destOffset + 4] = sY * _self11 + _self21 * _t3;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = sX * _self02 + _self22 * _t2;
        dest[destOffset + 7] = sY * _self12 + _self22 * _t3;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@link #preScaleAround(float[], int, float[], int, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preScaleAround(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float sX, float sY, float pivotX, float pivotY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preScaleAround_unsafe(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
        return Float3x3OpsKernelsTypedBuffer.preScaleAround_api(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
    }

    /** {@link #preScaleAround(float[], int, float[], int, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preScaleAround(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float sX, float sY, float pivotX, float pivotY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preScaleAround_unsafe(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
        return Float3x3OpsKernelsByteBuffer.preScaleAround_api(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
    }

    /** {@link #preScaleAround(float[], int, float[], int, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preScaleAround(long dest, long src, float sX, float sY, float pivotX, float pivotY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.preScaleAround_unsafe(dest, src, sX, sY, pivotX, pivotY);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Pre-multiply a scaling by {@code s} about the pivot point {@code pivot} onto this matrix and
     * store the result in {@code dest}.
     * <p>
     * The result is {@code S * M}, where {@code M} is this matrix and {@code S} is the scaling. In
     * {@code S * M * v}, {@code S} acts last.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param s the storage holding the scale factors
     * @param sOffset the element index in {@code s} at which the vector starts
     * @param pivot the storage holding the pivot point
     * @param pivotOffset the element index in {@code pivot} at which the vector starts
     * @return {@code dest}
     */
    public static float[] preScaleAround(float[] dest, int destOffset, float[] src, int srcOffset, float[] s, int sOffset, float[] pivot, int pivotOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preScaleAround_mulAdd(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        float _sx = s[sOffset];
        float _sy = s[sOffset + 1];
        float _pivotx = pivot[pivotOffset];
        float _pivoty = pivot[pivotOffset + 1];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t2 = java.lang.Math.fma(-_pivotx, _sx, _pivotx);
        float _t3 = java.lang.Math.fma(-_pivoty, _sy, _pivoty);
        dest[destOffset] = java.lang.Math.fma(_sx, src[srcOffset], _self20 * _t2);
        dest[destOffset + 1] = java.lang.Math.fma(_sy, _self10, _self20 * _t3);
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = java.lang.Math.fma(_sx, _self01, _self21 * _t2);
        dest[destOffset + 4] = java.lang.Math.fma(_sy, _self11, _self21 * _t3);
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = java.lang.Math.fma(_sx, _self02, _self22 * _t2);
        dest[destOffset + 7] = java.lang.Math.fma(_sy, _self12, _self22 * _t3);
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@code preScaleAround} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] preScaleAround_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] s, int sOffset, float[] pivot, int pivotOffset) {
        float _sx = s[sOffset];
        float _sy = s[sOffset + 1];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t2 = pivot[pivotOffset] * (1 - _sx);
        float _t3 = pivot[pivotOffset + 1] * (1 - _sy);
        dest[destOffset] = _sx * src[srcOffset] + _self20 * _t2;
        dest[destOffset + 1] = _sy * _self10 + _self20 * _t3;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = _sx * _self01 + _self21 * _t2;
        dest[destOffset + 4] = _sy * _self11 + _self21 * _t3;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = _sx * _self02 + _self22 * _t2;
        dest[destOffset + 7] = _sy * _self12 + _self22 * _t3;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@link #preScaleAround(float[], int, float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preScaleAround(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer s, int sOffset, java.nio.FloatBuffer pivot, int pivotOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && s.isDirect() && s.order() == java.nio.ByteOrder.nativeOrder() && pivot.isDirect() && pivot.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preScaleAround_unsafe(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        return Float3x3OpsKernelsTypedBuffer.preScaleAround_api(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
    }

    /** {@link #preScaleAround(float[], int, float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preScaleAround(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer s, int sOffset, java.nio.ByteBuffer pivot, int pivotOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && s.isDirect() && s.order() == java.nio.ByteOrder.nativeOrder() && pivot.isDirect() && pivot.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preScaleAround_unsafe(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        return Float3x3OpsKernelsByteBuffer.preScaleAround_api(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
    }

    /** {@link #preScaleAround(float[], int, float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preScaleAround(long dest, long src, long s, long pivot) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.preScaleAround_unsafe(dest, src, s, pivot);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Pre-multiply a translation by ({@code vX}, {@code vY}) onto this matrix and store the result
     * in {@code dest}.
     * <p>
     * The result is {@code T * M}, where {@code M} is this matrix and {@code T} is the translation.
     * In {@code T * M * v}, {@code T} acts last.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param vX the {@code x} component of the vector {@code (vX, vY)}
     * @param vY the {@code y} component of the vector {@code (vX, vY)}
     * @return {@code dest}
     */
    public static float[] preTranslate(float[] dest, int destOffset, float[] src, int srcOffset, float vX, float vY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 3;
                float _eself1 = src[srcOffset + _lo + 1];
                float _eself2 = src[srcOffset + _lo + 2];
                dest[destOffset + _lo] = java.lang.Math.fma(_eself2, vX, src[srcOffset + _lo]);
                dest[destOffset + _lo + 1] = java.lang.Math.fma(_eself2, vY, _eself1);
                dest[destOffset + _lo + 2] = _eself2;
            }
            return dest;
        } else {
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 3;
                float _eself1 = src[srcOffset + _lo + 1];
                float _eself2 = src[srcOffset + _lo + 2];
                dest[destOffset + _lo] = _eself2 * vX + src[srcOffset + _lo];
                dest[destOffset + _lo + 1] = _eself2 * vY + _eself1;
                dest[destOffset + _lo + 2] = _eself2;
            }
            return dest;
        }
    }

    /** {@link #preTranslate(float[], int, float[], int, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preTranslate(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preTranslate_unsafe(dest, destOffset, src, srcOffset, vX, vY);
        return Float3x3OpsKernelsTypedBuffer.preTranslate_api(dest, destOffset, src, srcOffset, vX, vY);
    }

    /** {@link #preTranslate(float[], int, float[], int, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preTranslate(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preTranslate_unsafe(dest, destOffset, src, srcOffset, vX, vY);
        return Float3x3OpsKernelsByteBuffer.preTranslate_api(dest, destOffset, src, srcOffset, vX, vY);
    }

    /** {@link #preTranslate(float[], int, float[], int, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preTranslate(long dest, long src, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.preTranslate_unsafe(dest, src, vX, vY);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Pre-multiply a translation by {@code v} onto this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code T * M}, where {@code M} is this matrix and {@code T} is the translation.
     * In {@code T * M * p}, {@code T} acts last.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param v the storage holding the translation offsets
     * @param vOffset the element index in {@code v} at which the vector starts
     * @return {@code dest}
     */
    public static float[] preTranslate(float[] dest, int destOffset, float[] src, int srcOffset, float[] v, int vOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _vx = v[vOffset];
            float _vy = v[vOffset + 1];
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 3;
                float _eself1 = src[srcOffset + _lo + 1];
                float _eself2 = src[srcOffset + _lo + 2];
                dest[destOffset + _lo] = java.lang.Math.fma(_eself2, _vx, src[srcOffset + _lo]);
                dest[destOffset + _lo + 1] = java.lang.Math.fma(_eself2, _vy, _eself1);
                dest[destOffset + _lo + 2] = _eself2;
            }
            return dest;
        } else {
            float _vx = v[vOffset];
            float _vy = v[vOffset + 1];
            for (int _l = 0; _l < 3; _l++) {
                int _lo = _l * 3;
                float _eself1 = src[srcOffset + _lo + 1];
                float _eself2 = src[srcOffset + _lo + 2];
                dest[destOffset + _lo] = _eself2 * _vx + src[srcOffset + _lo];
                dest[destOffset + _lo + 1] = _eself2 * _vy + _eself1;
                dest[destOffset + _lo + 2] = _eself2;
            }
            return dest;
        }
    }

    /** {@link #preTranslate(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer preTranslate(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.preTranslate_unsafe(dest, destOffset, src, srcOffset, v, vOffset);
        return Float3x3OpsKernelsTypedBuffer.preTranslate_api(dest, destOffset, src, srcOffset, v, vOffset);
    }

    /** {@link #preTranslate(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer preTranslate(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.preTranslate_unsafe(dest, destOffset, src, srcOffset, v, vOffset);
        return Float3x3OpsKernelsByteBuffer.preTranslate_api(dest, destOffset, src, srcOffset, v, vOffset);
    }

    /** {@link #preTranslate(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long preTranslate(long dest, long src, long v) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.preTranslate_unsafe(dest, src, v);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation by {@code angle} to this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param angle the angle in radians
     * @return {@code dest}
     */
    public static float[] rotate(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotate_mulAdd(dest, destOffset, src, srcOffset, angle);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        dest[destOffset] = java.lang.Math.fma(_self00, _t0, _self01 * _t1);
        dest[destOffset + 1] = java.lang.Math.fma(_self10, _t0, _self11 * _t1);
        dest[destOffset + 2] = java.lang.Math.fma(_self20, _t0, _self21 * _t1);
        dest[destOffset + 3] = java.lang.Math.fma(_self01, _t0, -(_self00 * _t1));
        dest[destOffset + 4] = java.lang.Math.fma(_self11, _t0, -(_self10 * _t1));
        dest[destOffset + 5] = java.lang.Math.fma(_self21, _t0, -(_self20 * _t1));
        dest[destOffset + 6] = _self02;
        dest[destOffset + 7] = _self12;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@code rotate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] rotate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        dest[destOffset] = _self00 * _t0 + _self01 * _t1;
        dest[destOffset + 1] = _self10 * _t0 + _self11 * _t1;
        dest[destOffset + 2] = _self20 * _t0 + _self21 * _t1;
        dest[destOffset + 3] = _self01 * _t0 - _self00 * _t1;
        dest[destOffset + 4] = _self11 * _t0 - _self10 * _t1;
        dest[destOffset + 5] = _self21 * _t0 - _self20 * _t1;
        dest[destOffset + 6] = _self02;
        dest[destOffset + 7] = _self12;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@link #rotate(float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotate(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotate_unsafe(dest, destOffset, src, srcOffset, angle);
        return Float3x3OpsKernelsTypedBuffer.rotate_api(dest, destOffset, src, srcOffset, angle);
    }

    /** {@link #rotate(float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotate(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotate_unsafe(dest, destOffset, src, srcOffset, angle);
        return Float3x3OpsKernelsByteBuffer.rotate_api(dest, destOffset, src, srcOffset, angle);
    }

    /** {@link #rotate(float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotate(long dest, long src, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotate_unsafe(dest, src, angle);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply the rotation {@code angle} about the pivot point ({@code pivotX}, {@code pivotY}) to
     * this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * The pivot sandwich {@code translate(pivot) * R * translate(-pivot)} is evaluated so that its
     * translation part, {@code pivot - R * pivot}, keeps its accuracy for pivots far from the
     * origin.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param angle the angle in radians
     * @param pivotX the {@code x} component of the vector {@code (pivotX, pivotY)}
     * @param pivotY the {@code y} component of the vector {@code (pivotX, pivotY)}
     * @return {@code dest}
     */
    public static float[] rotateAround(float[] dest, int destOffset, float[] src, int srcOffset, float angle, float pivotX, float pivotY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateAround_fma(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
        return rotateAround_mulAdd(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
    }

    /** {@code rotateAround} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] rotateAround_fma(float[] dest, int destOffset, float[] src, int srcOffset, float angle, float pivotX, float pivotY) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _t9 = _t0 > 0.0f ? _t1 * _t1 / (1.0f + _t0) : 1.0f - _t0;
        float _t10 = java.lang.Math.fma(pivotX, _t9, pivotY * _t1);
        float _t11 = java.lang.Math.fma(pivotY, _t9, -(pivotX * _t1));
        dest[destOffset] = java.lang.Math.fma(_self00, _t0, _self01 * _t1);
        dest[destOffset + 1] = java.lang.Math.fma(_self10, _t0, _self11 * _t1);
        dest[destOffset + 2] = java.lang.Math.fma(_self20, _t0, _self21 * _t1);
        dest[destOffset + 3] = java.lang.Math.fma(_self01, _t0, -(_self00 * _t1));
        dest[destOffset + 4] = java.lang.Math.fma(_self11, _t0, -(_self10 * _t1));
        dest[destOffset + 5] = java.lang.Math.fma(_self21, _t0, -(_self20 * _t1));
        dest[destOffset + 6] = java.lang.Math.fma(_self00, _t10, java.lang.Math.fma(_self01, _t11, _self02));
        dest[destOffset + 7] = java.lang.Math.fma(_self10, _t10, java.lang.Math.fma(_self11, _t11, _self12));
        dest[destOffset + 8] = java.lang.Math.fma(_self20, _t10, java.lang.Math.fma(_self21, _t11, _self22));
        return dest;
    }

    /** {@code rotateAround} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] rotateAround_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angle, float pivotX, float pivotY) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _t9 = _t0 > 0.0f ? _t1 * _t1 / (1.0f + _t0) : 1.0f - _t0;
        float _t10 = pivotX * _t9 + pivotY * _t1;
        float _t11 = pivotY * _t9 - pivotX * _t1;
        dest[destOffset] = _self00 * _t0 + _self01 * _t1;
        dest[destOffset + 1] = _self10 * _t0 + _self11 * _t1;
        dest[destOffset + 2] = _self20 * _t0 + _self21 * _t1;
        dest[destOffset + 3] = _self01 * _t0 - _self00 * _t1;
        dest[destOffset + 4] = _self11 * _t0 - _self10 * _t1;
        dest[destOffset + 5] = _self21 * _t0 - _self20 * _t1;
        dest[destOffset + 6] = _self00 * _t10 + (_self01 * _t11 + _self02);
        dest[destOffset + 7] = _self10 * _t10 + (_self11 * _t11 + _self12);
        dest[destOffset + 8] = _self20 * _t10 + (_self21 * _t11 + _self22);
        return dest;
    }

    /** {@link #rotateAround(float[], int, float[], int, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateAround(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float angle, float pivotX, float pivotY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateAround_unsafe(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
        return Float3x3OpsKernelsTypedBuffer.rotateAround_api(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
    }

    /** {@link #rotateAround(float[], int, float[], int, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateAround(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float angle, float pivotX, float pivotY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateAround_unsafe(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
        return Float3x3OpsKernelsByteBuffer.rotateAround_api(dest, destOffset, src, srcOffset, angle, pivotX, pivotY);
    }

    /** {@link #rotateAround(float[], int, float[], int, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateAround(long dest, long src, float angle, float pivotX, float pivotY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateAround_unsafe(dest, src, angle, pivotX, pivotY);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply the rotation {@code angle} about the pivot point {@code pivot} to this matrix and store
     * the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * The pivot sandwich {@code translate(pivot) * R * translate(-pivot)} is evaluated so that its
     * translation part, {@code pivot - R * pivot}, keeps its accuracy for pivots far from the
     * origin.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param pivot the storage holding the pivot point
     * @param pivotOffset the element index in {@code pivot} at which the vector starts
     * @param angle the angle in radians
     * @return {@code dest}
     */
    public static float[] rotateAround(float[] dest, int destOffset, float[] src, int srcOffset, float[] pivot, int pivotOffset, float angle) {
        return rotateAround(dest, destOffset, src, srcOffset, angle, pivot[pivotOffset], pivot[pivotOffset + 1]);
    }

    /** {@link #rotateAround(float[], int, float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateAround(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer pivot, int pivotOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && pivot.isDirect() && pivot.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateAround_unsafe(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
        return Float3x3OpsKernelsTypedBuffer.rotateAround_api(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
    }

    /** {@link #rotateAround(float[], int, float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateAround(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && pivot.isDirect() && pivot.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateAround_unsafe(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
        return Float3x3OpsKernelsByteBuffer.rotateAround_api(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
    }

    /** {@link #rotateAround(float[], int, float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateAround(long dest, long src, long pivot, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateAround_unsafe(dest, src, pivot, angle);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of {@code angle} radians about the axis ({@code axisX}, {@code axisY},
     * {@code axisZ}) to this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: {@code (axisX, axisY, axisZ)} must have unit length; the elements accessed must
     * lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param angle the angle in radians
     * @param axisX the {@code x} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisY the {@code y} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisZ the {@code z} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @return {@code dest}
     */
    public static float[] rotateAxis(float[] dest, int destOffset, float[] src, int srcOffset, float angle, float axisX, float axisY, float axisZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxis_mulAdd(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t8 = axisY * _t1;
        float _t9 = axisZ * _t1;
        float _t10 = axisX * _t1;
        float _t14 = java.lang.Math.fma(-axisX, _t0, axisX);
        float _t15 = java.lang.Math.fma(-axisY, _t0, axisY);
        float _t17 = java.lang.Math.fma(axisX, _t14, _t0);
        float _t20 = java.lang.Math.fma(axisY, _t14, _t9);
        float _t23 = java.lang.Math.fma(axisZ, _t14, -_t8);
        dest[destOffset] = java.lang.Math.fma(_self02, _t23, java.lang.Math.fma(_self00, _t17, _self01 * _t20));
        return rotateAxis_scceef554_1_fma(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t17, java.lang.Math.fma(axisY, _t15, _t0), java.lang.Math.fma(axisZ, java.lang.Math.fma(-axisZ, _t0, axisZ), _t0), _t20, java.lang.Math.fma(axisZ, _t15, _t10), java.lang.Math.fma(axisZ, _t14, _t8), _t23, java.lang.Math.fma(axisY, _t14, -_t9), java.lang.Math.fma(axisZ, _t15, -_t10));
    }

    /** {@code rotateAxis} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] rotateAxis_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angle, float axisX, float axisY, float axisZ) {
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t8 = axisY * _t1;
        float _t9 = axisZ * _t1;
        float _t10 = axisX * _t1;
        float _t14 = axisX * (1 - _t0);
        float _t15 = axisY * (1 - _t0);
        float _t17 = axisX * _t14 + _t0;
        float _t20 = axisY * _t14 + _t9;
        float _t23 = axisZ * _t14 - _t8;
        dest[destOffset] = _self02 * _t23 + (_self00 * _t17 + _self01 * _t20);
        return rotateAxis_scceef554_1_mulAdd(dest, destOffset, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t17, axisY * _t15 + _t0, axisZ * (axisZ * (1 - _t0)) + _t0, _t20, axisZ * _t15 + _t10, axisZ * _t14 + _t8, _t23, axisY * _t14 - _t9, axisZ * _t15 - _t10);
    }

    /** Piece 2 of {@code rotateAxis}, split to fit the inline budget; reached only through it. */
    private static float[] rotateAxis_scceef554_1_fma(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t24, float _t25) {
        dest[destOffset + 1] = java.lang.Math.fma(_self12, _t23, java.lang.Math.fma(_self10, _t17, _self11 * _t20));
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _t23, java.lang.Math.fma(_self20, _t17, _self21 * _t20));
        dest[destOffset + 3] = java.lang.Math.fma(_self02, _t21, java.lang.Math.fma(_self00, _t24, _self01 * _t18));
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t21, java.lang.Math.fma(_self10, _t24, _self11 * _t18));
        dest[destOffset + 5] = java.lang.Math.fma(_self22, _t21, java.lang.Math.fma(_self20, _t24, _self21 * _t18));
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t22, _self01 * _t25));
        dest[destOffset + 7] = java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t22, _self11 * _t25));
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t22, _self21 * _t25));
        return dest;
    }

    /** Piece 2 of {@code rotateAxis}, split to fit the inline budget; reached only through it. */
    private static float[] rotateAxis_scceef554_1_mulAdd(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t24, float _t25) {
        dest[destOffset + 1] = _self12 * _t23 + (_self10 * _t17 + _self11 * _t20);
        dest[destOffset + 2] = _self22 * _t23 + (_self20 * _t17 + _self21 * _t20);
        dest[destOffset + 3] = _self02 * _t21 + (_self00 * _t24 + _self01 * _t18);
        dest[destOffset + 4] = _self12 * _t21 + (_self10 * _t24 + _self11 * _t18);
        dest[destOffset + 5] = _self22 * _t21 + (_self20 * _t24 + _self21 * _t18);
        dest[destOffset + 6] = _self02 * _t19 + (_self00 * _t22 + _self01 * _t25);
        dest[destOffset + 7] = _self12 * _t19 + (_self10 * _t22 + _self11 * _t25);
        dest[destOffset + 8] = _self22 * _t19 + (_self20 * _t22 + _self21 * _t25);
        return dest;
    }

    /** {@link #rotateAxis(float[], int, float[], int, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateAxis(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float angle, float axisX, float axisY, float axisZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateAxis_unsafe(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        return Float3x3OpsKernelsTypedBuffer.rotateAxis_api(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
    }

    /** {@link #rotateAxis(float[], int, float[], int, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateAxis(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float angle, float axisX, float axisY, float axisZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateAxis_unsafe(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
        return Float3x3OpsKernelsByteBuffer.rotateAxis_api(dest, destOffset, src, srcOffset, angle, axisX, axisY, axisZ);
    }

    /** {@link #rotateAxis(float[], int, float[], int, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateAxis(long dest, long src, float angle, float axisX, float axisY, float axisZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateAxis_unsafe(dest, src, angle, axisX, axisY, axisZ);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of {@code angle} radians about the axis {@code axis} to this matrix and
     * store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: {@code axis} must have unit length; the elements accessed must lie within the
     * given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param axis the storage holding the rotation axis
     * @param axisOffset the element index in {@code axis} at which the vector starts
     * @param angle the angle in radians
     * @return {@code dest}
     */
    public static float[] rotateAxis(float[] dest, int destOffset, float[] src, int srcOffset, float[] axis, int axisOffset, float angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateAxis_mulAdd(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _axisx = axis[axisOffset];
        float _axisy = axis[axisOffset + 1];
        float _axisz = axis[axisOffset + 2];
        float _t8 = _axisy * _t1;
        float _t9 = _axisz * _t1;
        float _t10 = _axisx * _t1;
        float _t14 = java.lang.Math.fma(-_axisx, _t0, _axisx);
        float _t15 = java.lang.Math.fma(-_axisy, _t0, _axisy);
        return rotateAxis_sc9b04762_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], java.lang.Math.fma(_axisx, _t14, _t0), java.lang.Math.fma(_axisy, _t15, _t0), java.lang.Math.fma(_axisz, java.lang.Math.fma(-_axisz, _t0, _axisz), _t0), java.lang.Math.fma(_axisy, _t14, _t9), java.lang.Math.fma(_axisz, _t15, _t10), java.lang.Math.fma(_axisz, _t14, _t8), java.lang.Math.fma(_axisz, _t14, -_t8), java.lang.Math.fma(_axisy, _t14, -_t9), java.lang.Math.fma(_axisz, _t15, -_t10));
    }

    /** {@code rotateAxis} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] rotateAxis_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] axis, int axisOffset, float angle) {
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        float _axisx = axis[axisOffset];
        float _axisy = axis[axisOffset + 1];
        float _axisz = axis[axisOffset + 2];
        float _t8 = _axisy * _t1;
        float _t9 = _axisz * _t1;
        float _t10 = _axisx * _t1;
        float _t14 = _axisx * (1 - _t0);
        float _t15 = _axisy * (1 - _t0);
        return rotateAxis_sc9b04762_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], _axisx * _t14 + _t0, _axisy * _t15 + _t0, _axisz * (_axisz * (1 - _t0)) + _t0, _axisy * _t14 + _t9, _axisz * _t15 + _t10, _axisz * _t14 + _t8, _axisz * _t14 - _t8, _axisy * _t14 - _t9, _axisz * _t15 - _t10);
    }

    /** Piece 2 of {@code rotateAxis}, split to fit the inline budget; reached only through it. */
    private static float[] rotateAxis_sc9b04762_1_fma(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t24, float _t25) {
        dest[destOffset] = java.lang.Math.fma(_self02, _t23, java.lang.Math.fma(_self00, _t17, _self01 * _t20));
        dest[destOffset + 1] = java.lang.Math.fma(_self12, _t23, java.lang.Math.fma(_self10, _t17, _self11 * _t20));
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _t23, java.lang.Math.fma(_self20, _t17, _self21 * _t20));
        dest[destOffset + 3] = java.lang.Math.fma(_self02, _t21, java.lang.Math.fma(_self00, _t24, _self01 * _t18));
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t21, java.lang.Math.fma(_self10, _t24, _self11 * _t18));
        dest[destOffset + 5] = java.lang.Math.fma(_self22, _t21, java.lang.Math.fma(_self20, _t24, _self21 * _t18));
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t19, java.lang.Math.fma(_self00, _t22, _self01 * _t25));
        dest[destOffset + 7] = java.lang.Math.fma(_self12, _t19, java.lang.Math.fma(_self10, _t22, _self11 * _t25));
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t19, java.lang.Math.fma(_self20, _t22, _self21 * _t25));
        return dest;
    }

    /** Piece 2 of {@code rotateAxis}, split to fit the inline budget; reached only through it. */
    private static float[] rotateAxis_sc9b04762_1_mulAdd(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t17, float _t18, float _t19, float _t20, float _t21, float _t22, float _t23, float _t24, float _t25) {
        dest[destOffset] = _self02 * _t23 + (_self00 * _t17 + _self01 * _t20);
        dest[destOffset + 1] = _self12 * _t23 + (_self10 * _t17 + _self11 * _t20);
        dest[destOffset + 2] = _self22 * _t23 + (_self20 * _t17 + _self21 * _t20);
        dest[destOffset + 3] = _self02 * _t21 + (_self00 * _t24 + _self01 * _t18);
        dest[destOffset + 4] = _self12 * _t21 + (_self10 * _t24 + _self11 * _t18);
        dest[destOffset + 5] = _self22 * _t21 + (_self20 * _t24 + _self21 * _t18);
        dest[destOffset + 6] = _self02 * _t19 + (_self00 * _t22 + _self01 * _t25);
        dest[destOffset + 7] = _self12 * _t19 + (_self10 * _t22 + _self11 * _t25);
        dest[destOffset + 8] = _self22 * _t19 + (_self20 * _t22 + _self21 * _t25);
        return dest;
    }

    /** {@link #rotateAxis(float[], int, float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateAxis(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer axis, int axisOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && axis.isDirect() && axis.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateAxis_unsafe(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        return Float3x3OpsKernelsTypedBuffer.rotateAxis_api(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
    }

    /** {@link #rotateAxis(float[], int, float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateAxis(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer axis, int axisOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && axis.isDirect() && axis.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateAxis_unsafe(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
        return Float3x3OpsKernelsByteBuffer.rotateAxis_api(dest, destOffset, src, srcOffset, axis, axisOffset, angle);
    }

    /** {@link #rotateAxis(float[], int, float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateAxis(long dest, long src, long axis, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateAxis_unsafe(dest, src, axis, angle);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation that makes {@code +z} point along ({@code dirX}, {@code dirY}, {@code dirZ})
     * to this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within an angle of about
     * 32 units in the last place of 1) or zero, or a zero view direction - gives the rotation
     * factor zero columns for the axes it leaves undetermined.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @return {@code dest}
     */
    public static float[] rotateTowards(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t19 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        return rotateTowards_s6c23ad16_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** {@code rotateTowards} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] rotateTowards_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t19 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        float _t25 = _t23 > (upZ * upZ + (upX * upX + upY * upY)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        return rotateTowards_s6c23ad16_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /**
     * Piece 2 of {@code rotateTowards}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code rotateTowards}; reached only through it.
     */
    private static float[] rotateTowards_s6c23ad16_1_fma(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28) {
        float _t35 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        float _t36 = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        float _t37 = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        dest[destOffset] = java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28));
        dest[destOffset + 1] = java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28));
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28));
        dest[destOffset + 3] = java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37));
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37));
        dest[destOffset + 5] = java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37));
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13));
        dest[destOffset + 7] = java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13));
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13));
        return dest;
    }

    /**
     * Piece 2 of {@code rotateTowards}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code rotateTowards}; reached only through it.
     */
    private static float[] rotateTowards_s6c23ad16_1_mulAdd(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t12, float _t13, float _t14, float _t26, float _t27, float _t28) {
        float _t35 = _t12 * _t28 - _t13 * _t27;
        float _t36 = _t13 * _t26 - _t14 * _t28;
        float _t37 = _t14 * _t27 - _t12 * _t26;
        dest[destOffset] = _self02 * _t26 + (_self00 * _t27 + _self01 * _t28);
        dest[destOffset + 1] = _self12 * _t26 + (_self10 * _t27 + _self11 * _t28);
        dest[destOffset + 2] = _self22 * _t26 + (_self20 * _t27 + _self21 * _t28);
        dest[destOffset + 3] = _self02 * _t35 + (_self00 * _t36 + _self01 * _t37);
        dest[destOffset + 4] = _self12 * _t35 + (_self10 * _t36 + _self11 * _t37);
        dest[destOffset + 5] = _self22 * _t35 + (_self20 * _t36 + _self21 * _t37);
        dest[destOffset + 6] = _self02 * _t14 + (_self00 * _t12 + _self01 * _t13);
        dest[destOffset + 7] = _self12 * _t14 + (_self10 * _t12 + _self11 * _t13);
        dest[destOffset + 8] = _self22 * _t14 + (_self20 * _t12 + _self21 * _t13);
        return dest;
    }

    /** {@link #rotateTowards(float[], int, float[], int, float, float, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateTowards(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateTowards_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return Float3x3OpsKernelsTypedBuffer.rotateTowards_api(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@link #rotateTowards(float[], int, float[], int, float, float, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateTowards(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateTowards_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
        return Float3x3OpsKernelsByteBuffer.rotateTowards_api(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ);
    }

    /** {@link #rotateTowards(float[], int, float[], int, float, float, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateTowards(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateTowards_unsafe(dest, src, dirX, dirY, dirZ, upX, upY, upZ);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation that makes {@code +z} point along {@code dir} to this matrix and store the
     * result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within an angle of about
     * 32 units in the last place of 1) or zero, or a zero view direction - gives the rotation
     * factor zero columns for the axes it leaves undetermined.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param dir the storage holding the direction the local {@code +z} axis is mapped to
     * @param dirOffset the element index in {@code dir} at which the vector starts
     * @param up the storage holding the direction of "up"
     * @param upOffset the element index in {@code up} at which the vector starts
     * @return {@code dest}
     */
    public static float[] rotateTowards(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return rotateTowards_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    /** {@code rotateTowards} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] rotateTowards_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t19 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        return rotateTowards_fma_s49c8d8e1_1(dest, destOffset, src, srcOffset, _dirx, _diry, _dirz, _t11, _t18, _t19, _t20, _t23 > java.lang.Math.fma(java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.4551915E-11f, 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f);
    }

    /** Piece 2 of {@code rotateTowards_fma}, split to fit the inline budget; reached only through it. */
    private static float[] rotateTowards_fma_s49c8d8e1_1(float[] dest, int destOffset, float[] src, int srcOffset, float _dirx, float _diry, float _dirz, float _t11, float _t18, float _t19, float _t20, float _t25) {
        return rotateTowards_s1a363ca0_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], _dirx * _t11, _diry * _t11, _dirz * _t11, _t19, _t20, _t25, _t18 * _t25);
    }

    /** {@code rotateTowards} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] rotateTowards_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t19 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        float _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        float _t25 = _t23 > (_upz * _upz + (_upx * _upx + _upy * _upy)) * 1.4551915E-11f + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        return rotateTowards_s1a363ca0_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], _dirx * _t11, _diry * _t11, _dirz * _t11, _t19, _t20, _t25, _t18 * _t25);
    }

    /** Piece 2 of {@code rotateTowards}, split to fit the inline budget; reached only through it. */
    private static float[] rotateTowards_s1a363ca0_1_fma(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t12, float _t13, float _t14, float _t19, float _t20, float _t25, float _t26) {
        float _t27 = _t19 * _t25;
        float _t28 = _t20 * _t25;
        float _t35 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        float _t36 = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        float _t37 = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        dest[destOffset] = java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28));
        dest[destOffset + 1] = java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28));
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28));
        dest[destOffset + 3] = java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37));
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37));
        dest[destOffset + 5] = java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37));
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13));
        dest[destOffset + 7] = java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13));
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13));
        return dest;
    }

    /** Piece 2 of {@code rotateTowards}, split to fit the inline budget; reached only through it. */
    private static float[] rotateTowards_s1a363ca0_1_mulAdd(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t12, float _t13, float _t14, float _t19, float _t20, float _t25, float _t26) {
        float _t27 = _t19 * _t25;
        float _t28 = _t20 * _t25;
        float _t35 = _t12 * _t28 - _t13 * _t27;
        float _t36 = _t13 * _t26 - _t14 * _t28;
        float _t37 = _t14 * _t27 - _t12 * _t26;
        dest[destOffset] = _self02 * _t26 + (_self00 * _t27 + _self01 * _t28);
        dest[destOffset + 1] = _self12 * _t26 + (_self10 * _t27 + _self11 * _t28);
        dest[destOffset + 2] = _self22 * _t26 + (_self20 * _t27 + _self21 * _t28);
        dest[destOffset + 3] = _self02 * _t35 + (_self00 * _t36 + _self01 * _t37);
        dest[destOffset + 4] = _self12 * _t35 + (_self10 * _t36 + _self11 * _t37);
        dest[destOffset + 5] = _self22 * _t35 + (_self20 * _t36 + _self21 * _t37);
        dest[destOffset + 6] = _self02 * _t14 + (_self00 * _t12 + _self01 * _t13);
        dest[destOffset + 7] = _self12 * _t14 + (_self10 * _t12 + _self11 * _t13);
        dest[destOffset + 8] = _self22 * _t14 + (_self20 * _t12 + _self21 * _t13);
        return dest;
    }

    /** {@link #rotateTowards(float[], int, float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateTowards(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer dir, int dirOffset, java.nio.FloatBuffer up, int upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateTowards_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return Float3x3OpsKernelsTypedBuffer.rotateTowards_api(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    /** {@link #rotateTowards(float[], int, float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateTowards(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateTowards_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
        return Float3x3OpsKernelsByteBuffer.rotateTowards_api(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset);
    }

    /** {@link #rotateTowards(float[], int, float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateTowards(long dest, long src, long dir, long up) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateTowards_unsafe(dest, src, dir, up);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation that makes {@code +z} point along ({@code dirX}, {@code dirY}, {@code dirZ})
     * to this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within the angle whose
     * squared sine is {@code epsilon}) or zero, or a zero view direction - gives the rotation
     * factor zero columns for the axes it leaves undetermined.
     * <p>
     * Valid input: {@code epsilon} must not be negative; the elements accessed must lie within the
     * given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (the kernel then writes zero columns for the axes it
     *        cannot determine); the overload without it uses {@code 2^-36}
     * @return {@code dest}
     */
    public static float[] rotateTowards(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_mulAdd(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t19 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        float _t25 = _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(upZ, upZ, java.lang.Math.fma(upX, upX, upY * upY)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        return rotateTowards_s6c23ad16_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** {@code rotateTowards} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] rotateTowards_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) upX * dirY - (double) upY * dirX + 0.0) * _t11;
        float _t19 = (float) ((double) upY * dirZ - (double) upZ * dirY + 0.0) * _t11;
        float _t20 = (float) ((double) upZ * dirX - (double) upX * dirZ + 0.0) * _t11;
        float _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        float _t25 = _t23 > epsilon * (upZ * upZ + (upX * upX + upY * upY)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        return rotateTowards_s6c23ad16_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], dirX * _t11, dirY * _t11, dirZ * _t11, _t18 * _t25, _t19 * _t25, _t20 * _t25);
    }

    /** {@link #rotateTowards(float[], int, float[], int, float, float, float, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateTowards(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateTowards_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return Float3x3OpsKernelsTypedBuffer.rotateTowards_api(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@link #rotateTowards(float[], int, float[], int, float, float, float, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateTowards(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateTowards_unsafe(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return Float3x3OpsKernelsByteBuffer.rotateTowards_api(dest, destOffset, src, srcOffset, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /** {@link #rotateTowards(float[], int, float[], int, float, float, float, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateTowards(long dest, long src, float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateTowards_unsafe(dest, src, dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation that makes {@code +z} point along {@code dir} to this matrix and store the
     * result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Degenerate input - an up vector parallel to the view direction (to within the angle whose
     * squared sine is {@code epsilon}) or zero, or a zero view direction - gives the rotation
     * factor zero columns for the axes it leaves undetermined.
     * <p>
     * Valid input: {@code epsilon} must not be negative; the elements accessed must lie within the
     * given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param dir the storage holding the direction the local {@code +z} axis is mapped to
     * @param dirOffset the element index in {@code dir} at which the vector starts
     * @param up the storage holding the direction of "up"
     * @param upOffset the element index in {@code up} at which the vector starts
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (the kernel then writes zero columns for the axes it
     *        cannot determine); the overload without it uses {@code 2^-36}
     * @return {@code dest}
     */
    public static float[] rotateTowards(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return rotateTowards_fma(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return rotateTowards_mulAdd(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@code rotateTowards} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] rotateTowards_fma(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = java.lang.Math.fma(_dirz, _dirz, java.lang.Math.fma(_dirx, _dirx, _diry * _diry));
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t19 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        float _t23 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        return rotateTowards_fma_s79e3de47_1(dest, destOffset, src, srcOffset, _dirx, _diry, _dirz, _t11, _t18, _t19, _t20, _t23 > java.lang.Math.fma(epsilon, java.lang.Math.fma(_upz, _upz, java.lang.Math.fma(_upx, _upx, _upy * _upy)), 1.1754944E-38f) ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f);
    }

    /** Piece 2 of {@code rotateTowards_fma}, split to fit the inline budget; reached only through it. */
    private static float[] rotateTowards_fma_s79e3de47_1(float[] dest, int destOffset, float[] src, int srcOffset, float _dirx, float _diry, float _dirz, float _t11, float _t18, float _t19, float _t20, float _t25) {
        return rotateTowards_s8a6d3974_1_fma(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], _dirx * _t11, _diry * _t11, _dirz * _t11, _t20, _t25, _t18 * _t25, _t19 * _t25);
    }

    /** {@code rotateTowards} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] rotateTowards_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] dir, int dirOffset, float[] up, int upOffset, float epsilon) {
        float _dirx = dir[dirOffset];
        float _diry = dir[dirOffset + 1];
        float _dirz = dir[dirOffset + 2];
        float _upx = up[upOffset];
        float _upy = up[upOffset + 1];
        float _upz = up[upOffset + 2];
        float _t7 = _dirz * _dirz + (_dirx * _dirx + _diry * _diry);
        float _t11 = _t7 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t7) : 0.0f;
        float _t18 = (float) ((double) _upx * _diry - (double) _upy * _dirx + 0.0) * _t11;
        float _t19 = (float) ((double) _upy * _dirz - (double) _upz * _diry + 0.0) * _t11;
        float _t20 = (float) ((double) _upz * _dirx - (double) _upx * _dirz + 0.0) * _t11;
        float _t23 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        float _t25 = _t23 > epsilon * (_upz * _upz + (_upx * _upx + _upy * _upy)) + 1.1754944E-38f ? 1.0f / (float) java.lang.Math.sqrt(_t23) : 0.0f;
        return rotateTowards_s8a6d3974_1_mulAdd(dest, destOffset, src[srcOffset], src[srcOffset + 1], src[srcOffset + 2], src[srcOffset + 3], src[srcOffset + 4], src[srcOffset + 5], src[srcOffset + 6], src[srcOffset + 7], src[srcOffset + 8], _dirx * _t11, _diry * _t11, _dirz * _t11, _t20, _t25, _t18 * _t25, _t19 * _t25);
    }

    /** Piece 2 of {@code rotateTowards}, split to fit the inline budget; reached only through it. */
    private static float[] rotateTowards_s8a6d3974_1_fma(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t12, float _t13, float _t14, float _t20, float _t25, float _t26, float _t27) {
        float _t28 = _t20 * _t25;
        float _t35 = java.lang.Math.fma(_t12, _t28, -(_t13 * _t27));
        float _t36 = java.lang.Math.fma(_t13, _t26, -(_t14 * _t28));
        float _t37 = java.lang.Math.fma(_t14, _t27, -(_t12 * _t26));
        dest[destOffset] = java.lang.Math.fma(_self02, _t26, java.lang.Math.fma(_self00, _t27, _self01 * _t28));
        dest[destOffset + 1] = java.lang.Math.fma(_self12, _t26, java.lang.Math.fma(_self10, _t27, _self11 * _t28));
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _t26, java.lang.Math.fma(_self20, _t27, _self21 * _t28));
        dest[destOffset + 3] = java.lang.Math.fma(_self02, _t35, java.lang.Math.fma(_self00, _t36, _self01 * _t37));
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t35, java.lang.Math.fma(_self10, _t36, _self11 * _t37));
        dest[destOffset + 5] = java.lang.Math.fma(_self22, _t35, java.lang.Math.fma(_self20, _t36, _self21 * _t37));
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t12, _self01 * _t13));
        dest[destOffset + 7] = java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t12, _self11 * _t13));
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t12, _self21 * _t13));
        return dest;
    }

    /** Piece 2 of {@code rotateTowards}, split to fit the inline budget; reached only through it. */
    private static float[] rotateTowards_s8a6d3974_1_mulAdd(float[] dest, int destOffset, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t12, float _t13, float _t14, float _t20, float _t25, float _t26, float _t27) {
        float _t28 = _t20 * _t25;
        float _t35 = _t12 * _t28 - _t13 * _t27;
        float _t36 = _t13 * _t26 - _t14 * _t28;
        float _t37 = _t14 * _t27 - _t12 * _t26;
        dest[destOffset] = _self02 * _t26 + (_self00 * _t27 + _self01 * _t28);
        dest[destOffset + 1] = _self12 * _t26 + (_self10 * _t27 + _self11 * _t28);
        dest[destOffset + 2] = _self22 * _t26 + (_self20 * _t27 + _self21 * _t28);
        dest[destOffset + 3] = _self02 * _t35 + (_self00 * _t36 + _self01 * _t37);
        dest[destOffset + 4] = _self12 * _t35 + (_self10 * _t36 + _self11 * _t37);
        dest[destOffset + 5] = _self22 * _t35 + (_self20 * _t36 + _self21 * _t37);
        dest[destOffset + 6] = _self02 * _t14 + (_self00 * _t12 + _self01 * _t13);
        dest[destOffset + 7] = _self12 * _t14 + (_self10 * _t12 + _self11 * _t13);
        dest[destOffset + 8] = _self22 * _t14 + (_self20 * _t12 + _self21 * _t13);
        return dest;
    }

    /** {@link #rotateTowards(float[], int, float[], int, float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateTowards(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer dir, int dirOffset, java.nio.FloatBuffer up, int upOffset, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateTowards_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return Float3x3OpsKernelsTypedBuffer.rotateTowards_api(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@link #rotateTowards(float[], int, float[], int, float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateTowards(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer dir, int dirOffset, java.nio.ByteBuffer up, int upOffset, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && dir.isDirect() && dir.order() == java.nio.ByteOrder.nativeOrder() && up.isDirect() && up.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateTowards_unsafe(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
        return Float3x3OpsKernelsByteBuffer.rotateTowards_api(dest, destOffset, src, srcOffset, dir, dirOffset, up, upOffset, epsilon);
    }

    /** {@link #rotateTowards(float[], int, float[], int, float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateTowards(long dest, long src, long dir, long up, float epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateTowards_unsafe(dest, src, dir, up, epsilon);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of {@code angle} radians about the X axis to this matrix and store the
     * result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param angle the angle in radians
     * @return {@code dest}
     */
    public static float[] rotateX(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateX_mulAdd(dest, destOffset, src, srcOffset, angle);
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = java.lang.Math.fma(_self01, _t0, _self02 * _t1);
        dest[destOffset + 4] = java.lang.Math.fma(_self11, _t0, _self12 * _t1);
        dest[destOffset + 5] = java.lang.Math.fma(_self21, _t0, _self22 * _t1);
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t0, -(_self01 * _t1));
        dest[destOffset + 7] = java.lang.Math.fma(_self12, _t0, -(_self11 * _t1));
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t0, -(_self21 * _t1));
        return dest;
    }

    /** {@code rotateX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] rotateX_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = _self01 * _t0 + _self02 * _t1;
        dest[destOffset + 4] = _self11 * _t0 + _self12 * _t1;
        dest[destOffset + 5] = _self21 * _t0 + _self22 * _t1;
        dest[destOffset + 6] = _self02 * _t0 - _self01 * _t1;
        dest[destOffset + 7] = _self12 * _t0 - _self11 * _t1;
        dest[destOffset + 8] = _self22 * _t0 - _self21 * _t1;
        return dest;
    }

    /** {@link #rotateX(float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateX(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateX_unsafe(dest, destOffset, src, srcOffset, angle);
        return Float3x3OpsKernelsTypedBuffer.rotateX_api(dest, destOffset, src, srcOffset, angle);
    }

    /** {@link #rotateX(float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateX(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateX_unsafe(dest, destOffset, src, srcOffset, angle);
        return Float3x3OpsKernelsByteBuffer.rotateX_api(dest, destOffset, src, srcOffset, angle);
    }

    /** {@link #rotateX(float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateX(long dest, long src, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateX_unsafe(dest, src, angle);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of 180 degrees about the X axis to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] rotateX180(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = -_self01;
        dest[destOffset + 4] = -_self11;
        dest[destOffset + 5] = -_self21;
        dest[destOffset + 6] = -_self02;
        dest[destOffset + 7] = -_self12;
        dest[destOffset + 8] = -_self22;
        return dest;
    }

    /** {@link #rotateX180(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateX180(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateX180_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.rotateX180_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateX180(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateX180(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateX180_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.rotateX180_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateX180(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateX180(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateX180_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of 270 degrees about the X axis to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] rotateX270(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = -_self02;
        dest[destOffset + 4] = -_self12;
        dest[destOffset + 5] = -_self22;
        dest[destOffset + 6] = _self01;
        dest[destOffset + 7] = _self11;
        dest[destOffset + 8] = _self21;
        return dest;
    }

    /** {@link #rotateX270(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateX270(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateX270_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.rotateX270_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateX270(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateX270(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateX270_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.rotateX270_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateX270(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateX270(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateX270_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of 90 degrees about the X axis to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] rotateX90(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = src[srcOffset];
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = _self02;
        dest[destOffset + 4] = _self12;
        dest[destOffset + 5] = _self22;
        dest[destOffset + 6] = -_self01;
        dest[destOffset + 7] = -_self11;
        dest[destOffset + 8] = -_self21;
        return dest;
    }

    /** {@link #rotateX90(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateX90(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateX90_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.rotateX90_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateX90(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateX90(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateX90_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.rotateX90_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateX90(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateX90(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateX90_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of {@code angleX}, {@code angleY} and {@code angleZ} radians about the X, Y
     * and Z axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first,
     * then Y, then X), to this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @return {@code dest}
     */
    public static float[] rotateXYZ(float[] dest, int destOffset, float[] src, int srcOffset, float angleX, float angleY, float angleZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateXYZ_mulAdd(dest, destOffset, src, srcOffset, angleX, angleY, angleZ);
        float _t0 = Math.cosWithSin(angleX);
        float _t1 = Math.cosWithSin(angleZ);
        float _t2 = Math.sinWithCos(angleY);
        float _t3 = Math.sinWithCos(angleX);
        float _t4 = Math.sinWithCos(angleZ);
        float _t5 = Math.cosWithSin(angleY);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t6 = _t0 * _t1;
        float _t7 = _t3 * _t4;
        float _t8 = _t5 * _t1;
        float _t9 = _t3 * _t1;
        float _t10 = _t4 * _t0;
        float _t14 = java.lang.Math.fma(_t9, _t2, _t10);
        float _t16 = java.lang.Math.fma(_t6, -_t2, _t7);
        dest[destOffset] = java.lang.Math.fma(_self02, _t16, java.lang.Math.fma(_self00, _t8, _self01 * _t14));
        dest[destOffset + 1] = java.lang.Math.fma(_self12, _t16, java.lang.Math.fma(_self10, _t8, _self11 * _t14));
        return rotateXYZ_sde9557ff_1_fma(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t8, _t4 * _t5, _t0 * _t5, _t3 * _t5, _t14, java.lang.Math.fma(_t10, _t2, _t9), _t16, java.lang.Math.fma(_t7, -_t2, _t6));
    }

    /** {@code rotateXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] rotateXYZ_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angleX, float angleY, float angleZ) {
        float _t0 = Math.cosWithSin(angleX);
        float _t1 = Math.cosWithSin(angleZ);
        float _t2 = Math.sinWithCos(angleY);
        float _t3 = Math.sinWithCos(angleX);
        float _t4 = Math.sinWithCos(angleZ);
        float _t5 = Math.cosWithSin(angleY);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t6 = _t0 * _t1;
        float _t7 = _t3 * _t4;
        float _t8 = _t5 * _t1;
        float _t9 = _t3 * _t1;
        float _t10 = _t4 * _t0;
        float _t14 = _t9 * _t2 + _t10;
        float _t16 = _t7 - _t6 * _t2;
        dest[destOffset] = _self02 * _t16 + (_self00 * _t8 + _self01 * _t14);
        dest[destOffset + 1] = _self12 * _t16 + (_self10 * _t8 + _self11 * _t14);
        return rotateXYZ_sde9557ff_1_mulAdd(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t8, _t4 * _t5, _t0 * _t5, _t3 * _t5, _t14, _t10 * _t2 + _t9, _t16, _t6 - _t7 * _t2);
    }

    /** Piece 2 of {@code rotateXYZ}, split to fit the inline budget; reached only through it. */
    private static float[] rotateXYZ_sde9557ff_1_fma(float[] dest, int destOffset, float _t2, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t8, float _t11, float _t12, float _t13, float _t14, float _t15, float _t16, float _t17) {
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_self20, _t8, _self21 * _t14));
        dest[destOffset + 3] = java.lang.Math.fma(_self02, _t15, java.lang.Math.fma(_self01, _t17, -(_self00 * _t11)));
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t15, java.lang.Math.fma(_self11, _t17, -(_self10 * _t11)));
        dest[destOffset + 5] = java.lang.Math.fma(_self22, _t15, java.lang.Math.fma(_self21, _t17, -(_self20 * _t11)));
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t2, -(_self01 * _t13)));
        dest[destOffset + 7] = java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t2, -(_self11 * _t13)));
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t2, -(_self21 * _t13)));
        return dest;
    }

    /** Piece 2 of {@code rotateXYZ}, split to fit the inline budget; reached only through it. */
    private static float[] rotateXYZ_sde9557ff_1_mulAdd(float[] dest, int destOffset, float _t2, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t8, float _t11, float _t12, float _t13, float _t14, float _t15, float _t16, float _t17) {
        dest[destOffset + 2] = _self22 * _t16 + (_self20 * _t8 + _self21 * _t14);
        dest[destOffset + 3] = _self02 * _t15 + (_self01 * _t17 - _self00 * _t11);
        dest[destOffset + 4] = _self12 * _t15 + (_self11 * _t17 - _self10 * _t11);
        dest[destOffset + 5] = _self22 * _t15 + (_self21 * _t17 - _self20 * _t11);
        dest[destOffset + 6] = _self02 * _t12 + (_self00 * _t2 - _self01 * _t13);
        dest[destOffset + 7] = _self12 * _t12 + (_self10 * _t2 - _self11 * _t13);
        dest[destOffset + 8] = _self22 * _t12 + (_self20 * _t2 - _self21 * _t13);
        return dest;
    }

    /** {@link #rotateXYZ(float[], int, float[], int, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateXYZ(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float angleX, float angleY, float angleZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateXYZ_unsafe(dest, destOffset, src, srcOffset, angleX, angleY, angleZ);
        return Float3x3OpsKernelsTypedBuffer.rotateXYZ_api(dest, destOffset, src, srcOffset, angleX, angleY, angleZ);
    }

    /** {@link #rotateXYZ(float[], int, float[], int, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateXYZ(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float angleX, float angleY, float angleZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateXYZ_unsafe(dest, destOffset, src, srcOffset, angleX, angleY, angleZ);
        return Float3x3OpsKernelsByteBuffer.rotateXYZ_api(dest, destOffset, src, srcOffset, angleX, angleY, angleZ);
    }

    /** {@link #rotateXYZ(float[], int, float[], int, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateXYZ(long dest, long src, float angleX, float angleY, float angleZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateXYZ_unsafe(dest, src, angleX, angleY, angleZ);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of {@code angleX}, {@code angleZ} and {@code angleY} radians about the X, Z
     * and Y axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first,
     * then Z, then X), to this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @return {@code dest}
     */
    public static float[] rotateXZY(float[] dest, int destOffset, float[] src, int srcOffset, float angleX, float angleZ, float angleY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateXZY_mulAdd(dest, destOffset, src, srcOffset, angleX, angleZ, angleY);
        float _t0 = Math.sinWithCos(angleX);
        float _t1 = Math.cosWithSin(angleY);
        float _t2 = Math.sinWithCos(angleZ);
        float _t3 = Math.sinWithCos(angleY);
        float _t4 = Math.cosWithSin(angleX);
        float _t5 = Math.cosWithSin(angleZ);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t6 = _t0 * _t1;
        float _t7 = _t3 * _t4;
        float _t8 = _t1 * _t5;
        float _t9 = _t4 * _t1;
        float _t10 = _t0 * _t3;
        float _t14 = java.lang.Math.fma(_t9, _t2, _t10);
        float _t16 = java.lang.Math.fma(_t6, _t2, -_t7);
        dest[destOffset] = java.lang.Math.fma(_self02, _t16, java.lang.Math.fma(_self00, _t8, _self01 * _t14));
        dest[destOffset + 1] = java.lang.Math.fma(_self12, _t16, java.lang.Math.fma(_self10, _t8, _self11 * _t14));
        return rotateXZY_s9abe726d_1_fma(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t8, _t0 * _t5, _t4 * _t5, _t3 * _t5, _t14, java.lang.Math.fma(_t10, _t2, _t9), _t16, java.lang.Math.fma(_t7, _t2, -_t6));
    }

    /** {@code rotateXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] rotateXZY_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angleX, float angleZ, float angleY) {
        float _t0 = Math.sinWithCos(angleX);
        float _t1 = Math.cosWithSin(angleY);
        float _t2 = Math.sinWithCos(angleZ);
        float _t3 = Math.sinWithCos(angleY);
        float _t4 = Math.cosWithSin(angleX);
        float _t5 = Math.cosWithSin(angleZ);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t6 = _t0 * _t1;
        float _t7 = _t3 * _t4;
        float _t8 = _t1 * _t5;
        float _t9 = _t4 * _t1;
        float _t10 = _t0 * _t3;
        float _t14 = _t9 * _t2 + _t10;
        float _t16 = _t6 * _t2 - _t7;
        dest[destOffset] = _self02 * _t16 + (_self00 * _t8 + _self01 * _t14);
        dest[destOffset + 1] = _self12 * _t16 + (_self10 * _t8 + _self11 * _t14);
        return rotateXZY_s9abe726d_1_mulAdd(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t8, _t0 * _t5, _t4 * _t5, _t3 * _t5, _t14, _t10 * _t2 + _t9, _t16, _t7 * _t2 - _t6);
    }

    /** Piece 2 of {@code rotateXZY}, split to fit the inline budget; reached only through it. */
    private static float[] rotateXZY_s9abe726d_1_fma(float[] dest, int destOffset, float _t2, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t8, float _t11, float _t12, float _t13, float _t14, float _t15, float _t16, float _t17) {
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_self20, _t8, _self21 * _t14));
        dest[destOffset + 3] = java.lang.Math.fma(_self02, _t11, java.lang.Math.fma(_self01, _t12, -(_self00 * _t2)));
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t11, java.lang.Math.fma(_self11, _t12, -(_self10 * _t2)));
        dest[destOffset + 5] = java.lang.Math.fma(_self22, _t11, java.lang.Math.fma(_self21, _t12, -(_self20 * _t2)));
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t15, java.lang.Math.fma(_self00, _t13, _self01 * _t17));
        dest[destOffset + 7] = java.lang.Math.fma(_self12, _t15, java.lang.Math.fma(_self10, _t13, _self11 * _t17));
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t15, java.lang.Math.fma(_self20, _t13, _self21 * _t17));
        return dest;
    }

    /** Piece 2 of {@code rotateXZY}, split to fit the inline budget; reached only through it. */
    private static float[] rotateXZY_s9abe726d_1_mulAdd(float[] dest, int destOffset, float _t2, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t8, float _t11, float _t12, float _t13, float _t14, float _t15, float _t16, float _t17) {
        dest[destOffset + 2] = _self22 * _t16 + (_self20 * _t8 + _self21 * _t14);
        dest[destOffset + 3] = _self02 * _t11 + (_self01 * _t12 - _self00 * _t2);
        dest[destOffset + 4] = _self12 * _t11 + (_self11 * _t12 - _self10 * _t2);
        dest[destOffset + 5] = _self22 * _t11 + (_self21 * _t12 - _self20 * _t2);
        dest[destOffset + 6] = _self02 * _t15 + (_self00 * _t13 + _self01 * _t17);
        dest[destOffset + 7] = _self12 * _t15 + (_self10 * _t13 + _self11 * _t17);
        dest[destOffset + 8] = _self22 * _t15 + (_self20 * _t13 + _self21 * _t17);
        return dest;
    }

    /** {@link #rotateXZY(float[], int, float[], int, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateXZY(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float angleX, float angleZ, float angleY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateXZY_unsafe(dest, destOffset, src, srcOffset, angleX, angleZ, angleY);
        return Float3x3OpsKernelsTypedBuffer.rotateXZY_api(dest, destOffset, src, srcOffset, angleX, angleZ, angleY);
    }

    /** {@link #rotateXZY(float[], int, float[], int, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateXZY(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float angleX, float angleZ, float angleY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateXZY_unsafe(dest, destOffset, src, srcOffset, angleX, angleZ, angleY);
        return Float3x3OpsKernelsByteBuffer.rotateXZY_api(dest, destOffset, src, srcOffset, angleX, angleZ, angleY);
    }

    /** {@link #rotateXZY(float[], int, float[], int, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateXZY(long dest, long src, float angleX, float angleZ, float angleY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateXZY_unsafe(dest, src, angleX, angleZ, angleY);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of -180 degrees about the X axis to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] rotateXn180(float[] dest, int destOffset, float[] src, int srcOffset) {
        return Float3x3Ops.rotateX180(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateXn180(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateXn180(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateX180_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.rotateX180_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateXn180(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateXn180(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateX180_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.rotateX180_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateXn180(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateXn180(long dest, long src) {
        return Float3x3Ops.rotateX180(dest, src);
    }

    /**
     * Apply a rotation of -270 degrees about the X axis to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] rotateXn270(float[] dest, int destOffset, float[] src, int srcOffset) {
        return Float3x3Ops.rotateX90(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateXn270(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateXn270(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateX90_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.rotateX90_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateXn270(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateXn270(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateX90_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.rotateX90_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateXn270(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateXn270(long dest, long src) {
        return Float3x3Ops.rotateX90(dest, src);
    }

    /**
     * Apply a rotation of -90 degrees about the X axis to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] rotateXn90(float[] dest, int destOffset, float[] src, int srcOffset) {
        return Float3x3Ops.rotateX270(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateXn90(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateXn90(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateX270_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.rotateX270_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateXn90(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateXn90(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateX270_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.rotateX270_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateXn90(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateXn90(long dest, long src) {
        return Float3x3Ops.rotateX270(dest, src);
    }

    /**
     * Apply a rotation of {@code angle} radians about the Y axis to this matrix and store the
     * result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param angle the angle in radians
     * @return {@code dest}
     */
    public static float[] rotateY(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateY_mulAdd(dest, destOffset, src, srcOffset, angle);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        dest[destOffset] = java.lang.Math.fma(_self00, _t0, -(_self02 * _t1));
        dest[destOffset + 1] = java.lang.Math.fma(_self10, _t0, -(_self12 * _t1));
        dest[destOffset + 2] = java.lang.Math.fma(_self20, _t0, -(_self22 * _t1));
        dest[destOffset + 3] = _self01;
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = java.lang.Math.fma(_self00, _t1, _self02 * _t0);
        dest[destOffset + 7] = java.lang.Math.fma(_self10, _t1, _self12 * _t0);
        dest[destOffset + 8] = java.lang.Math.fma(_self20, _t1, _self22 * _t0);
        return dest;
    }

    /** {@code rotateY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] rotateY_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = Math.cosWithSin(angle);
        float _t1 = Math.sinWithCos(angle);
        dest[destOffset] = _self00 * _t0 - _self02 * _t1;
        dest[destOffset + 1] = _self10 * _t0 - _self12 * _t1;
        dest[destOffset + 2] = _self20 * _t0 - _self22 * _t1;
        dest[destOffset + 3] = _self01;
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = _self00 * _t1 + _self02 * _t0;
        dest[destOffset + 7] = _self10 * _t1 + _self12 * _t0;
        dest[destOffset + 8] = _self20 * _t1 + _self22 * _t0;
        return dest;
    }

    /** {@link #rotateY(float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateY(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateY_unsafe(dest, destOffset, src, srcOffset, angle);
        return Float3x3OpsKernelsTypedBuffer.rotateY_api(dest, destOffset, src, srcOffset, angle);
    }

    /** {@link #rotateY(float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateY(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateY_unsafe(dest, destOffset, src, srcOffset, angle);
        return Float3x3OpsKernelsByteBuffer.rotateY_api(dest, destOffset, src, srcOffset, angle);
    }

    /** {@link #rotateY(float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateY(long dest, long src, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateY_unsafe(dest, src, angle);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of 180 degrees about the Y axis to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] rotateY180(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = -src[srcOffset];
        dest[destOffset + 1] = -_self10;
        dest[destOffset + 2] = -_self20;
        dest[destOffset + 3] = _self01;
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = -_self02;
        dest[destOffset + 7] = -_self12;
        dest[destOffset + 8] = -_self22;
        return dest;
    }

    /** {@link #rotateY180(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateY180(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateY180_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.rotateY180_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateY180(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateY180(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateY180_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.rotateY180_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateY180(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateY180(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateY180_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of 270 degrees about the Y axis to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] rotateY270(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = src[srcOffset + 6];
        dest[destOffset + 1] = _self12;
        dest[destOffset + 2] = _self22;
        dest[destOffset + 3] = _self01;
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = -_self00;
        dest[destOffset + 7] = -_self10;
        dest[destOffset + 8] = -_self20;
        return dest;
    }

    /** {@link #rotateY270(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateY270(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateY270_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.rotateY270_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateY270(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateY270(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateY270_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.rotateY270_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateY270(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateY270(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateY270_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of 90 degrees about the Y axis to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] rotateY90(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = -src[srcOffset + 6];
        dest[destOffset + 1] = -_self12;
        dest[destOffset + 2] = -_self22;
        dest[destOffset + 3] = _self01;
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = _self00;
        dest[destOffset + 7] = _self10;
        dest[destOffset + 8] = _self20;
        return dest;
    }

    /** {@link #rotateY90(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateY90(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateY90_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.rotateY90_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateY90(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateY90(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateY90_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.rotateY90_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateY90(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateY90(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateY90_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of {@code angleY}, {@code angleX} and {@code angleZ} radians about the Y, X
     * and Z axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first,
     * then X, then Y), to this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @return {@code dest}
     */
    public static float[] rotateYXZ(float[] dest, int destOffset, float[] src, int srcOffset, float angleY, float angleX, float angleZ) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateYXZ_mulAdd(dest, destOffset, src, srcOffset, angleY, angleX, angleZ);
        float _t0 = Math.sinWithCos(angleZ);
        float _t1 = Math.cosWithSin(angleY);
        float _t2 = Math.sinWithCos(angleX);
        float _t3 = Math.sinWithCos(angleY);
        float _t4 = Math.cosWithSin(angleZ);
        float _t5 = Math.cosWithSin(angleX);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t6 = _t0 * _t1;
        float _t7 = _t3 * _t4;
        float _t8 = _t3 * _t0;
        float _t9 = _t1 * _t4;
        float _t10 = _t0 * _t5;
        float _t14 = java.lang.Math.fma(_t8, _t2, _t9);
        float _t16 = java.lang.Math.fma(_t6, _t2, -_t7);
        dest[destOffset] = java.lang.Math.fma(_self02, _t16, java.lang.Math.fma(_self00, _t14, _self01 * _t10));
        dest[destOffset + 1] = java.lang.Math.fma(_self12, _t16, java.lang.Math.fma(_self10, _t14, _self11 * _t10));
        return rotateYXZ_s5177ff09_1_fma(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t10, _t5 * _t4, _t5 * _t1, _t3 * _t5, _t14, java.lang.Math.fma(_t9, _t2, _t8), _t16, java.lang.Math.fma(_t7, _t2, -_t6));
    }

    /** {@code rotateYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] rotateYXZ_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angleY, float angleX, float angleZ) {
        float _t0 = Math.sinWithCos(angleZ);
        float _t1 = Math.cosWithSin(angleY);
        float _t2 = Math.sinWithCos(angleX);
        float _t3 = Math.sinWithCos(angleY);
        float _t4 = Math.cosWithSin(angleZ);
        float _t5 = Math.cosWithSin(angleX);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t6 = _t0 * _t1;
        float _t7 = _t3 * _t4;
        float _t8 = _t3 * _t0;
        float _t9 = _t1 * _t4;
        float _t10 = _t0 * _t5;
        float _t14 = _t8 * _t2 + _t9;
        float _t16 = _t6 * _t2 - _t7;
        dest[destOffset] = _self02 * _t16 + (_self00 * _t14 + _self01 * _t10);
        dest[destOffset + 1] = _self12 * _t16 + (_self10 * _t14 + _self11 * _t10);
        return rotateYXZ_s5177ff09_1_mulAdd(dest, destOffset, _t2, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t10, _t5 * _t4, _t5 * _t1, _t3 * _t5, _t14, _t9 * _t2 + _t8, _t16, _t7 * _t2 - _t6);
    }

    /** Piece 2 of {@code rotateYXZ}, split to fit the inline budget; reached only through it. */
    private static float[] rotateYXZ_s5177ff09_1_fma(float[] dest, int destOffset, float _t2, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t10, float _t11, float _t12, float _t13, float _t14, float _t15, float _t16, float _t17) {
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _t16, java.lang.Math.fma(_self20, _t14, _self21 * _t10));
        dest[destOffset + 3] = java.lang.Math.fma(_self02, _t15, java.lang.Math.fma(_self00, _t17, _self01 * _t11));
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t15, java.lang.Math.fma(_self10, _t17, _self11 * _t11));
        dest[destOffset + 5] = java.lang.Math.fma(_self22, _t15, java.lang.Math.fma(_self20, _t17, _self21 * _t11));
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t12, java.lang.Math.fma(_self00, _t13, -(_self01 * _t2)));
        dest[destOffset + 7] = java.lang.Math.fma(_self12, _t12, java.lang.Math.fma(_self10, _t13, -(_self11 * _t2)));
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t12, java.lang.Math.fma(_self20, _t13, -(_self21 * _t2)));
        return dest;
    }

    /** Piece 2 of {@code rotateYXZ}, split to fit the inline budget; reached only through it. */
    private static float[] rotateYXZ_s5177ff09_1_mulAdd(float[] dest, int destOffset, float _t2, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t10, float _t11, float _t12, float _t13, float _t14, float _t15, float _t16, float _t17) {
        dest[destOffset + 2] = _self22 * _t16 + (_self20 * _t14 + _self21 * _t10);
        dest[destOffset + 3] = _self02 * _t15 + (_self00 * _t17 + _self01 * _t11);
        dest[destOffset + 4] = _self12 * _t15 + (_self10 * _t17 + _self11 * _t11);
        dest[destOffset + 5] = _self22 * _t15 + (_self20 * _t17 + _self21 * _t11);
        dest[destOffset + 6] = _self02 * _t12 + (_self00 * _t13 - _self01 * _t2);
        dest[destOffset + 7] = _self12 * _t12 + (_self10 * _t13 - _self11 * _t2);
        dest[destOffset + 8] = _self22 * _t12 + (_self20 * _t13 - _self21 * _t2);
        return dest;
    }

    /** {@link #rotateYXZ(float[], int, float[], int, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateYXZ(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float angleY, float angleX, float angleZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateYXZ_unsafe(dest, destOffset, src, srcOffset, angleY, angleX, angleZ);
        return Float3x3OpsKernelsTypedBuffer.rotateYXZ_api(dest, destOffset, src, srcOffset, angleY, angleX, angleZ);
    }

    /** {@link #rotateYXZ(float[], int, float[], int, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateYXZ(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float angleY, float angleX, float angleZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateYXZ_unsafe(dest, destOffset, src, srcOffset, angleY, angleX, angleZ);
        return Float3x3OpsKernelsByteBuffer.rotateYXZ_api(dest, destOffset, src, srcOffset, angleY, angleX, angleZ);
    }

    /** {@link #rotateYXZ(float[], int, float[], int, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateYXZ(long dest, long src, float angleY, float angleX, float angleZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateYXZ_unsafe(dest, src, angleY, angleX, angleZ);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of {@code angleY}, {@code angleZ} and {@code angleX} radians about the Y, Z
     * and X axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first,
     * then Z, then Y), to this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @return {@code dest}
     */
    public static float[] rotateYZX(float[] dest, int destOffset, float[] src, int srcOffset, float angleY, float angleZ, float angleX) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateYZX_mulAdd(dest, destOffset, src, srcOffset, angleY, angleZ, angleX);
        float _t0 = Math.sinWithCos(angleY);
        float _t1 = Math.cosWithSin(angleZ);
        float _t2 = Math.cosWithSin(angleY);
        float _t3 = Math.sinWithCos(angleZ);
        float _t4 = Math.cosWithSin(angleX);
        float _t5 = Math.sinWithCos(angleX);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t6 = _t0 * _t1;
        float _t7 = _t2 * _t1;
        float _t8 = _t0 * _t4;
        float _t9 = _t5 * _t2;
        float _t10 = _t4 * _t2;
        float _t11 = _t5 * _t0;
        dest[destOffset] = java.lang.Math.fma(_self02, -_t6, java.lang.Math.fma(_self00, _t7, _self01 * _t3));
        dest[destOffset + 1] = java.lang.Math.fma(_self12, -_t6, java.lang.Math.fma(_self10, _t7, _self11 * _t3));
        return rotateYZX_s913be6b1_1_fma(dest, destOffset, _t3, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t7, _t4 * _t1, _t5 * _t1, java.lang.Math.fma(_t8, _t3, _t9), java.lang.Math.fma(_t9, _t3, _t8), java.lang.Math.fma(_t10, -_t3, _t11), java.lang.Math.fma(_t11, -_t3, _t10));
    }

    /** {@code rotateYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] rotateYZX_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angleY, float angleZ, float angleX) {
        float _t0 = Math.sinWithCos(angleY);
        float _t1 = Math.cosWithSin(angleZ);
        float _t2 = Math.cosWithSin(angleY);
        float _t3 = Math.sinWithCos(angleZ);
        float _t4 = Math.cosWithSin(angleX);
        float _t5 = Math.sinWithCos(angleX);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t6 = _t0 * _t1;
        float _t7 = _t2 * _t1;
        float _t8 = _t0 * _t4;
        float _t9 = _t5 * _t2;
        float _t10 = _t4 * _t2;
        float _t11 = _t5 * _t0;
        dest[destOffset] = _self00 * _t7 + _self01 * _t3 - _self02 * _t6;
        dest[destOffset + 1] = _self10 * _t7 + _self11 * _t3 - _self12 * _t6;
        return rotateYZX_s913be6b1_1_mulAdd(dest, destOffset, _t3, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t7, _t4 * _t1, _t5 * _t1, _t8 * _t3 + _t9, _t9 * _t3 + _t8, _t11 - _t10 * _t3, _t10 - _t11 * _t3);
    }

    /** Piece 2 of {@code rotateYZX}, split to fit the inline budget; reached only through it. */
    private static float[] rotateYZX_s913be6b1_1_fma(float[] dest, int destOffset, float _t3, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t6, float _t7, float _t12, float _t13, float _t14, float _t15, float _t16, float _t17) {
        dest[destOffset + 2] = java.lang.Math.fma(_self22, -_t6, java.lang.Math.fma(_self20, _t7, _self21 * _t3));
        dest[destOffset + 3] = java.lang.Math.fma(_self02, _t14, java.lang.Math.fma(_self00, _t16, _self01 * _t12));
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t14, java.lang.Math.fma(_self10, _t16, _self11 * _t12));
        dest[destOffset + 5] = java.lang.Math.fma(_self22, _t14, java.lang.Math.fma(_self20, _t16, _self21 * _t12));
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t17, java.lang.Math.fma(_self00, _t15, -(_self01 * _t13)));
        dest[destOffset + 7] = java.lang.Math.fma(_self12, _t17, java.lang.Math.fma(_self10, _t15, -(_self11 * _t13)));
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t17, java.lang.Math.fma(_self20, _t15, -(_self21 * _t13)));
        return dest;
    }

    /** Piece 2 of {@code rotateYZX}, split to fit the inline budget; reached only through it. */
    private static float[] rotateYZX_s913be6b1_1_mulAdd(float[] dest, int destOffset, float _t3, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t6, float _t7, float _t12, float _t13, float _t14, float _t15, float _t16, float _t17) {
        dest[destOffset + 2] = _self20 * _t7 + _self21 * _t3 - _self22 * _t6;
        dest[destOffset + 3] = _self02 * _t14 + (_self00 * _t16 + _self01 * _t12);
        dest[destOffset + 4] = _self12 * _t14 + (_self10 * _t16 + _self11 * _t12);
        dest[destOffset + 5] = _self22 * _t14 + (_self20 * _t16 + _self21 * _t12);
        dest[destOffset + 6] = _self02 * _t17 + (_self00 * _t15 - _self01 * _t13);
        dest[destOffset + 7] = _self12 * _t17 + (_self10 * _t15 - _self11 * _t13);
        dest[destOffset + 8] = _self22 * _t17 + (_self20 * _t15 - _self21 * _t13);
        return dest;
    }

    /** {@link #rotateYZX(float[], int, float[], int, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateYZX(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float angleY, float angleZ, float angleX) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateYZX_unsafe(dest, destOffset, src, srcOffset, angleY, angleZ, angleX);
        return Float3x3OpsKernelsTypedBuffer.rotateYZX_api(dest, destOffset, src, srcOffset, angleY, angleZ, angleX);
    }

    /** {@link #rotateYZX(float[], int, float[], int, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateYZX(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float angleY, float angleZ, float angleX) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateYZX_unsafe(dest, destOffset, src, srcOffset, angleY, angleZ, angleX);
        return Float3x3OpsKernelsByteBuffer.rotateYZX_api(dest, destOffset, src, srcOffset, angleY, angleZ, angleX);
    }

    /** {@link #rotateYZX(float[], int, float[], int, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateYZX(long dest, long src, float angleY, float angleZ, float angleX) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateYZX_unsafe(dest, src, angleY, angleZ, angleX);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of -180 degrees about the Y axis to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] rotateYn180(float[] dest, int destOffset, float[] src, int srcOffset) {
        return Float3x3Ops.rotateY180(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateYn180(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateYn180(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateY180_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.rotateY180_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateYn180(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateYn180(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateY180_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.rotateY180_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateYn180(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateYn180(long dest, long src) {
        return Float3x3Ops.rotateY180(dest, src);
    }

    /**
     * Apply a rotation of -270 degrees about the Y axis to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] rotateYn270(float[] dest, int destOffset, float[] src, int srcOffset) {
        return Float3x3Ops.rotateY90(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateYn270(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateYn270(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateY90_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.rotateY90_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateYn270(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateYn270(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateY90_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.rotateY90_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateYn270(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateYn270(long dest, long src) {
        return Float3x3Ops.rotateY90(dest, src);
    }

    /**
     * Apply a rotation of -90 degrees about the Y axis to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] rotateYn90(float[] dest, int destOffset, float[] src, int srcOffset) {
        return Float3x3Ops.rotateY270(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateYn90(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateYn90(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateY270_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.rotateY270_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateYn90(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateYn90(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateY270_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.rotateY270_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateYn90(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateYn90(long dest, long src) {
        return Float3x3Ops.rotateY270(dest, src);
    }

    /**
     * Apply a rotation of {@code angle} radians about the Z axis to this matrix and store the
     * result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param angle the angle in radians
     * @return {@code dest}
     */
    public static float[] rotateZ(float[] dest, int destOffset, float[] src, int srcOffset, float angle) {
        return Float3x3Ops.rotate(dest, destOffset, src, srcOffset, angle);
    }

    /** {@link #rotateZ(float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateZ(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotate_unsafe(dest, destOffset, src, srcOffset, angle);
        return Float3x3OpsKernelsTypedBuffer.rotate_api(dest, destOffset, src, srcOffset, angle);
    }

    /** {@link #rotateZ(float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateZ(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float angle) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotate_unsafe(dest, destOffset, src, srcOffset, angle);
        return Float3x3OpsKernelsByteBuffer.rotate_api(dest, destOffset, src, srcOffset, angle);
    }

    /** {@link #rotateZ(float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateZ(long dest, long src, float angle) {
        return Float3x3Ops.rotate(dest, src, angle);
    }

    /**
     * Apply a rotation of 180 degrees about the Z axis to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] rotateZ180(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = -src[srcOffset];
        dest[destOffset + 1] = -_self10;
        dest[destOffset + 2] = -_self20;
        dest[destOffset + 3] = -_self01;
        dest[destOffset + 4] = -_self11;
        dest[destOffset + 5] = -_self21;
        dest[destOffset + 6] = _self02;
        dest[destOffset + 7] = _self12;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@link #rotateZ180(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateZ180(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateZ180_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.rotateZ180_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateZ180(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateZ180(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateZ180_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.rotateZ180_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateZ180(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateZ180(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateZ180_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of 270 degrees about the Z axis to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] rotateZ270(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = -src[srcOffset + 3];
        dest[destOffset + 1] = -_self11;
        dest[destOffset + 2] = -_self21;
        dest[destOffset + 3] = _self00;
        dest[destOffset + 4] = _self10;
        dest[destOffset + 5] = _self20;
        dest[destOffset + 6] = _self02;
        dest[destOffset + 7] = _self12;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@link #rotateZ270(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateZ270(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateZ270_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.rotateZ270_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateZ270(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateZ270(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateZ270_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.rotateZ270_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateZ270(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateZ270(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateZ270_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of 90 degrees about the Z axis to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] rotateZ90(float[] dest, int destOffset, float[] src, int srcOffset) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = src[srcOffset + 3];
        dest[destOffset + 1] = _self11;
        dest[destOffset + 2] = _self21;
        dest[destOffset + 3] = -_self00;
        dest[destOffset + 4] = -_self10;
        dest[destOffset + 5] = -_self20;
        dest[destOffset + 6] = _self02;
        dest[destOffset + 7] = _self12;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@link #rotateZ90(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateZ90(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateZ90_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.rotateZ90_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateZ90(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateZ90(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateZ90_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.rotateZ90_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateZ90(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateZ90(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateZ90_unsafe(dest, src);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of {@code angleZ}, {@code angleX} and {@code angleY} radians about the Z, X
     * and Y axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first,
     * then X, then Z), to this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @return {@code dest}
     */
    public static float[] rotateZXY(float[] dest, int destOffset, float[] src, int srcOffset, float angleZ, float angleX, float angleY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateZXY_mulAdd(dest, destOffset, src, srcOffset, angleZ, angleX, angleY);
        float _t0 = Math.sinWithCos(angleY);
        float _t1 = Math.cosWithSin(angleX);
        float _t2 = Math.sinWithCos(angleZ);
        float _t3 = Math.sinWithCos(angleX);
        float _t4 = Math.cosWithSin(angleY);
        float _t5 = Math.cosWithSin(angleZ);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t6 = _t0 * _t1;
        float _t7 = _t0 * _t2;
        float _t8 = _t4 * _t5;
        float _t9 = _t0 * _t5;
        float _t10 = _t2 * _t4;
        float _t14 = java.lang.Math.fma(_t9, _t3, _t10);
        float _t16 = java.lang.Math.fma(_t7, -_t3, _t8);
        dest[destOffset] = java.lang.Math.fma(_self02, -_t6, java.lang.Math.fma(_self00, _t16, _self01 * _t14));
        dest[destOffset + 1] = java.lang.Math.fma(_self12, -_t6, java.lang.Math.fma(_self10, _t16, _self11 * _t14));
        return rotateZXY_sfccbf1e1_1_fma(dest, destOffset, _t3, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t1 * _t5, _t2 * _t1, _t1 * _t4, _t14, java.lang.Math.fma(_t10, _t3, _t9), _t16, java.lang.Math.fma(_t8, -_t3, _t7));
    }

    /** {@code rotateZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] rotateZXY_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angleZ, float angleX, float angleY) {
        float _t0 = Math.sinWithCos(angleY);
        float _t1 = Math.cosWithSin(angleX);
        float _t2 = Math.sinWithCos(angleZ);
        float _t3 = Math.sinWithCos(angleX);
        float _t4 = Math.cosWithSin(angleY);
        float _t5 = Math.cosWithSin(angleZ);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t6 = _t0 * _t1;
        float _t7 = _t0 * _t2;
        float _t8 = _t4 * _t5;
        float _t9 = _t0 * _t5;
        float _t10 = _t2 * _t4;
        float _t14 = _t9 * _t3 + _t10;
        float _t16 = _t8 - _t7 * _t3;
        dest[destOffset] = _self00 * _t16 + _self01 * _t14 - _self02 * _t6;
        dest[destOffset + 1] = _self10 * _t16 + _self11 * _t14 - _self12 * _t6;
        return rotateZXY_sfccbf1e1_1_mulAdd(dest, destOffset, _t3, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t1 * _t5, _t2 * _t1, _t1 * _t4, _t14, _t10 * _t3 + _t9, _t16, _t7 - _t8 * _t3);
    }

    /** Piece 2 of {@code rotateZXY}, split to fit the inline budget; reached only through it. */
    private static float[] rotateZXY_sfccbf1e1_1_fma(float[] dest, int destOffset, float _t3, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t6, float _t11, float _t12, float _t13, float _t14, float _t15, float _t16, float _t17) {
        dest[destOffset + 2] = java.lang.Math.fma(_self22, -_t6, java.lang.Math.fma(_self20, _t16, _self21 * _t14));
        dest[destOffset + 3] = java.lang.Math.fma(_self02, _t3, java.lang.Math.fma(_self01, _t11, -(_self00 * _t12)));
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t3, java.lang.Math.fma(_self11, _t11, -(_self10 * _t12)));
        dest[destOffset + 5] = java.lang.Math.fma(_self22, _t3, java.lang.Math.fma(_self21, _t11, -(_self20 * _t12)));
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t15, _self01 * _t17));
        dest[destOffset + 7] = java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t15, _self11 * _t17));
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t15, _self21 * _t17));
        return dest;
    }

    /** Piece 2 of {@code rotateZXY}, split to fit the inline budget; reached only through it. */
    private static float[] rotateZXY_sfccbf1e1_1_mulAdd(float[] dest, int destOffset, float _t3, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t6, float _t11, float _t12, float _t13, float _t14, float _t15, float _t16, float _t17) {
        dest[destOffset + 2] = _self20 * _t16 + _self21 * _t14 - _self22 * _t6;
        dest[destOffset + 3] = _self02 * _t3 + (_self01 * _t11 - _self00 * _t12);
        dest[destOffset + 4] = _self12 * _t3 + (_self11 * _t11 - _self10 * _t12);
        dest[destOffset + 5] = _self22 * _t3 + (_self21 * _t11 - _self20 * _t12);
        dest[destOffset + 6] = _self02 * _t13 + (_self00 * _t15 + _self01 * _t17);
        dest[destOffset + 7] = _self12 * _t13 + (_self10 * _t15 + _self11 * _t17);
        dest[destOffset + 8] = _self22 * _t13 + (_self20 * _t15 + _self21 * _t17);
        return dest;
    }

    /** {@link #rotateZXY(float[], int, float[], int, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateZXY(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float angleZ, float angleX, float angleY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateZXY_unsafe(dest, destOffset, src, srcOffset, angleZ, angleX, angleY);
        return Float3x3OpsKernelsTypedBuffer.rotateZXY_api(dest, destOffset, src, srcOffset, angleZ, angleX, angleY);
    }

    /** {@link #rotateZXY(float[], int, float[], int, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateZXY(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float angleZ, float angleX, float angleY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateZXY_unsafe(dest, destOffset, src, srcOffset, angleZ, angleX, angleY);
        return Float3x3OpsKernelsByteBuffer.rotateZXY_api(dest, destOffset, src, srcOffset, angleZ, angleX, angleY);
    }

    /** {@link #rotateZXY(float[], int, float[], int, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateZXY(long dest, long src, float angleZ, float angleX, float angleY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateZXY_unsafe(dest, src, angleZ, angleX, angleY);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of {@code angleZ}, {@code angleY} and {@code angleX} radians about the Z, Y
     * and X axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first,
     * then Y, then Z), to this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @return {@code dest}
     */
    public static float[] rotateZYX(float[] dest, int destOffset, float[] src, int srcOffset, float angleZ, float angleY, float angleX) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateZYX_mulAdd(dest, destOffset, src, srcOffset, angleZ, angleY, angleX);
        float _t0 = Math.sinWithCos(angleY);
        float _t1 = Math.cosWithSin(angleY);
        float _t2 = Math.cosWithSin(angleZ);
        float _t3 = Math.sinWithCos(angleZ);
        float _t4 = Math.sinWithCos(angleX);
        float _t5 = Math.cosWithSin(angleX);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t6 = _t1 * _t2;
        float _t7 = _t3 * _t1;
        float _t9 = _t4 * _t2;
        float _t10 = _t3 * _t5;
        float _t11 = _t4 * _t3;
        float _t12 = _t5 * _t2;
        dest[destOffset] = java.lang.Math.fma(_self02, -_t0, java.lang.Math.fma(_self00, _t6, _self01 * _t7));
        dest[destOffset + 1] = java.lang.Math.fma(_self12, -_t0, java.lang.Math.fma(_self10, _t6, _self11 * _t7));
        return rotateZYX_s3e9e975b_1_fma(dest, destOffset, _t0, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t7, _t4 * _t1, _t5 * _t1, java.lang.Math.fma(_t11, _t0, _t12), java.lang.Math.fma(_t12, _t0, _t11), java.lang.Math.fma(_t9, _t0, -_t10), java.lang.Math.fma(_t10, _t0, -_t9));
    }

    /** {@code rotateZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] rotateZYX_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float angleZ, float angleY, float angleX) {
        float _t0 = Math.sinWithCos(angleY);
        float _t1 = Math.cosWithSin(angleY);
        float _t2 = Math.cosWithSin(angleZ);
        float _t3 = Math.sinWithCos(angleZ);
        float _t4 = Math.sinWithCos(angleX);
        float _t5 = Math.cosWithSin(angleX);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t6 = _t1 * _t2;
        float _t7 = _t3 * _t1;
        float _t9 = _t4 * _t2;
        float _t10 = _t3 * _t5;
        float _t11 = _t4 * _t3;
        float _t12 = _t5 * _t2;
        dest[destOffset] = _self00 * _t6 + _self01 * _t7 - _self02 * _t0;
        dest[destOffset + 1] = _self10 * _t6 + _self11 * _t7 - _self12 * _t0;
        return rotateZYX_s3e9e975b_1_mulAdd(dest, destOffset, _t0, _self00, _self10, _self20, _self01, _self11, _self21, _self02, _self12, _self22, _t6, _t7, _t4 * _t1, _t5 * _t1, _t11 * _t0 + _t12, _t12 * _t0 + _t11, _t9 * _t0 - _t10, _t10 * _t0 - _t9);
    }

    /** Piece 2 of {@code rotateZYX}, split to fit the inline budget; reached only through it. */
    private static float[] rotateZYX_s3e9e975b_1_fma(float[] dest, int destOffset, float _t0, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t6, float _t7, float _t8, float _t13, float _t14, float _t15, float _t16, float _t17) {
        dest[destOffset + 2] = java.lang.Math.fma(_self22, -_t0, java.lang.Math.fma(_self20, _t6, _self21 * _t7));
        dest[destOffset + 3] = java.lang.Math.fma(_self02, _t8, java.lang.Math.fma(_self00, _t16, _self01 * _t14));
        dest[destOffset + 4] = java.lang.Math.fma(_self12, _t8, java.lang.Math.fma(_self10, _t16, _self11 * _t14));
        dest[destOffset + 5] = java.lang.Math.fma(_self22, _t8, java.lang.Math.fma(_self20, _t16, _self21 * _t14));
        dest[destOffset + 6] = java.lang.Math.fma(_self02, _t13, java.lang.Math.fma(_self00, _t15, _self01 * _t17));
        dest[destOffset + 7] = java.lang.Math.fma(_self12, _t13, java.lang.Math.fma(_self10, _t15, _self11 * _t17));
        dest[destOffset + 8] = java.lang.Math.fma(_self22, _t13, java.lang.Math.fma(_self20, _t15, _self21 * _t17));
        return dest;
    }

    /** Piece 2 of {@code rotateZYX}, split to fit the inline budget; reached only through it. */
    private static float[] rotateZYX_s3e9e975b_1_mulAdd(float[] dest, int destOffset, float _t0, float _self00, float _self10, float _self20, float _self01, float _self11, float _self21, float _self02, float _self12, float _self22, float _t6, float _t7, float _t8, float _t13, float _t14, float _t15, float _t16, float _t17) {
        dest[destOffset + 2] = _self20 * _t6 + _self21 * _t7 - _self22 * _t0;
        dest[destOffset + 3] = _self02 * _t8 + (_self00 * _t16 + _self01 * _t14);
        dest[destOffset + 4] = _self12 * _t8 + (_self10 * _t16 + _self11 * _t14);
        dest[destOffset + 5] = _self22 * _t8 + (_self20 * _t16 + _self21 * _t14);
        dest[destOffset + 6] = _self02 * _t13 + (_self00 * _t15 + _self01 * _t17);
        dest[destOffset + 7] = _self12 * _t13 + (_self10 * _t15 + _self11 * _t17);
        dest[destOffset + 8] = _self22 * _t13 + (_self20 * _t15 + _self21 * _t17);
        return dest;
    }

    /** {@link #rotateZYX(float[], int, float[], int, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateZYX(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float angleZ, float angleY, float angleX) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateZYX_unsafe(dest, destOffset, src, srcOffset, angleZ, angleY, angleX);
        return Float3x3OpsKernelsTypedBuffer.rotateZYX_api(dest, destOffset, src, srcOffset, angleZ, angleY, angleX);
    }

    /** {@link #rotateZYX(float[], int, float[], int, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateZYX(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float angleZ, float angleY, float angleX) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateZYX_unsafe(dest, destOffset, src, srcOffset, angleZ, angleY, angleX);
        return Float3x3OpsKernelsByteBuffer.rotateZYX_api(dest, destOffset, src, srcOffset, angleZ, angleY, angleX);
    }

    /** {@link #rotateZYX(float[], int, float[], int, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateZYX(long dest, long src, float angleZ, float angleY, float angleX) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.rotateZYX_unsafe(dest, src, angleZ, angleY, angleX);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a rotation of -180 degrees about the Z axis to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] rotateZn180(float[] dest, int destOffset, float[] src, int srcOffset) {
        return Float3x3Ops.rotateZ180(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateZn180(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateZn180(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateZ180_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.rotateZ180_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateZn180(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateZn180(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateZ180_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.rotateZ180_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateZn180(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateZn180(long dest, long src) {
        return Float3x3Ops.rotateZ180(dest, src);
    }

    /**
     * Apply a rotation of -270 degrees about the Z axis to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] rotateZn270(float[] dest, int destOffset, float[] src, int srcOffset) {
        return Float3x3Ops.rotateZ90(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateZn270(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateZn270(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateZ90_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.rotateZ90_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateZn270(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateZn270(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateZ90_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.rotateZ90_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateZn270(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateZn270(long dest, long src) {
        return Float3x3Ops.rotateZ90(dest, src);
    }

    /**
     * Apply a rotation of -90 degrees about the Z axis to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the rotation. In
     * {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @return {@code dest}
     */
    public static float[] rotateZn90(float[] dest, int destOffset, float[] src, int srcOffset) {
        return Float3x3Ops.rotateZ270(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateZn90(float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer rotateZn90(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.rotateZ270_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsTypedBuffer.rotateZ270_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateZn90(float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer rotateZn90(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.rotateZ270_unsafe(dest, destOffset, src, srcOffset);
        return Float3x3OpsKernelsByteBuffer.rotateZ270_api(dest, destOffset, src, srcOffset);
    }

    /** {@link #rotateZn90(float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long rotateZn90(long dest, long src) {
        return Float3x3Ops.rotateZ270(dest, src);
    }

    /**
     * Apply a scaling by ({@code vX}, {@code vY}) to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * S}, where {@code M} is this matrix and {@code S} is the scaling. In
     * {@code M * S * v}, {@code S} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param vX the {@code x} component of the vector {@code (vX, vY)}
     * @param vY the {@code y} component of the vector {@code (vX, vY)}
     * @return {@code dest}
     */
    public static float[] scale(float[] dest, int destOffset, float[] src, int srcOffset, float vX, float vY) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = src[srcOffset] * vX;
        dest[destOffset + 1] = _self10 * vX;
        dest[destOffset + 2] = _self20 * vX;
        dest[destOffset + 3] = _self01 * vY;
        dest[destOffset + 4] = _self11 * vY;
        dest[destOffset + 5] = _self21 * vY;
        dest[destOffset + 6] = _self02;
        dest[destOffset + 7] = _self12;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@link #scale(float[], int, float[], int, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer scale(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.scale_unsafe(dest, destOffset, src, srcOffset, vX, vY);
        return Float3x3OpsKernelsTypedBuffer.scale_api(dest, destOffset, src, srcOffset, vX, vY);
    }

    /** {@link #scale(float[], int, float[], int, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer scale(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.scale_unsafe(dest, destOffset, src, srcOffset, vX, vY);
        return Float3x3OpsKernelsByteBuffer.scale_api(dest, destOffset, src, srcOffset, vX, vY);
    }

    /** {@link #scale(float[], int, float[], int, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long scale(long dest, long src, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.scale_unsafe(dest, src, vX, vY);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a scaling by {@code v} to this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * S}, where {@code M} is this matrix and {@code S} is the scaling. In
     * {@code M * S * p}, {@code S} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param v the storage holding the scale factors
     * @param vOffset the element index in {@code v} at which the vector starts
     * @return {@code dest}
     */
    public static float[] scale(float[] dest, int destOffset, float[] src, int srcOffset, float[] v, int vOffset) {
        float _vx = v[vOffset];
        float _vy = v[vOffset + 1];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = src[srcOffset] * _vx;
        dest[destOffset + 1] = _self10 * _vx;
        dest[destOffset + 2] = _self20 * _vx;
        dest[destOffset + 3] = _self01 * _vy;
        dest[destOffset + 4] = _self11 * _vy;
        dest[destOffset + 5] = _self21 * _vy;
        dest[destOffset + 6] = _self02;
        dest[destOffset + 7] = _self12;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@link #scale(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer scale(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.scale_unsafe(dest, destOffset, src, srcOffset, v, vOffset);
        return Float3x3OpsKernelsTypedBuffer.scale_api(dest, destOffset, src, srcOffset, v, vOffset);
    }

    /** {@link #scale(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer scale(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.scale_unsafe(dest, destOffset, src, srcOffset, v, vOffset);
        return Float3x3OpsKernelsByteBuffer.scale_api(dest, destOffset, src, srcOffset, v, vOffset);
    }

    /** {@link #scale(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long scale(long dest, long src, long v) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.scale_unsafe(dest, src, v);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a scaling by {@code s} of the x and y axes only (the 2D homogeneous
     * {@code diag(s, s, 1)}: the third row and column are left unscaled) to this matrix and store
     * the result in {@code dest}.
     * <p>
     * The result is {@code M * S}, where {@code M} is this matrix and {@code S} is the scaling. In
     * {@code M * S * v}, {@code S} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param s the uniform scale factor
     * @return {@code dest}
     */
    public static float[] scale(float[] dest, int destOffset, float[] src, int srcOffset, float s) {
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = s * src[srcOffset];
        dest[destOffset + 1] = s * _self10;
        dest[destOffset + 2] = s * _self20;
        dest[destOffset + 3] = s * _self01;
        dest[destOffset + 4] = s * _self11;
        dest[destOffset + 5] = s * _self21;
        dest[destOffset + 6] = _self02;
        dest[destOffset + 7] = _self12;
        dest[destOffset + 8] = _self22;
        return dest;
    }

    /** {@link #scale(float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer scale(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float s) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.scale_unsafe(dest, destOffset, src, srcOffset, s);
        return Float3x3OpsKernelsTypedBuffer.scale_api(dest, destOffset, src, srcOffset, s);
    }

    /** {@link #scale(float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer scale(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float s) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.scale_unsafe(dest, destOffset, src, srcOffset, s);
        return Float3x3OpsKernelsByteBuffer.scale_api(dest, destOffset, src, srcOffset, s);
    }

    /** {@link #scale(float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long scale(long dest, long src, float s) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.scale_unsafe(dest, src, s);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a scaling by {@code s} of the x and y axes only (the 2D homogeneous
     * {@code diag(s, s, 1)}: the third row and column are left unscaled) about the pivot point
     * ({@code pivotX}, {@code pivotY}) to this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * S}, where {@code M} is this matrix and {@code S} is the scaling. In
     * {@code M * S * v}, {@code S} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param s the uniform scale factor
     * @param pivotX the {@code x} component of the vector {@code (pivotX, pivotY)}
     * @param pivotY the {@code y} component of the vector {@code (pivotX, pivotY)}
     * @return {@code dest}
     */
    public static float[] scaleAround(float[] dest, int destOffset, float[] src, int srcOffset, float s, float pivotX, float pivotY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_mulAdd(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = 1.0f - s;
        float _t1 = pivotX * _t0;
        float _t2 = pivotY * _t0;
        dest[destOffset] = s * _self00;
        dest[destOffset + 1] = s * _self10;
        dest[destOffset + 2] = s * _self20;
        dest[destOffset + 3] = s * _self01;
        dest[destOffset + 4] = s * _self11;
        dest[destOffset + 5] = s * _self21;
        dest[destOffset + 6] = java.lang.Math.fma(_self00, _t1, java.lang.Math.fma(_self01, _t2, _self02));
        dest[destOffset + 7] = java.lang.Math.fma(_self10, _t1, java.lang.Math.fma(_self11, _t2, _self12));
        dest[destOffset + 8] = java.lang.Math.fma(_self20, _t1, java.lang.Math.fma(_self21, _t2, _self22));
        return dest;
    }

    /** {@code scaleAround} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] scaleAround_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float s, float pivotX, float pivotY) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = 1.0f - s;
        float _t1 = pivotX * _t0;
        float _t2 = pivotY * _t0;
        dest[destOffset] = s * _self00;
        dest[destOffset + 1] = s * _self10;
        dest[destOffset + 2] = s * _self20;
        dest[destOffset + 3] = s * _self01;
        dest[destOffset + 4] = s * _self11;
        dest[destOffset + 5] = s * _self21;
        dest[destOffset + 6] = _self00 * _t1 + (_self01 * _t2 + _self02);
        dest[destOffset + 7] = _self10 * _t1 + (_self11 * _t2 + _self12);
        dest[destOffset + 8] = _self20 * _t1 + (_self21 * _t2 + _self22);
        return dest;
    }

    /** {@link #scaleAround(float[], int, float[], int, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer scaleAround(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float s, float pivotX, float pivotY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.scaleAround_unsafe(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
        return Float3x3OpsKernelsTypedBuffer.scaleAround_api(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
    }

    /** {@link #scaleAround(float[], int, float[], int, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer scaleAround(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float s, float pivotX, float pivotY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.scaleAround_unsafe(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
        return Float3x3OpsKernelsByteBuffer.scaleAround_api(dest, destOffset, src, srcOffset, s, pivotX, pivotY);
    }

    /** {@link #scaleAround(float[], int, float[], int, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long scaleAround(long dest, long src, float s, float pivotX, float pivotY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.scaleAround_unsafe(dest, src, s, pivotX, pivotY);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a scaling by {@code s} of the x and y axes only (the 2D homogeneous
     * {@code diag(s, s, 1)}: the third row and column are left unscaled) about the pivot point
     * {@code pivot} to this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * S}, where {@code M} is this matrix and {@code S} is the scaling. In
     * {@code M * S * v}, {@code S} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param pivot the storage holding the pivot point
     * @param pivotOffset the element index in {@code pivot} at which the vector starts
     * @param s the uniform scale factor
     * @return {@code dest}
     */
    public static float[] scaleAround(float[] dest, int destOffset, float[] src, int srcOffset, float[] pivot, int pivotOffset, float s) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = 1.0f - s;
        float _t1 = pivot[pivotOffset] * _t0;
        float _t2 = pivot[pivotOffset + 1] * _t0;
        dest[destOffset] = s * _self00;
        dest[destOffset + 1] = s * _self10;
        dest[destOffset + 2] = s * _self20;
        dest[destOffset + 3] = s * _self01;
        dest[destOffset + 4] = s * _self11;
        dest[destOffset + 5] = s * _self21;
        dest[destOffset + 6] = java.lang.Math.fma(_self00, _t1, java.lang.Math.fma(_self01, _t2, _self02));
        dest[destOffset + 7] = java.lang.Math.fma(_self10, _t1, java.lang.Math.fma(_self11, _t2, _self12));
        dest[destOffset + 8] = java.lang.Math.fma(_self20, _t1, java.lang.Math.fma(_self21, _t2, _self22));
        return dest;
    }

    /** {@code scaleAround} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] scaleAround_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] pivot, int pivotOffset, float s) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t0 = 1.0f - s;
        float _t1 = pivot[pivotOffset] * _t0;
        float _t2 = pivot[pivotOffset + 1] * _t0;
        dest[destOffset] = s * _self00;
        dest[destOffset + 1] = s * _self10;
        dest[destOffset + 2] = s * _self20;
        dest[destOffset + 3] = s * _self01;
        dest[destOffset + 4] = s * _self11;
        dest[destOffset + 5] = s * _self21;
        dest[destOffset + 6] = _self00 * _t1 + (_self01 * _t2 + _self02);
        dest[destOffset + 7] = _self10 * _t1 + (_self11 * _t2 + _self12);
        dest[destOffset + 8] = _self20 * _t1 + (_self21 * _t2 + _self22);
        return dest;
    }

    /** {@link #scaleAround(float[], int, float[], int, float[], int, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer scaleAround(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer pivot, int pivotOffset, float s) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && pivot.isDirect() && pivot.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.scaleAround_unsafe(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
        return Float3x3OpsKernelsTypedBuffer.scaleAround_api(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
    }

    /** {@link #scaleAround(float[], int, float[], int, float[], int, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer scaleAround(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer pivot, int pivotOffset, float s) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && pivot.isDirect() && pivot.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.scaleAround_unsafe(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
        return Float3x3OpsKernelsByteBuffer.scaleAround_api(dest, destOffset, src, srcOffset, pivot, pivotOffset, s);
    }

    /** {@link #scaleAround(float[], int, float[], int, float[], int, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long scaleAround(long dest, long src, long pivot, float s) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.scaleAround_unsafe(dest, src, pivot, s);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a scaling by ({@code sX}, {@code sY}) about the pivot point ({@code pivotX},
     * {@code pivotY}) to this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * S}, where {@code M} is this matrix and {@code S} is the scaling. In
     * {@code M * S * v}, {@code S} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param sX the {@code x} component of the vector {@code (sX, sY)}
     * @param sY the {@code y} component of the vector {@code (sX, sY)}
     * @param pivotX the {@code x} component of the vector {@code (pivotX, pivotY)}
     * @param pivotY the {@code y} component of the vector {@code (pivotX, pivotY)}
     * @return {@code dest}
     */
    public static float[] scaleAround(float[] dest, int destOffset, float[] src, int srcOffset, float sX, float sY, float pivotX, float pivotY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_mulAdd(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t2 = java.lang.Math.fma(-pivotX, sX, pivotX);
        float _t3 = java.lang.Math.fma(-pivotY, sY, pivotY);
        dest[destOffset] = sX * _self00;
        dest[destOffset + 1] = sX * _self10;
        dest[destOffset + 2] = sX * _self20;
        dest[destOffset + 3] = sY * _self01;
        dest[destOffset + 4] = sY * _self11;
        dest[destOffset + 5] = sY * _self21;
        dest[destOffset + 6] = java.lang.Math.fma(_self00, _t2, java.lang.Math.fma(_self01, _t3, _self02));
        dest[destOffset + 7] = java.lang.Math.fma(_self10, _t2, java.lang.Math.fma(_self11, _t3, _self12));
        dest[destOffset + 8] = java.lang.Math.fma(_self20, _t2, java.lang.Math.fma(_self21, _t3, _self22));
        return dest;
    }

    /** {@code scaleAround} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] scaleAround_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float sX, float sY, float pivotX, float pivotY) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t2 = pivotX * (1 - sX);
        float _t3 = pivotY * (1 - sY);
        dest[destOffset] = sX * _self00;
        dest[destOffset + 1] = sX * _self10;
        dest[destOffset + 2] = sX * _self20;
        dest[destOffset + 3] = sY * _self01;
        dest[destOffset + 4] = sY * _self11;
        dest[destOffset + 5] = sY * _self21;
        dest[destOffset + 6] = _self00 * _t2 + (_self01 * _t3 + _self02);
        dest[destOffset + 7] = _self10 * _t2 + (_self11 * _t3 + _self12);
        dest[destOffset + 8] = _self20 * _t2 + (_self21 * _t3 + _self22);
        return dest;
    }

    /** {@link #scaleAround(float[], int, float[], int, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer scaleAround(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float sX, float sY, float pivotX, float pivotY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.scaleAround_unsafe(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
        return Float3x3OpsKernelsTypedBuffer.scaleAround_api(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
    }

    /** {@link #scaleAround(float[], int, float[], int, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer scaleAround(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float sX, float sY, float pivotX, float pivotY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.scaleAround_unsafe(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
        return Float3x3OpsKernelsByteBuffer.scaleAround_api(dest, destOffset, src, srcOffset, sX, sY, pivotX, pivotY);
    }

    /** {@link #scaleAround(float[], int, float[], int, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long scaleAround(long dest, long src, float sX, float sY, float pivotX, float pivotY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.scaleAround_unsafe(dest, src, sX, sY, pivotX, pivotY);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a scaling by {@code s} about the pivot point {@code pivot} to this matrix and store the
     * result in {@code dest}.
     * <p>
     * The result is {@code M * S}, where {@code M} is this matrix and {@code S} is the scaling. In
     * {@code M * S * v}, {@code S} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param s the storage holding the scale factors
     * @param sOffset the element index in {@code s} at which the vector starts
     * @param pivot the storage holding the pivot point
     * @param pivotOffset the element index in {@code pivot} at which the vector starts
     * @return {@code dest}
     */
    public static float[] scaleAround(float[] dest, int destOffset, float[] src, int srcOffset, float[] s, int sOffset, float[] pivot, int pivotOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return scaleAround_mulAdd(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        float _sx = s[sOffset];
        float _sy = s[sOffset + 1];
        float _pivotx = pivot[pivotOffset];
        float _pivoty = pivot[pivotOffset + 1];
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t2 = java.lang.Math.fma(-_pivotx, _sx, _pivotx);
        float _t3 = java.lang.Math.fma(-_pivoty, _sy, _pivoty);
        dest[destOffset] = _sx * _self00;
        dest[destOffset + 1] = _sx * _self10;
        dest[destOffset + 2] = _sx * _self20;
        dest[destOffset + 3] = _sy * _self01;
        dest[destOffset + 4] = _sy * _self11;
        dest[destOffset + 5] = _sy * _self21;
        dest[destOffset + 6] = java.lang.Math.fma(_self00, _t2, java.lang.Math.fma(_self01, _t3, _self02));
        dest[destOffset + 7] = java.lang.Math.fma(_self10, _t2, java.lang.Math.fma(_self11, _t3, _self12));
        dest[destOffset + 8] = java.lang.Math.fma(_self20, _t2, java.lang.Math.fma(_self21, _t3, _self22));
        return dest;
    }

    /** {@code scaleAround} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] scaleAround_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] s, int sOffset, float[] pivot, int pivotOffset) {
        float _sx = s[sOffset];
        float _sy = s[sOffset + 1];
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        float _t2 = pivot[pivotOffset] * (1 - _sx);
        float _t3 = pivot[pivotOffset + 1] * (1 - _sy);
        dest[destOffset] = _sx * _self00;
        dest[destOffset + 1] = _sx * _self10;
        dest[destOffset + 2] = _sx * _self20;
        dest[destOffset + 3] = _sy * _self01;
        dest[destOffset + 4] = _sy * _self11;
        dest[destOffset + 5] = _sy * _self21;
        dest[destOffset + 6] = _self00 * _t2 + (_self01 * _t3 + _self02);
        dest[destOffset + 7] = _self10 * _t2 + (_self11 * _t3 + _self12);
        dest[destOffset + 8] = _self20 * _t2 + (_self21 * _t3 + _self22);
        return dest;
    }

    /** {@link #scaleAround(float[], int, float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer scaleAround(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer s, int sOffset, java.nio.FloatBuffer pivot, int pivotOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && s.isDirect() && s.order() == java.nio.ByteOrder.nativeOrder() && pivot.isDirect() && pivot.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.scaleAround_unsafe(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        return Float3x3OpsKernelsTypedBuffer.scaleAround_api(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
    }

    /** {@link #scaleAround(float[], int, float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer scaleAround(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer s, int sOffset, java.nio.ByteBuffer pivot, int pivotOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && s.isDirect() && s.order() == java.nio.ByteOrder.nativeOrder() && pivot.isDirect() && pivot.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.scaleAround_unsafe(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
        return Float3x3OpsKernelsByteBuffer.scaleAround_api(dest, destOffset, src, srcOffset, s, sOffset, pivot, pivotOffset);
    }

    /** {@link #scaleAround(float[], int, float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long scaleAround(long dest, long src, long s, long pivot) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.scaleAround_unsafe(dest, src, s, pivot);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a translation by ({@code vX}, {@code vY}) to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * T}, where {@code M} is this matrix and {@code T} is the translation.
     * In {@code M * T * v}, {@code T} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param vX the {@code x} component of the translation offsets {@code (vX, vY)}
     * @param vY the {@code y} component of the translation offsets {@code (vX, vY)}
     * @return {@code dest}
     */
    public static float[] translate(float[] dest, int destOffset, float[] src, int srcOffset, float vX, float vY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return translate_mulAdd(dest, destOffset, src, srcOffset, vX, vY);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = _self00;
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = _self01;
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = java.lang.Math.fma(_self00, vX, java.lang.Math.fma(_self01, vY, _self02));
        dest[destOffset + 7] = java.lang.Math.fma(_self10, vX, java.lang.Math.fma(_self11, vY, _self12));
        dest[destOffset + 8] = java.lang.Math.fma(_self20, vX, java.lang.Math.fma(_self21, vY, _self22));
        return dest;
    }

    /** {@code translate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] translate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float vX, float vY) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = _self00;
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = _self01;
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = _self00 * vX + (_self01 * vY + _self02);
        dest[destOffset + 7] = _self10 * vX + (_self11 * vY + _self12);
        dest[destOffset + 8] = _self20 * vX + (_self21 * vY + _self22);
        return dest;
    }

    /** {@link #translate(float[], int, float[], int, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer translate(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.translate_unsafe(dest, destOffset, src, srcOffset, vX, vY);
        return Float3x3OpsKernelsTypedBuffer.translate_api(dest, destOffset, src, srcOffset, vX, vY);
    }

    /** {@link #translate(float[], int, float[], int, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer translate(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.translate_unsafe(dest, destOffset, src, srcOffset, vX, vY);
        return Float3x3OpsKernelsByteBuffer.translate_api(dest, destOffset, src, srcOffset, vX, vY);
    }

    /** {@link #translate(float[], int, float[], int, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long translate(long dest, long src, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.translate_unsafe(dest, src, vX, vY);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Apply a translation by {@code v} to this matrix and store the result in {@code dest}.
     * <p>
     * The result is {@code M * T}, where {@code M} is this matrix and {@code T} is the translation.
     * In {@code M * T * p}, {@code T} acts first.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the matrix starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param v the storage holding the translation offsets
     * @param vOffset the element index in {@code v} at which the vector starts
     * @return {@code dest}
     */
    public static float[] translate(float[] dest, int destOffset, float[] src, int srcOffset, float[] v, int vOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return translate_mulAdd(dest, destOffset, src, srcOffset, v, vOffset);
        float _vx = v[vOffset];
        float _vy = v[vOffset + 1];
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = _self00;
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = _self01;
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = java.lang.Math.fma(_self00, _vx, java.lang.Math.fma(_self01, _vy, _self02));
        dest[destOffset + 7] = java.lang.Math.fma(_self10, _vx, java.lang.Math.fma(_self11, _vy, _self12));
        dest[destOffset + 8] = java.lang.Math.fma(_self20, _vx, java.lang.Math.fma(_self21, _vy, _self22));
        return dest;
    }

    /** {@code translate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] translate_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] v, int vOffset) {
        float _vx = v[vOffset];
        float _vy = v[vOffset + 1];
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self02 = src[srcOffset + 6];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = _self00;
        dest[destOffset + 1] = _self10;
        dest[destOffset + 2] = _self20;
        dest[destOffset + 3] = _self01;
        dest[destOffset + 4] = _self11;
        dest[destOffset + 5] = _self21;
        dest[destOffset + 6] = _self00 * _vx + (_self01 * _vy + _self02);
        dest[destOffset + 7] = _self10 * _vx + (_self11 * _vy + _self12);
        dest[destOffset + 8] = _self20 * _vx + (_self21 * _vy + _self22);
        return dest;
    }

    /** {@link #translate(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer translate(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.translate_unsafe(dest, destOffset, src, srcOffset, v, vOffset);
        return Float3x3OpsKernelsTypedBuffer.translate_api(dest, destOffset, src, srcOffset, v, vOffset);
    }

    /** {@link #translate(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer translate(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.translate_unsafe(dest, destOffset, src, srcOffset, v, vOffset);
        return Float3x3OpsKernelsByteBuffer.translate_api(dest, destOffset, src, srcOffset, v, vOffset);
    }

    /** {@link #translate(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long translate(long dest, long src, long v) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.translate_unsafe(dest, src, v);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Unproject the given window coordinates into object space using this matrix (which is inverted
     * internally) and the given viewport and store the result in {@code dest}.
     * <p>
     * Valid input: this matrix must be affine; this matrix must be invertible; each component of
     * the size of {@code (viewportX, viewportY, viewportZ, viewportW)} must be non-zero; the
     * elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param winCoordsX the {@code x} component of the window coordinates {@code (x, y)} to
     *        unproject
     * @param winCoordsY the {@code y} component of the window coordinates {@code (x, y)} to
     *        unproject
     * @param viewportX the x coordinate of the corner of the viewport
     *        {@code (viewportX, viewportY, viewportZ, viewportW)} (x, y, width, height)
     * @param viewportY the y coordinate of the corner of the viewport
     *        {@code (viewportX, viewportY, viewportZ, viewportW)} (x, y, width, height)
     * @param viewportZ the width of the viewport
     *        {@code (viewportX, viewportY, viewportZ, viewportW)} (x, y, width, height)
     * @param viewportW the height of the viewport
     *        {@code (viewportX, viewportY, viewportZ, viewportW)} (x, y, width, height)
     * @return {@code dest}
     */
    public static float[] unproject(float[] dest, int destOffset, float[] src, int srcOffset, float winCoordsX, float winCoordsY, float viewportX, float viewportY, float viewportZ, float viewportW) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unproject_mulAdd(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _t5 = -(_self01 * _self10);
        float _t16 = java.lang.Math.fma(2.0f, winCoordsX - viewportX, -viewportZ) / viewportZ - src[srcOffset + 6];
        float _t17 = java.lang.Math.fma(2.0f, winCoordsY - viewportY, -viewportW) / viewportW - src[srcOffset + 7];
        float _t20 = -(_self01 * _t17);
        float _t21 = -(_self10 * _t16);
        float _t22_inv = 1.0f / (java.lang.Math.fma(_self00, _self11, _t5) - java.lang.Math.fma(_self01, _self10, _t5));
        dest[destOffset] = (java.lang.Math.fma(_self11, _t16, _t20) - java.lang.Math.fma(_self01, _t17, _t20)) * _t22_inv;
        dest[destOffset + 1] = (java.lang.Math.fma(_self00, _t17, _t21) - java.lang.Math.fma(_self10, _t16, _t21)) * _t22_inv;
        return dest;
    }

    /** {@code unproject} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] unproject_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float winCoordsX, float winCoordsY, float viewportX, float viewportY, float viewportZ, float viewportW) {
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _t16 = (2.0f * (winCoordsX - viewportX) - viewportZ) / viewportZ - src[srcOffset + 6];
        float _t17 = (2.0f * (winCoordsY - viewportY) - viewportW) / viewportW - src[srcOffset + 7];
        float _t22_inv = 1.0f / (_self00 * _self11 - _self01 * _self10);
        dest[destOffset] = (_self11 * _t16 - _self01 * _t17) * _t22_inv;
        dest[destOffset + 1] = (_self00 * _t17 - _self10 * _t16) * _t22_inv;
        return dest;
    }

    /** {@link #unproject(float[], int, float[], int, float, float, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer unproject(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float winCoordsX, float winCoordsY, float viewportX, float viewportY, float viewportZ, float viewportW) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.unproject_unsafe(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        return Float3x3OpsKernelsTypedBuffer.unproject_api(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
    }

    /** {@link #unproject(float[], int, float[], int, float, float, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer unproject(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float winCoordsX, float winCoordsY, float viewportX, float viewportY, float viewportZ, float viewportW) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.unproject_unsafe(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        return Float3x3OpsKernelsByteBuffer.unproject_api(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
    }

    /** {@link #unproject(float[], int, float[], int, float, float, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long unproject(long dest, long src, float winCoordsX, float winCoordsY, float viewportX, float viewportY, float viewportZ, float viewportW) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.unproject_unsafe(dest, src, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Unproject the given window coordinates into object space using this matrix (which is inverted
     * internally) and the given viewport and store the result in {@code dest}.
     * <p>
     * Valid input: this matrix must be affine; this matrix must be invertible; each component of
     * the size of {@code viewport} must be non-zero; the elements accessed must lie within the
     * given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param winCoords the storage holding the window coordinates {@code (x, y)} to unproject
     * @param winCoordsOffset the element index in {@code winCoords} at which the vector starts
     * @param viewport the storage holding the viewport {@code [x, y, width, height]}
     * @param viewportOffset the element index in {@code viewport} at which the vector starts
     * @return {@code dest}
     */
    public static float[] unproject(float[] dest, int destOffset, float[] src, int srcOffset, float[] winCoords, int winCoordsOffset, float[] viewport, int viewportOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unproject_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        float _viewportz = viewport[viewportOffset + 2];
        float _viewportw = viewport[viewportOffset + 3];
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _t5 = -(_self01 * _self10);
        float _t16 = java.lang.Math.fma(2.0f, winCoords[winCoordsOffset] - viewport[viewportOffset], -_viewportz) / _viewportz - src[srcOffset + 6];
        float _t17 = java.lang.Math.fma(2.0f, winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1], -_viewportw) / _viewportw - src[srcOffset + 7];
        float _t20 = -(_self01 * _t17);
        float _t21 = -(_self10 * _t16);
        float _t22_inv = 1.0f / (java.lang.Math.fma(_self00, _self11, _t5) - java.lang.Math.fma(_self01, _self10, _t5));
        dest[destOffset] = (java.lang.Math.fma(_self11, _t16, _t20) - java.lang.Math.fma(_self01, _t17, _t20)) * _t22_inv;
        dest[destOffset + 1] = (java.lang.Math.fma(_self00, _t17, _t21) - java.lang.Math.fma(_self10, _t16, _t21)) * _t22_inv;
        return dest;
    }

    /** {@code unproject} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] unproject_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] winCoords, int winCoordsOffset, float[] viewport, int viewportOffset) {
        float _viewportz = viewport[viewportOffset + 2];
        float _viewportw = viewport[viewportOffset + 3];
        float _self00 = src[srcOffset];
        float _self10 = src[srcOffset + 1];
        float _self01 = src[srcOffset + 3];
        float _self11 = src[srcOffset + 4];
        float _t16 = (2.0f * (winCoords[winCoordsOffset] - viewport[viewportOffset]) - _viewportz) / _viewportz - src[srcOffset + 6];
        float _t17 = (2.0f * (winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1]) - _viewportw) / _viewportw - src[srcOffset + 7];
        float _t22_inv = 1.0f / (_self00 * _self11 - _self01 * _self10);
        dest[destOffset] = (_self11 * _t16 - _self01 * _t17) * _t22_inv;
        dest[destOffset + 1] = (_self00 * _t17 - _self10 * _t16) * _t22_inv;
        return dest;
    }

    /** {@link #unproject(float[], int, float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer unproject(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer winCoords, int winCoordsOffset, java.nio.FloatBuffer viewport, int viewportOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && winCoords.isDirect() && winCoords.order() == java.nio.ByteOrder.nativeOrder() && viewport.isDirect() && viewport.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.unproject_unsafe(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        return Float3x3OpsKernelsTypedBuffer.unproject_api(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
    }

    /** {@link #unproject(float[], int, float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer unproject(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer winCoords, int winCoordsOffset, java.nio.ByteBuffer viewport, int viewportOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && winCoords.isDirect() && winCoords.order() == java.nio.ByteOrder.nativeOrder() && viewport.isDirect() && viewport.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.unproject_unsafe(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        return Float3x3OpsKernelsByteBuffer.unproject_api(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
    }

    /** {@link #unproject(float[], int, float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long unproject(long dest, long src, long winCoords, long viewport) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.unproject_unsafe(dest, src, winCoords, viewport);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Unproject the given window coordinates into object space using this matrix (which is assumed
     * to be the inverse of a projection-view matrix) and the given viewport and store the result in
     * {@code dest}.
     * <p>
     * Valid input: this matrix must be affine; each component of the size of
     * {@code (viewportX, viewportY, viewportZ, viewportW)} must be non-zero; the elements accessed
     * must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param winCoordsX the {@code x} component of the window coordinates {@code (x, y)} to
     *        unproject
     * @param winCoordsY the {@code y} component of the window coordinates {@code (x, y)} to
     *        unproject
     * @param viewportX the x coordinate of the corner of the viewport
     *        {@code (viewportX, viewportY, viewportZ, viewportW)} (x, y, width, height)
     * @param viewportY the y coordinate of the corner of the viewport
     *        {@code (viewportX, viewportY, viewportZ, viewportW)} (x, y, width, height)
     * @param viewportZ the width of the viewport
     *        {@code (viewportX, viewportY, viewportZ, viewportW)} (x, y, width, height)
     * @param viewportW the height of the viewport
     *        {@code (viewportX, viewportY, viewportZ, viewportW)} (x, y, width, height)
     * @return {@code dest}
     */
    public static float[] unprojectInv(float[] dest, int destOffset, float[] src, int srcOffset, float winCoordsX, float winCoordsY, float viewportX, float viewportY, float viewportZ, float viewportW) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _self10 = src[srcOffset + 1];
            float _self11 = src[srcOffset + 4];
            float _self12 = src[srcOffset + 7];
            float _t8 = java.lang.Math.fma(2.0f, winCoordsX - viewportX, -viewportZ) / viewportZ;
            float _t9 = java.lang.Math.fma(2.0f, winCoordsY - viewportY, -viewportW) / viewportW;
            dest[destOffset] = java.lang.Math.fma(src[srcOffset], _t8, java.lang.Math.fma(src[srcOffset + 3], _t9, src[srcOffset + 6]));
            dest[destOffset + 1] = java.lang.Math.fma(_self10, _t8, java.lang.Math.fma(_self11, _t9, _self12));
            return dest;
        } else {
            float _self10 = src[srcOffset + 1];
            float _self11 = src[srcOffset + 4];
            float _self12 = src[srcOffset + 7];
            float _t8 = (2.0f * (winCoordsX - viewportX) - viewportZ) / viewportZ;
            float _t9 = (2.0f * (winCoordsY - viewportY) - viewportW) / viewportW;
            dest[destOffset] = src[srcOffset] * _t8 + (src[srcOffset + 3] * _t9 + src[srcOffset + 6]);
            dest[destOffset + 1] = _self10 * _t8 + (_self11 * _t9 + _self12);
            return dest;
        }
    }

    /** {@link #unprojectInv(float[], int, float[], int, float, float, float, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer unprojectInv(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float winCoordsX, float winCoordsY, float viewportX, float viewportY, float viewportZ, float viewportW) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.unprojectInv_unsafe(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        return Float3x3OpsKernelsTypedBuffer.unprojectInv_api(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
    }

    /** {@link #unprojectInv(float[], int, float[], int, float, float, float, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer unprojectInv(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float winCoordsX, float winCoordsY, float viewportX, float viewportY, float viewportZ, float viewportW) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.unprojectInv_unsafe(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        return Float3x3OpsKernelsByteBuffer.unprojectInv_api(dest, destOffset, src, srcOffset, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
    }

    /** {@link #unprojectInv(float[], int, float[], int, float, float, float, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long unprojectInv(long dest, long src, float winCoordsX, float winCoordsY, float viewportX, float viewportY, float viewportZ, float viewportW) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.unprojectInv_unsafe(dest, src, winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Unproject the given window coordinates into object space using this matrix (which is assumed
     * to be the inverse of a projection-view matrix) and the given viewport and store the result in
     * {@code dest}.
     * <p>
     * Valid input: this matrix must be affine; each component of the size of {@code viewport} must
     * be non-zero; the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param winCoords the storage holding the window coordinates {@code (x, y)} to unproject
     * @param winCoordsOffset the element index in {@code winCoords} at which the vector starts
     * @param viewport the storage holding the viewport {@code [x, y, width, height]}
     * @param viewportOffset the element index in {@code viewport} at which the vector starts
     * @return {@code dest}
     */
    public static float[] unprojectInv(float[] dest, int destOffset, float[] src, int srcOffset, float[] winCoords, int winCoordsOffset, float[] viewport, int viewportOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return unprojectInv_mulAdd(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        float _viewportz = viewport[viewportOffset + 2];
        float _viewportw = viewport[viewportOffset + 3];
        float _self10 = src[srcOffset + 1];
        float _self11 = src[srcOffset + 4];
        float _self12 = src[srcOffset + 7];
        float _t8 = java.lang.Math.fma(2.0f, winCoords[winCoordsOffset] - viewport[viewportOffset], -_viewportz) / _viewportz;
        float _t9 = java.lang.Math.fma(2.0f, winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1], -_viewportw) / _viewportw;
        dest[destOffset] = java.lang.Math.fma(src[srcOffset], _t8, java.lang.Math.fma(src[srcOffset + 3], _t9, src[srcOffset + 6]));
        dest[destOffset + 1] = java.lang.Math.fma(_self10, _t8, java.lang.Math.fma(_self11, _t9, _self12));
        return dest;
    }

    /** {@code unprojectInv} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] unprojectInv_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] winCoords, int winCoordsOffset, float[] viewport, int viewportOffset) {
        float _viewportz = viewport[viewportOffset + 2];
        float _viewportw = viewport[viewportOffset + 3];
        float _self10 = src[srcOffset + 1];
        float _self11 = src[srcOffset + 4];
        float _self12 = src[srcOffset + 7];
        float _t8 = (2.0f * (winCoords[winCoordsOffset] - viewport[viewportOffset]) - _viewportz) / _viewportz;
        float _t9 = (2.0f * (winCoords[winCoordsOffset + 1] - viewport[viewportOffset + 1]) - _viewportw) / _viewportw;
        dest[destOffset] = src[srcOffset] * _t8 + (src[srcOffset + 3] * _t9 + src[srcOffset + 6]);
        dest[destOffset + 1] = _self10 * _t8 + (_self11 * _t9 + _self12);
        return dest;
    }

    /** {@link #unprojectInv(float[], int, float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer unprojectInv(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer winCoords, int winCoordsOffset, java.nio.FloatBuffer viewport, int viewportOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && winCoords.isDirect() && winCoords.order() == java.nio.ByteOrder.nativeOrder() && viewport.isDirect() && viewport.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.unprojectInv_unsafe(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        return Float3x3OpsKernelsTypedBuffer.unprojectInv_api(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
    }

    /** {@link #unprojectInv(float[], int, float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer unprojectInv(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer winCoords, int winCoordsOffset, java.nio.ByteBuffer viewport, int viewportOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && winCoords.isDirect() && winCoords.order() == java.nio.ByteOrder.nativeOrder() && viewport.isDirect() && viewport.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.unprojectInv_unsafe(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
        return Float3x3OpsKernelsByteBuffer.unprojectInv_api(dest, destOffset, src, srcOffset, winCoords, winCoordsOffset, viewport, viewportOffset);
    }

    /** {@link #unprojectInv(float[], int, float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long unprojectInv(long dest, long src, long winCoords, long viewport) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.unprojectInv_unsafe(dest, src, winCoords, viewport);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Compute the matrix-vector product {@code this * v} and store the result in {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @return {@code dest}
     */
    public static float[] mulVec3(float[] dest, int destOffset, float[] src, int srcOffset, float vX, float vY, float vZ) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _self10 = src[srcOffset + 1];
            float _self20 = src[srcOffset + 2];
            float _self11 = src[srcOffset + 4];
            float _self21 = src[srcOffset + 5];
            float _self12 = src[srcOffset + 7];
            float _self22 = src[srcOffset + 8];
            dest[destOffset] = java.lang.Math.fma(src[srcOffset + 6], vZ, java.lang.Math.fma(src[srcOffset], vX, src[srcOffset + 3] * vY));
            dest[destOffset + 1] = java.lang.Math.fma(_self12, vZ, java.lang.Math.fma(_self10, vX, _self11 * vY));
            dest[destOffset + 2] = java.lang.Math.fma(_self22, vZ, java.lang.Math.fma(_self20, vX, _self21 * vY));
            return dest;
        } else {
            float _self10 = src[srcOffset + 1];
            float _self20 = src[srcOffset + 2];
            float _self11 = src[srcOffset + 4];
            float _self21 = src[srcOffset + 5];
            float _self12 = src[srcOffset + 7];
            float _self22 = src[srcOffset + 8];
            dest[destOffset] = src[srcOffset + 6] * vZ + (src[srcOffset] * vX + src[srcOffset + 3] * vY);
            dest[destOffset + 1] = _self12 * vZ + (_self10 * vX + _self11 * vY);
            dest[destOffset + 2] = _self22 * vZ + (_self20 * vX + _self21 * vY);
            return dest;
        }
    }

    /** {@link #mulVec3(float[], int, float[], int, float, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer mulVec3(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float vX, float vY, float vZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.mulVec3_unsafe(dest, destOffset, src, srcOffset, vX, vY, vZ);
        return Float3x3OpsKernelsTypedBuffer.mulVec3_api(dest, destOffset, src, srcOffset, vX, vY, vZ);
    }

    /** {@link #mulVec3(float[], int, float[], int, float, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer mulVec3(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float vX, float vY, float vZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.mulVec3_unsafe(dest, destOffset, src, srcOffset, vX, vY, vZ);
        return Float3x3OpsKernelsByteBuffer.mulVec3_api(dest, destOffset, src, srcOffset, vX, vY, vZ);
    }

    /** {@link #mulVec3(float[], int, float[], int, float, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long mulVec3(long dest, long src, float vX, float vY, float vZ) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.mulVec3_unsafe(dest, src, vX, vY, vZ);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Compute the matrix-vector product {@code this * v} and store the result in {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param v the storage holding the right operand of the product
     * @param vOffset the element index in {@code v} at which the vector starts
     * @return {@code dest}
     */
    public static float[] mulVec3(float[] dest, int destOffset, float[] src, int srcOffset, float[] v, int vOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return mulVec3_mulAdd(dest, destOffset, src, srcOffset, v, vOffset);
        float _vx = v[vOffset];
        float _vy = v[vOffset + 1];
        float _vz = v[vOffset + 2];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = java.lang.Math.fma(src[srcOffset + 6], _vz, java.lang.Math.fma(src[srcOffset], _vx, src[srcOffset + 3] * _vy));
        dest[destOffset + 1] = java.lang.Math.fma(_self12, _vz, java.lang.Math.fma(_self10, _vx, _self11 * _vy));
        dest[destOffset + 2] = java.lang.Math.fma(_self22, _vz, java.lang.Math.fma(_self20, _vx, _self21 * _vy));
        return dest;
    }

    /** {@code mulVec3} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static float[] mulVec3_mulAdd(float[] dest, int destOffset, float[] src, int srcOffset, float[] v, int vOffset) {
        float _vx = v[vOffset];
        float _vy = v[vOffset + 1];
        float _vz = v[vOffset + 2];
        float _self10 = src[srcOffset + 1];
        float _self20 = src[srcOffset + 2];
        float _self11 = src[srcOffset + 4];
        float _self21 = src[srcOffset + 5];
        float _self12 = src[srcOffset + 7];
        float _self22 = src[srcOffset + 8];
        dest[destOffset] = src[srcOffset + 6] * _vz + (src[srcOffset] * _vx + src[srcOffset + 3] * _vy);
        dest[destOffset + 1] = _self12 * _vz + (_self10 * _vx + _self11 * _vy);
        dest[destOffset + 2] = _self22 * _vz + (_self20 * _vx + _self21 * _vy);
        return dest;
    }

    /** {@link #mulVec3(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer mulVec3(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.mulVec3_unsafe(dest, destOffset, src, srcOffset, v, vOffset);
        return Float3x3OpsKernelsTypedBuffer.mulVec3_api(dest, destOffset, src, srcOffset, v, vOffset);
    }

    /** {@link #mulVec3(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer mulVec3(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.mulVec3_unsafe(dest, destOffset, src, srcOffset, v, vOffset);
        return Float3x3OpsKernelsByteBuffer.mulVec3_api(dest, destOffset, src, srcOffset, v, vOffset);
    }

    /** {@link #mulVec3(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long mulVec3(long dest, long src, long v) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.mulVec3_unsafe(dest, src, v);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Transform the direction by this matrix, ignoring any translation, and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param vX the {@code x} component of the vector {@code (vX, vY)}
     * @param vY the {@code y} component of the vector {@code (vX, vY)}
     * @return {@code dest}
     */
    public static float[] transformDirection(float[] dest, int destOffset, float[] src, int srcOffset, float vX, float vY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _self10 = src[srcOffset + 1];
            float _self11 = src[srcOffset + 4];
            dest[destOffset] = java.lang.Math.fma(src[srcOffset], vX, src[srcOffset + 3] * vY);
            dest[destOffset + 1] = java.lang.Math.fma(_self10, vX, _self11 * vY);
            return dest;
        } else {
            float _self10 = src[srcOffset + 1];
            float _self11 = src[srcOffset + 4];
            dest[destOffset] = src[srcOffset] * vX + src[srcOffset + 3] * vY;
            dest[destOffset + 1] = _self10 * vX + _self11 * vY;
            return dest;
        }
    }

    /** {@link #transformDirection(float[], int, float[], int, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer transformDirection(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.transformDirection_unsafe(dest, destOffset, src, srcOffset, vX, vY);
        return Float3x3OpsKernelsTypedBuffer.transformDirection_api(dest, destOffset, src, srcOffset, vX, vY);
    }

    /** {@link #transformDirection(float[], int, float[], int, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer transformDirection(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.transformDirection_unsafe(dest, destOffset, src, srcOffset, vX, vY);
        return Float3x3OpsKernelsByteBuffer.transformDirection_api(dest, destOffset, src, srcOffset, vX, vY);
    }

    /** {@link #transformDirection(float[], int, float[], int, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long transformDirection(long dest, long src, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.transformDirection_unsafe(dest, src, vX, vY);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Transform the direction by this matrix, ignoring any translation, and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param v the storage holding the direction to transform
     * @param vOffset the element index in {@code v} at which the vector starts
     * @return {@code dest}
     */
    public static float[] transformDirection(float[] dest, int destOffset, float[] src, int srcOffset, float[] v, int vOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _vx = v[vOffset];
            float _vy = v[vOffset + 1];
            float _self10 = src[srcOffset + 1];
            float _self11 = src[srcOffset + 4];
            dest[destOffset] = java.lang.Math.fma(src[srcOffset], _vx, src[srcOffset + 3] * _vy);
            dest[destOffset + 1] = java.lang.Math.fma(_self10, _vx, _self11 * _vy);
            return dest;
        } else {
            float _vx = v[vOffset];
            float _vy = v[vOffset + 1];
            float _self10 = src[srcOffset + 1];
            float _self11 = src[srcOffset + 4];
            dest[destOffset] = src[srcOffset] * _vx + src[srcOffset + 3] * _vy;
            dest[destOffset + 1] = _self10 * _vx + _self11 * _vy;
            return dest;
        }
    }

    /** {@link #transformDirection(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer transformDirection(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.transformDirection_unsafe(dest, destOffset, src, srcOffset, v, vOffset);
        return Float3x3OpsKernelsTypedBuffer.transformDirection_api(dest, destOffset, src, srcOffset, v, vOffset);
    }

    /** {@link #transformDirection(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer transformDirection(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.transformDirection_unsafe(dest, destOffset, src, srcOffset, v, vOffset);
        return Float3x3OpsKernelsByteBuffer.transformDirection_api(dest, destOffset, src, srcOffset, v, vOffset);
    }

    /** {@link #transformDirection(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long transformDirection(long dest, long src, long v) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.transformDirection_unsafe(dest, src, v);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Transform the position by this matrix, treating it as a point with an implicit {@code w = 1},
     * and store the result in {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param vX the {@code x} component of the vector {@code (vX, vY)}
     * @param vY the {@code y} component of the vector {@code (vX, vY)}
     * @return {@code dest}
     */
    public static float[] transformPosition(float[] dest, int destOffset, float[] src, int srcOffset, float vX, float vY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _self10 = src[srcOffset + 1];
            float _self11 = src[srcOffset + 4];
            float _self12 = src[srcOffset + 7];
            dest[destOffset] = java.lang.Math.fma(src[srcOffset], vX, java.lang.Math.fma(src[srcOffset + 3], vY, src[srcOffset + 6]));
            dest[destOffset + 1] = java.lang.Math.fma(_self10, vX, java.lang.Math.fma(_self11, vY, _self12));
            return dest;
        } else {
            float _self10 = src[srcOffset + 1];
            float _self11 = src[srcOffset + 4];
            float _self12 = src[srcOffset + 7];
            dest[destOffset] = src[srcOffset] * vX + (src[srcOffset + 3] * vY + src[srcOffset + 6]);
            dest[destOffset + 1] = _self10 * vX + (_self11 * vY + _self12);
            return dest;
        }
    }

    /** {@link #transformPosition(float[], int, float[], int, float, float)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer transformPosition(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.transformPosition_unsafe(dest, destOffset, src, srcOffset, vX, vY);
        return Float3x3OpsKernelsTypedBuffer.transformPosition_api(dest, destOffset, src, srcOffset, vX, vY);
    }

    /** {@link #transformPosition(float[], int, float[], int, float, float)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer transformPosition(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.transformPosition_unsafe(dest, destOffset, src, srcOffset, vX, vY);
        return Float3x3OpsKernelsByteBuffer.transformPosition_api(dest, destOffset, src, srcOffset, vX, vY);
    }

    /** {@link #transformPosition(float[], int, float[], int, float, float)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long transformPosition(long dest, long src, float vX, float vY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.transformPosition_unsafe(dest, src, vX, vY);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Transform the position by this matrix, treating it as a point with an implicit {@code w = 1},
     * and store the result in {@code dest}.
     * <p>
     * Valid input: the elements accessed must lie within the given storage.
     *
     * @param dest the destination
     * @param destOffset the element index in {@code dest} at which the vector starts
     * @param src the storage holding the matrix
     * @param srcOffset the element index in {@code src} at which the matrix starts
     * @param v the storage holding the position to transform
     * @param vOffset the element index in {@code v} at which the vector starts
     * @return {@code dest}
     */
    public static float[] transformPosition(float[] dest, int destOffset, float[] src, int srcOffset, float[] v, int vOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            float _vx = v[vOffset];
            float _vy = v[vOffset + 1];
            float _self10 = src[srcOffset + 1];
            float _self11 = src[srcOffset + 4];
            float _self12 = src[srcOffset + 7];
            dest[destOffset] = java.lang.Math.fma(src[srcOffset], _vx, java.lang.Math.fma(src[srcOffset + 3], _vy, src[srcOffset + 6]));
            dest[destOffset + 1] = java.lang.Math.fma(_self10, _vx, java.lang.Math.fma(_self11, _vy, _self12));
            return dest;
        } else {
            float _vx = v[vOffset];
            float _vy = v[vOffset + 1];
            float _self10 = src[srcOffset + 1];
            float _self11 = src[srcOffset + 4];
            float _self12 = src[srcOffset + 7];
            dest[destOffset] = src[srcOffset] * _vx + (src[srcOffset + 3] * _vy + src[srcOffset + 6]);
            dest[destOffset + 1] = _self10 * _vx + (_self11 * _vy + _self12);
            return dest;
        }
    }

    /** {@link #transformPosition(float[], int, float[], int, float[], int)} on {@link java.nio.FloatBuffer} storage. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.FloatBuffer transformPosition(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, java.nio.FloatBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsTypedBuffer.transformPosition_unsafe(dest, destOffset, src, srcOffset, v, vOffset);
        return Float3x3OpsKernelsTypedBuffer.transformPosition_api(dest, destOffset, src, srcOffset, v, vOffset);
    }

    /** {@link #transformPosition(float[], int, float[], int, float[], int)} on {@link java.nio.ByteBuffer} storage; the {@code *Offset} parameters are byte offsets, not element indices. <p>Valid input: as for that overload; the elements accessed must lie within the given storage. */
    public static java.nio.ByteBuffer transformPosition(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, java.nio.ByteBuffer v, int vOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder() && v.isDirect() && v.order() == java.nio.ByteOrder.nativeOrder()) return Float3x3OpsKernelsByteBuffer.transformPosition_unsafe(dest, destOffset, src, srcOffset, v, vOffset);
        return Float3x3OpsKernelsByteBuffer.transformPosition_api(dest, destOffset, src, srcOffset, v, vOffset);
    }

    /** {@link #transformPosition(float[], int, float[], int, float[], int)} on storage addressed by a raw native address - each address points at the first element, so there are no offsets.
     * <p>
     * Valid input: as for that overload; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only) */
    public static long transformPosition(long dest, long src, long v) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) return Float3x3OpsKernelsAddress.transformPosition_unsafe(dest, src, v);
        throw new UnsupportedOperationException("raw long address transform requires storeLoadBackend=UNSAFE");
    }

    /**
     * Copy one Float3x3 (9 floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     */
    public static float[] copy(float[] dest, int destOffset, float[] src, int srcOffset) {
        return copy(dest, destOffset, src, srcOffset, 1);
    }

    /**
     * Bulk-copy {@code count} consecutive Float3x3 values ({@code count * 9} floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     */
    public static float[] copy(float[] dest, int destOffset, float[] src, int srcOffset, int count) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) {
            java.util.Objects.checkFromIndexSize(srcOffset, count > 238609294 ? -1 : count * 9, src.length);
            java.util.Objects.checkFromIndexSize(destOffset, count > 238609294 ? -1 : count * 9, dest.length);
            UnsafeOpsHolder.U.copyMemory(src, UnsafeCopy.FLOAT_ARRAY_BASE + srcOffset * 4L, dest, UnsafeCopy.FLOAT_ARRAY_BASE + destOffset * 4L, count * 36L);
            return dest;
        }
        if (count < 0) return dest;
        if (count > 238609294) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 9;
        for (int _i = 0; _i < n; _i++)
            dest[destOffset + _i] = src[srcOffset + _i];
        return dest;
    }

    /**
     * Copy one Float3x3 (9 floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     */
    public static float[] copy(float[] dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        return copy(dest, destOffset, src, srcOffset, 1);
    }

    /**
     * Bulk-copy {@code count} consecutive Float3x3 values ({@code count * 9} floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     */
    public static float[] copy(float[] dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, int count) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            java.util.Objects.checkFromIndexSize(destOffset, count > 238609294 ? -1 : count * 9, dest.length);
            UnsafeOpsHolder.U.copyMemory(null, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 4L, dest, UnsafeCopy.FLOAT_ARRAY_BASE + destOffset * 4L, count * 36L);
            return dest;
        }
        if (count < 0) return dest;
        if (count > 238609294) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 9;
        for (int _i = 0; _i < n; _i++)
            dest[destOffset + _i] = src.get(srcOffset + _i);
        return dest;
    }

    /**
     * Copy one Float3x3 (9 floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * {@code srcOffset} is a byte offset, not an element index.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     */
    public static float[] copy(float[] dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        return copy(dest, destOffset, src, srcOffset, 1);
    }

    /**
     * Bulk-copy {@code count} consecutive Float3x3 values ({@code count * 9} floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * {@code srcOffset} is a byte offset, not an element index.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     */
    public static float[] copy(float[] dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, int count) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            java.util.Objects.checkFromIndexSize(destOffset, count > 238609294 ? -1 : count * 9, dest.length);
            UnsafeOpsHolder.U.copyMemory(null, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset, dest, UnsafeCopy.FLOAT_ARRAY_BASE + destOffset * 4L, count * 36L);
            return dest;
        }
        if (count < 0) return dest;
        if (count > 238609294) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 9;
        for (int _i = 0; _i < n; _i++)
            dest[destOffset + _i] = src.getFloat(srcOffset + _i * 4);
        return dest;
    }

    /**
     * Copy one Float3x3 (9 floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only)
     */
    public static float[] copy(float[] dest, int destOffset, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) {
            java.util.Objects.checkFromIndexSize(destOffset, 9, dest.length);
            UnsafeOpsHolder.U.copyMemory(null, src, dest, UnsafeCopy.FLOAT_ARRAY_BASE + destOffset * 4L, 36L);
            return dest;
        }
        throw new UnsupportedOperationException("raw long address copy requires storeLoadBackend=UNSAFE");
    }

    /**
     * Bulk-copy {@code count} consecutive Float3x3 values ({@code count * 9} floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only)
     */
    public static float[] copy(float[] dest, int destOffset, long src, int count) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) {
            java.util.Objects.checkFromIndexSize(destOffset, count > 238609294 ? -1 : count * 9, dest.length);
            UnsafeOpsHolder.U.copyMemory(null, src, dest, UnsafeCopy.FLOAT_ARRAY_BASE + destOffset * 4L, count * 36L);
            return dest;
        }
        throw new UnsupportedOperationException("raw long address copy requires storeLoadBackend=UNSAFE");
    }

    /**
     * Copy one Float3x3 (9 floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     */
    public static java.nio.FloatBuffer copy(java.nio.FloatBuffer dest, int destOffset, float[] src, int srcOffset) {
        return copy(dest, destOffset, src, srcOffset, 1);
    }

    /**
     * Bulk-copy {@code count} consecutive Float3x3 values ({@code count * 9} floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     */
    public static java.nio.FloatBuffer copy(java.nio.FloatBuffer dest, int destOffset, float[] src, int srcOffset, int count) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) {
            java.util.Objects.checkFromIndexSize(srcOffset, count > 238609294 ? -1 : count * 9, src.length);
            UnsafeOpsHolder.U.copyMemory(src, UnsafeCopy.FLOAT_ARRAY_BASE + srcOffset * 4L, null, UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 4L, count * 36L);
            return dest;
        }
        if (count < 0) return dest;
        if (count > 238609294) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 9;
        for (int _i = 0; _i < n; _i++)
            dest.put(destOffset + _i, src[srcOffset + _i]);
        return dest;
    }

    /**
     * Copy one Float3x3 (9 floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     */
    public static java.nio.FloatBuffer copy(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        return copy(dest, destOffset, src, srcOffset, 1);
    }

    /**
     * Bulk-copy {@code count} consecutive Float3x3 values ({@code count * 9} floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     */
    public static java.nio.FloatBuffer copy(java.nio.FloatBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, int count) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            UnsafeOpsHolder.U.copyMemory(null, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 4L, null, UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 4L, count * 36L);
            return dest;
        }
        if (count < 0) return dest;
        if (count > 238609294) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 9;
        for (int _i = 0; _i < n; _i++)
            dest.put(destOffset + _i, src.get(srcOffset + _i));
        return dest;
    }

    /**
     * Copy one Float3x3 (9 floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * {@code srcOffset} is a byte offset, not an element index.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     */
    public static java.nio.FloatBuffer copy(java.nio.FloatBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        return copy(dest, destOffset, src, srcOffset, 1);
    }

    /**
     * Bulk-copy {@code count} consecutive Float3x3 values ({@code count * 9} floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * {@code srcOffset} is a byte offset, not an element index.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     */
    public static java.nio.FloatBuffer copy(java.nio.FloatBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, int count) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            UnsafeOpsHolder.U.copyMemory(null, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset, null, UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 4L, count * 36L);
            return dest;
        }
        if (count < 0) return dest;
        if (count > 238609294) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 9;
        for (int _i = 0; _i < n; _i++)
            dest.put(destOffset + _i, src.getFloat(srcOffset + _i * 4));
        return dest;
    }

    /**
     * Copy one Float3x3 (9 floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only)
     */
    public static java.nio.FloatBuffer copy(java.nio.FloatBuffer dest, int destOffset, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) {
            UnsafeOpsHolder.U.copyMemory(null, src, null, UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 4L, 36L);
            return dest;
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.hasArray() && dest.order() == java.nio.ByteOrder.nativeOrder() && destOffset >= 0 && destOffset <= dest.limit() - 9) {
            java.util.Objects.checkFromIndexSize(dest.arrayOffset() + destOffset, 9, dest.array().length);
            UnsafeOpsHolder.U.copyMemory(null, src, dest.array(), UnsafeCopy.FLOAT_ARRAY_BASE + (dest.arrayOffset() + destOffset) * 4L, 36L);
            return dest;
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) {
            for (int _i = 0; _i < 9; _i++)
                dest.put(destOffset + _i, UnsafeOpsHolder.U.getFloat(src + _i * 4L));
            return dest;
        }
        throw new UnsupportedOperationException("raw long address copy requires storeLoadBackend=UNSAFE");
    }

    /**
     * Bulk-copy {@code count} consecutive Float3x3 values ({@code count * 9} floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only)
     */
    public static java.nio.FloatBuffer copy(java.nio.FloatBuffer dest, int destOffset, long src, int count) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) {
            UnsafeOpsHolder.U.copyMemory(null, src, null, UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset * 4L, count * 36L);
            return dest;
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.hasArray() && dest.order() == java.nio.ByteOrder.nativeOrder() && destOffset >= 0 && (count > 238609294 ? -1 : count * 9) >= 0 && destOffset <= dest.limit() - (count > 238609294 ? -1 : count * 9)) {
            java.util.Objects.checkFromIndexSize(dest.arrayOffset() + destOffset, count > 238609294 ? -1 : count * 9, dest.array().length);
            UnsafeOpsHolder.U.copyMemory(null, src, dest.array(), UnsafeCopy.FLOAT_ARRAY_BASE + (dest.arrayOffset() + destOffset) * 4L, count * 36L);
            return dest;
        }
        return copy_sb21a46f0_1(dest, destOffset, src, count);
    }

    /** Piece 2 of {@code copy}, split to fit the inline budget; reached only through it. */
    private static java.nio.FloatBuffer copy_sb21a46f0_1(java.nio.FloatBuffer dest, int destOffset, long src, int count) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) {
            if (count < 0) return dest;
            if (count > 238609294) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
            int n = count * 9;
            for (int _i = 0; _i < n; _i++)
                dest.put(destOffset + _i, UnsafeOpsHolder.U.getFloat(src + _i * 4L));
            return dest;
        }
        throw new UnsupportedOperationException("raw long address copy requires storeLoadBackend=UNSAFE");
    }

    /**
     * Copy one Float3x3 (9 floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * {@code destOffset} is a byte offset, not an element index.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     */
    public static java.nio.ByteBuffer copy(java.nio.ByteBuffer dest, int destOffset, float[] src, int srcOffset) {
        return copy(dest, destOffset, src, srcOffset, 1);
    }

    /**
     * Bulk-copy {@code count} consecutive Float3x3 values ({@code count * 9} floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * {@code destOffset} is a byte offset, not an element index.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     */
    public static java.nio.ByteBuffer copy(java.nio.ByteBuffer dest, int destOffset, float[] src, int srcOffset, int count) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) {
            java.util.Objects.checkFromIndexSize(srcOffset, count > 238609294 ? -1 : count * 9, src.length);
            UnsafeOpsHolder.U.copyMemory(src, UnsafeCopy.FLOAT_ARRAY_BASE + srcOffset * 4L, null, UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, count * 36L);
            return dest;
        }
        if (count < 0) return dest;
        if (count > 238609294) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 9;
        for (int _i = 0; _i < n; _i++)
            dest.putFloat(destOffset + _i * 4, src[srcOffset + _i]);
        return dest;
    }

    /**
     * Copy one Float3x3 (9 floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * {@code destOffset} is a byte offset, not an element index.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     */
    public static java.nio.ByteBuffer copy(java.nio.ByteBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset) {
        return copy(dest, destOffset, src, srcOffset, 1);
    }

    /**
     * Bulk-copy {@code count} consecutive Float3x3 values ({@code count * 9} floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * {@code destOffset} is a byte offset, not an element index.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     */
    public static java.nio.ByteBuffer copy(java.nio.ByteBuffer dest, int destOffset, java.nio.FloatBuffer src, int srcOffset, int count) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            UnsafeOpsHolder.U.copyMemory(null, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 4L, null, UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, count * 36L);
            return dest;
        }
        if (count < 0) return dest;
        if (count > 238609294) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 9;
        for (int _i = 0; _i < n; _i++)
            dest.putFloat(destOffset + _i * 4, src.get(srcOffset + _i));
        return dest;
    }

    /**
     * Copy one Float3x3 (9 floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * {@code destOffset} and {@code srcOffset} are byte offsets, not element indices.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     */
    public static java.nio.ByteBuffer copy(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset) {
        return copy(dest, destOffset, src, srcOffset, 1);
    }

    /**
     * Bulk-copy {@code count} consecutive Float3x3 values ({@code count * 9} floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * {@code destOffset} and {@code srcOffset} are byte offsets, not element indices.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     */
    public static java.nio.ByteBuffer copy(java.nio.ByteBuffer dest, int destOffset, java.nio.ByteBuffer src, int srcOffset, int count) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder() && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            UnsafeOpsHolder.U.copyMemory(null, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset, null, UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, count * 36L);
            return dest;
        }
        if (count < 0) return dest;
        if (count > 238609294) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
        int n = count * 9;
        for (int _i = 0; _i < n; _i++)
            dest.putFloat(destOffset + _i * 4, src.getFloat(srcOffset + _i * 4));
        return dest;
    }

    /**
     * Copy one Float3x3 (9 floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * {@code destOffset} is a byte offset, not an element index.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only)
     */
    public static java.nio.ByteBuffer copy(java.nio.ByteBuffer dest, int destOffset, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) {
            UnsafeOpsHolder.U.copyMemory(null, src, null, UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, 36L);
            return dest;
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.hasArray() && dest.order() == java.nio.ByteOrder.nativeOrder() && destOffset >= 0 && destOffset <= dest.limit() - 36) {
            java.util.Objects.checkFromIndexSize(dest.arrayOffset() + destOffset, 36, dest.array().length);
            UnsafeOpsHolder.U.copyMemory(null, src, dest.array(), UnsafeCopy.BYTE_ARRAY_BASE + (dest.arrayOffset() + destOffset), 36L);
            return dest;
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) {
            for (int _i = 0; _i < 9; _i++)
                dest.putFloat(destOffset + _i * 4, UnsafeOpsHolder.U.getFloat(src + _i * 4L));
            return dest;
        }
        throw new UnsupportedOperationException("raw long address copy requires storeLoadBackend=UNSAFE");
    }

    /**
     * Bulk-copy {@code count} consecutive Float3x3 values ({@code count * 9} floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * {@code destOffset} is a byte offset, not an element index.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements accessed must lie within the given storage.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only)
     */
    public static java.nio.ByteBuffer copy(java.nio.ByteBuffer dest, int destOffset, long src, int count) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isDirect() && !dest.isReadOnly() && dest.order() == java.nio.ByteOrder.nativeOrder()) {
            UnsafeOpsHolder.U.copyMemory(null, src, null, UnsafeOpsHolder.U.getLong(dest, UnsafeCopy.BB_ADDRESS_OFFSET) + destOffset, count * 36L);
            return dest;
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.hasArray() && dest.order() == java.nio.ByteOrder.nativeOrder() && destOffset >= 0 && (count > 59652323 ? -1 : count * 36) >= 0 && destOffset <= dest.limit() - (count > 59652323 ? -1 : count * 36)) {
            java.util.Objects.checkFromIndexSize(dest.arrayOffset() + destOffset, count > 59652323 ? -1 : count * 36, dest.array().length);
            UnsafeOpsHolder.U.copyMemory(null, src, dest.array(), UnsafeCopy.BYTE_ARRAY_BASE + (dest.arrayOffset() + destOffset), count * 36L);
            return dest;
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) {
            if (count < 0) return dest;
            if (count > 238609294) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
            int n = count * 9;
            for (int _i = 0; _i < n; _i++)
                dest.putFloat(destOffset + _i * 4, UnsafeOpsHolder.U.getFloat(src + _i * 4L));
            return dest;
        }
        throw new UnsupportedOperationException("raw long address copy requires storeLoadBackend=UNSAFE");
    }

    /**
     * Copy one Float3x3 (9 floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * <p>
     * Valid input: any value, including NaN and infinities; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only)
     */
    public static long copy(long dest, float[] src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) {
            java.util.Objects.checkFromIndexSize(srcOffset, 9, src.length);
            UnsafeOpsHolder.U.copyMemory(src, UnsafeCopy.FLOAT_ARRAY_BASE + srcOffset * 4L, null, dest, 36L);
            return dest;
        }
        throw new UnsupportedOperationException("raw long address copy requires storeLoadBackend=UNSAFE");
    }

    /**
     * Bulk-copy {@code count} consecutive Float3x3 values ({@code count * 9} floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * <p>
     * Valid input: any value, including NaN and infinities; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only)
     */
    public static long copy(long dest, float[] src, int srcOffset, int count) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) {
            java.util.Objects.checkFromIndexSize(srcOffset, count > 238609294 ? -1 : count * 9, src.length);
            UnsafeOpsHolder.U.copyMemory(src, UnsafeCopy.FLOAT_ARRAY_BASE + srcOffset * 4L, null, dest, count * 36L);
            return dest;
        }
        throw new UnsupportedOperationException("raw long address copy requires storeLoadBackend=UNSAFE");
    }

    /**
     * Copy one Float3x3 (9 floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * <p>
     * Valid input: any value, including NaN and infinities; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only)
     */
    public static long copy(long dest, java.nio.FloatBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            UnsafeOpsHolder.U.copyMemory(null, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 4L, null, dest, 36L);
            return dest;
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.hasArray() && src.order() == java.nio.ByteOrder.nativeOrder() && srcOffset >= 0 && srcOffset <= src.limit() - 9) {
            java.util.Objects.checkFromIndexSize(src.arrayOffset() + srcOffset, 9, src.array().length);
            UnsafeOpsHolder.U.copyMemory(src.array(), UnsafeCopy.FLOAT_ARRAY_BASE + (src.arrayOffset() + srcOffset) * 4L, null, dest, 36L);
            return dest;
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) {
            for (int _i = 0; _i < 9; _i++)
                UnsafeOpsHolder.U.putFloat(dest + _i * 4L, src.get(srcOffset + _i));
            return dest;
        }
        throw new UnsupportedOperationException("raw long address copy requires storeLoadBackend=UNSAFE");
    }

    /**
     * Bulk-copy {@code count} consecutive Float3x3 values ({@code count * 9} floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * <p>
     * Valid input: any value, including NaN and infinities; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only)
     */
    public static long copy(long dest, java.nio.FloatBuffer src, int srcOffset, int count) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            UnsafeOpsHolder.U.copyMemory(null, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset * 4L, null, dest, count * 36L);
            return dest;
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.hasArray() && src.order() == java.nio.ByteOrder.nativeOrder() && srcOffset >= 0 && (count > 238609294 ? -1 : count * 9) >= 0 && srcOffset <= src.limit() - (count > 238609294 ? -1 : count * 9)) {
            java.util.Objects.checkFromIndexSize(src.arrayOffset() + srcOffset, count > 238609294 ? -1 : count * 9, src.array().length);
            UnsafeOpsHolder.U.copyMemory(src.array(), UnsafeCopy.FLOAT_ARRAY_BASE + (src.arrayOffset() + srcOffset) * 4L, null, dest, count * 36L);
            return dest;
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) {
            if (count < 0) return dest;
            if (count > 238609294) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
            int n = count * 9;
            for (int _i = 0; _i < n; _i++)
                UnsafeOpsHolder.U.putFloat(dest + _i * 4L, src.get(srcOffset + _i));
            return dest;
        }
        throw new UnsupportedOperationException("raw long address copy requires storeLoadBackend=UNSAFE");
    }

    /**
     * Copy one Float3x3 (9 floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * {@code srcOffset} is a byte offset, not an element index.
     * <p>
     * Valid input: any value, including NaN and infinities; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only)
     */
    public static long copy(long dest, java.nio.ByteBuffer src, int srcOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            UnsafeOpsHolder.U.copyMemory(null, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset, null, dest, 36L);
            return dest;
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.hasArray() && src.order() == java.nio.ByteOrder.nativeOrder() && srcOffset >= 0 && srcOffset <= src.limit() - 36) {
            java.util.Objects.checkFromIndexSize(src.arrayOffset() + srcOffset, 36, src.array().length);
            UnsafeOpsHolder.U.copyMemory(src.array(), UnsafeCopy.BYTE_ARRAY_BASE + (src.arrayOffset() + srcOffset), null, dest, 36L);
            return dest;
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) {
            for (int _i = 0; _i < 9; _i++)
                UnsafeOpsHolder.U.putFloat(dest + _i * 4L, src.getFloat(srcOffset + _i * 4));
            return dest;
        }
        throw new UnsupportedOperationException("raw long address copy requires storeLoadBackend=UNSAFE");
    }

    /**
     * Bulk-copy {@code count} consecutive Float3x3 values ({@code count * 9} floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * {@code srcOffset} is a byte offset, not an element index.
     * <p>
     * Valid input: any value, including NaN and infinities; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only)
     */
    public static long copy(long dest, java.nio.ByteBuffer src, int srcOffset, int count) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isDirect() && src.order() == java.nio.ByteOrder.nativeOrder()) {
            UnsafeOpsHolder.U.copyMemory(null, UnsafeOpsHolder.U.getLong(src, UnsafeCopy.BB_ADDRESS_OFFSET) + srcOffset, null, dest, count * 36L);
            return dest;
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.hasArray() && src.order() == java.nio.ByteOrder.nativeOrder() && srcOffset >= 0 && (count > 59652323 ? -1 : count * 36) >= 0 && srcOffset <= src.limit() - (count > 59652323 ? -1 : count * 36)) {
            java.util.Objects.checkFromIndexSize(src.arrayOffset() + srcOffset, count > 59652323 ? -1 : count * 36, src.array().length);
            UnsafeOpsHolder.U.copyMemory(src.array(), UnsafeCopy.BYTE_ARRAY_BASE + (src.arrayOffset() + srcOffset), null, dest, count * 36L);
            return dest;
        }
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) {
            if (count < 0) return dest;
            if (count > 238609294) throw new IndexOutOfBoundsException("count " + count + " exceeds the addressable range");
            int n = count * 9;
            for (int _i = 0; _i < n; _i++)
                UnsafeOpsHolder.U.putFloat(dest + _i * 4L, src.getFloat(srcOffset + _i * 4));
            return dest;
        }
        throw new UnsupportedOperationException("raw long address copy requires storeLoadBackend=UNSAFE");
    }

    /**
     * Copy one Float3x3 (9 floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * <p>
     * Valid input: any value, including NaN and infinities; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only)
     */
    public static long copy(long dest, long src) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) {
            UnsafeOpsHolder.U.copyMemory(null, src, null, dest, 36L);
            return dest;
        }
        throw new UnsupportedOperationException("raw long address copy requires storeLoadBackend=UNSAFE");
    }

    /**
     * Bulk-copy {@code count} consecutive Float3x3 values ({@code count * 9} floats) from {@code src}
     * to {@code dest}, translating between their storage backings. Returns {@code dest}.
     * The source and destination ranges must not overlap unless they are identical.
     * <p>
     * Valid input: any value, including NaN and infinities; the memory at each address must be accessible for all the elements.
     *
     * @throws UnsupportedOperationException if the API store/load backend is active (JDK 9 / JDK 17 variants only)
     */
    public static long copy(long dest, long src, int count) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE) {
            UnsafeOpsHolder.U.copyMemory(null, src, null, dest, count * 36L);
            return dest;
        }
        throw new UnsupportedOperationException("raw long address copy requires storeLoadBackend=UNSAFE");
    }
}
