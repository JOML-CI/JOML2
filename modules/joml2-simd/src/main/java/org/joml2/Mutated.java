// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Identifies the object a mutable operation updates.
 *
 * <p>On a parameter, this annotation marks the destination. For example,
 * {@code add(Float3R other, @Mutated Float3 dest)} writes the sum to {@code dest}
 * and returns it without allocating. The receiver and other arguments are read-only.
 *
 * <p>On a method, it marks an update to the receiver. For example,
 * {@code @Mutated Float3 add(Float3R other)} normally updates and returns {@code this}.
 * If {@link Joml#RETURN_NEW} is enabled, it leaves {@code this} unchanged and returns
 * a new object. Enable this with {@code -Djoml.returnNew=true} or
 * {@code JomlConfig.setReturnNew(true)}.
 *
 * <p>Tools can inspect this annotation at runtime. It appears only in mutable variants.
 */
@Target({ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface Mutated {
}
