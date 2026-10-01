// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2;

/**
 * Configure JOML before the first call that initializes {@link Joml}. For example,
 * call these setters before using a factory or an {@code *Ops} method. JOML reads
 * the settings once so the JIT can treat them as constants. A concurrent setter
 * either takes effect or throws {@link IllegalStateException}.
 *
 * <p>Setters override the corresponding system properties. Values ignore case.
 * An invalid value produces one warning on {@code System.err}.</p>
 * <ul>
 *   <li>{@code -Djoml.returnNew=true} or {@code false} (default).
 *       A bare {@code -Djoml.returnNew} means {@code true}. An invalid value keeps the default.</li>
 *   <li>{@code -Djoml.storeLoadBackend=api} or {@code unsafe}. An empty, missing or invalid
 *       value selects UNSAFE when available and API otherwise. Requesting an unavailable
 *       UNSAFE backend logs a warning and selects API.</li>
 *   <li>{@code -Djoml.vectorApi=true} or {@code false}. A bare flag enables SIMD.
 *       By default JOML uses SIMD when {@code jdk.incubator.vector} is present.
 *       An invalid value disables SIMD. The module is required even if you call
 *       {@code setVectorApi(true)}.</li>
 * </ul>
 * <p>The backend and Vector API settings ignore surrounding whitespace.</p>
 *
 * <p>With {@code returnNew} enabled, calls such as {@code v.add(o)}, {@code m.mul(n)}
 * and {@code q.normalize()} leave the receiver unchanged and return a new instance.
 * The setters {@code set*}, {@code make*}, {@code load*}, {@code composeTRS*} and
 * {@code targetTo} still update and return {@code this}.</p>
 *
 * <p>The UNSAFE backend uses {@code jdk.internal.misc.Unsafe} if you export the package
 * with {@code --add-exports java.base/jdk.internal.misc=org.joml2} (use {@code ALL-UNNAMED}
 * on the class path). This avoids a warning and reduces the bytecode per access. See
 * {@link StoreLoadBackend#UNSAFE}. Otherwise, JOML uses {@code sun.misc.Unsafe}. Its first
 * access prints a warning on JDK 24+ (JEP 498) unless the JVM runs with
 * {@code --sun-misc-unsafe-memory-access=allow}. Use {@code -Djoml.storeLoadBackend=api}
 * to avoid Unsafe entirely.</p>
 */
public final class JomlConfig {
    private JomlConfig() {}
    static volatile Boolean returnNewOverride;
    static volatile StoreLoadBackend storeLoadBackendOverride;
    static volatile Boolean vectorApiOverride;
    static volatile boolean jomlInitialized;

    /**
     * Choose whether operations such as {@code v.add(o)} return a new instance
     * or modify the receiver. This overrides {@code joml.returnNew}. Setters still
     * update the receiver. The setting has no effect on immutable records or values.
     * <p>
     * Valid input: any value.
     *
     * @param value {@code true} to return a new instance
     * @throws IllegalStateException if {@code Joml} has already been initialized
     */
    public static void setReturnNew(boolean value) {
        synchronized (JomlConfig.class) {
            requireNotFrozen();
            returnNewOverride = value;
        }
    }

    /**
     * Select how the generated store/load methods access native memory
     * (equivalent to launching with {@code -Djoml.storeLoadBackend=...}).
     * {@link StoreLoadBackend#UNSAFE} on a JVM without {@code sun.misc.Unsafe} logs
     * one warning on {@code System.err} and resolves to {@link StoreLoadBackend#API}.
     * <p>
     * Valid input: any value.
     *
     * @param backend the backend to use
     * @throws IllegalStateException if {@code Joml} has already been initialized
     */
    public static void setStoreLoadBackend(StoreLoadBackend backend) {
        synchronized (JomlConfig.class) {
            requireNotFrozen();
            storeLoadBackendOverride = backend;
        }
    }

    /**
     * Enable or disable SIMD kernels in {@code *Ops}. This overrides {@code joml.vectorApi}
     * in either direction. For example, {@code setVectorApi(true)} enables SIMD even with
     * {@code -Djoml.vectorApi=false} if the Vector API is available. In scalar builds,
     * {@code Joml.VECTOR_API} is always {@code false}.
     * <p>
     * Valid input: any value.
     *
     * @param enabled {@code false} to force the scalar paths, {@code true} to use the
     *                Vector API when the module is present
     * @throws IllegalStateException if the flags have already been frozen
     */
    public static void setVectorApi(boolean enabled) {
        synchronized (JomlConfig.class) {
            requireNotFrozen();
            vectorApiOverride = enabled;
        }
    }

    /**
     * Joml takes the same lock as the setters before reading any flag. Otherwise a
     * setter could pass the check, lose the race and silently miss initialization.
     */
    static void freeze() {
        synchronized (JomlConfig.class) {
            jomlInitialized = true;
        }
    }

    private static void requireNotFrozen() {
        if (jomlInitialized) throw new IllegalStateException(alreadyInitializedMessage());
    }

    private static String alreadyInitializedMessage() {
        return "JomlConfig setters must be called before the first use of any Joml method or *Ops class: "
             + "the flags have already been class-initialized into static final fields and are frozen.";
    }
}
