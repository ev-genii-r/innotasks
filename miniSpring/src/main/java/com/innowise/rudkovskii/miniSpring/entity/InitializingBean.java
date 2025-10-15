package com.innowise.rudkovskii.miniSpring.entity;

/**
 * Provides initialisation method to beans
 */
public interface InitializingBean {

    /**
     * Initialisation method
     * Runs after creating bean
     */
    void afterPropertiesSet();
}
