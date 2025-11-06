package com.innowise.rudkovskii.entity;

import com.innowise.rudkovskii.miniSpring.entity.customAnnotations.Component;
import com.innowise.rudkovskii.miniSpring.entity.InitializingBean;
import lombok.Getter;
import lombok.Setter;

@Component
public class Dog implements InitializingBean {

    @Getter
    @Setter
    private String name;

    public void say(){
        System.out.println("bark!! i am " + name);
    }

    @Override
    public void afterPropertiesSet() {
        System.out.println("I am dog and my bean was born!!");
    }
}
