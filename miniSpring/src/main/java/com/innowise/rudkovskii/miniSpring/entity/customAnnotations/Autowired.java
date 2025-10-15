package com.innowise.rudkovskii.miniSpring.entity.customAnnotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * Automatically puts values into components fields
 */
@Retention(RetentionPolicy.RUNTIME)
public @interface Autowired {
}
