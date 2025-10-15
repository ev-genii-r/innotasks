package com.innowise.rudkovskii;

import com.innowise.rudkovskii.entity.Cat;
import com.innowise.rudkovskii.entity.Dog;
import com.innowise.rudkovskii.miniSpring.service.MiniApplicationContext;

public class Main {
    public static void main(String[] args){
        MiniApplicationContext context = new MiniApplicationContext("com.innowise.rudkovskii");
        Dog dog = (Dog)context.getBean(Dog.class);
        dog.setName("sharik");
        dog.say();

        Cat cat = (Cat)context.getBean(Cat.class);
        cat.say();
    }
}
