package com.innowise.rudkovskii.miniSpring.entity.customAnnotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * Marks classes as components
 * all components creates and stores in MiniApplicationContext
 */
@Retention(RetentionPolicy.RUNTIME)
public @interface Component {
}
