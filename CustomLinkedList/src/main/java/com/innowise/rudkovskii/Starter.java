package com.innowise.rudkovskii;

import java.util.LinkedList;

public class Starter {

    public static void main(String[] args) {

        CustomLinkedList<Integer> list = new CustomLinkedList<>();


        for(int i = 0; i < 10; i++){
            list.addFirst((i+1)*(-10));
        }

        for(int i = 0; i < 10; i++){
            list.addLast((i+1)*10);
        }

        list.add(10, 111111);

        System.out.println(list.toString());
    }

}
