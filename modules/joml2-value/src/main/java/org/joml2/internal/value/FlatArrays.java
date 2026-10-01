// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.value;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Arrays;
import java.util.Objects;

/**
 * Array support for value records. To store elements inline, use
 * {@code --add-exports java.base/jdk.internal.value=org.joml2} or export to {@code ALL-UNNAMED}
 * on the classpath. Otherwise {@code newArray} returns a regular array.
 *
 * <p>Flat arrays reject {@code null} with {@link NullPointerException}. Their elements are
 * non-atomic, so synchronize concurrent reads and writes to avoid torn values. This class is
 * internal.
 */
public final class FlatArrays {

    private FlatArrays() {}

    /**
     * Handle for {@code ValueClass.newNullRestrictedNonAtomicArray(Class, int, Object)}.
     * A missing export or a change to the internal JDK API leaves this field null.
     */
    private static final MethodHandle NEW_ARRAY = newArrayHandle();

    private static MethodHandle newArrayHandle() {
        try {
            return MethodHandles.lookup().findStatic(Class.forName("jdk.internal.value.ValueClass"),
                    "newNullRestrictedNonAtomicArray",
                    MethodType.methodType(Object[].class, Class.class, int.class, Object.class));
        } catch (ReflectiveOperationException | RuntimeException | LinkageError e) {
            return null;
        }
    }

    /** True if {@link #newArray} creates flat arrays. */
    public static final boolean FLAT = NEW_ARRAY != null;

    /**
     * Create an array of {@code length} values of {@code type} and fill it with {@code init}.
     * When {@link #FLAT} is true, the array stores each value inline.
     *
     * @throws NullPointerException if {@code init} is null
     * @throws NegativeArraySizeException if {@code length} is negative
     */
    public static Object[] newArray(Class<?> type, int length, Object init) {
        Objects.requireNonNull(init, "init");
        // Some JDK builds throw IllegalArgumentException here. Match Java array creation.
        if (length < 0) throw new NegativeArraySizeException(Integer.toString(length));
        if (NEW_ARRAY != null) {
            try {
                return (Object[]) NEW_ARRAY.invokeExact(type, length, init);
            } catch (RuntimeException | Error e) {
                throw e;
            } catch (Throwable t) {
                throw new AssertionError(t);
            }
        }
        Object[] a = (Object[]) java.lang.reflect.Array.newInstance(type, length);
        Arrays.fill(a, init);
        return a;
    }
}
