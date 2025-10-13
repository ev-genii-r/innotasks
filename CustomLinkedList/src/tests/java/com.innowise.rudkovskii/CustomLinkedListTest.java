package com.innowise.rudkovskii;

import com.innowise.rudkovskii.CustomLinkedList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomLinkedListTest {

    private CustomLinkedList<Integer> list;

    @BeforeEach
    void setUp() {
        list = new CustomLinkedList<>();
    }

    @Test
    void getSizeEmptyTest() {
        assertEquals(0, list.getSize());
    }

    @Test
    void getSizeTest() {
        list.addLast(10);
        assertEquals(1, list.getSize());

        list.addFirst(5);
        assertEquals(2, list.getSize());

        list.add(1, 7);
        assertEquals(3, list.getSize());
    }

    @Test
    void addFirstEmptyTest(){
        list.addFirst(10);
        assertEquals(10, list.getFirst());
    }

    @Test
    void addFirstTest(){
        list.addLast(5);
        list.addFirst(10);
        assertEquals(10, list.getFirst());
    }

    @Test
    void addLastEmptyTest(){
        list.addLast(10);
        assertEquals(10, list.getFirst());
    }

    @Test
    void addLastTest(){
        list.addFirst(10);
        list.addLast(5);
        assertEquals(5, list.getLast());
    }

    @Test
    void addEmptyTest(){
        list.add(0, 5);
        assertEquals(5, list.getFirst());
    }

    @Test
    void addTest(){
        list.addLast(5);
        list.addLast(10);
        list.add(1, 3);
        assertEquals(3, list.get(1));
    }

    @Test
    void addToFirstPositionTest(){
        list.addLast(5);
        list.addLast(10);
        list.add(0, 8);
        assertEquals(8, list.getFirst());
    }

    @Test
    void addToLastPositionTest(){
        list.addLast(1);
        list.addLast(5);
        list.add(2, 10);
        assertEquals(10, list.getLast());
    }

    @Test
    void addToWrongPositionTest(){
        list.addLast(5);
        list.addLast(10);
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(222, 3));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(-1, 4));
    }

    @Test
    void getNullTest(){
        assertNull(list.getFirst());
    }

    @Test
    void getTest(){
        list.addLast(5);
        list.addLast(10);
        assertEquals(10, list.get(1));
        list.add(1, 3);
        assertEquals(3, list.get(1));
    }

    @Test
    void getFromWrongPositionTest(){
        list.addLast(5);
        list.addLast(10);
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(2));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
    }

    @Test
    void removeFirstTest(){
        list.addLast(5);
        list.addFirst(10);
        list.removeFirst();
        assertEquals(5, list.getFirst());
    }

    @Test
    void removeFirstEmptyTest(){
        assertNull(list.removeFirst());
    }

    @Test
    void removeLastTest(){
        list.addLast(5);
        list.addLast(10);
        list.removeLast();
        assertEquals(5, list.getLast());
    }

    @Test
    void removeLastEmptyTest(){
        assertNull(list.removeLast());
    }

    @Test
    void removeTest(){
        list.addLast(5);
        list.addLast(10);
        list.addLast(6);
        list.addLast(7);
        list.remove(2);
        assertEquals(7, list.get(2));
    }

    @Test
    void removeEmptyTest(){
        assertNull(list.remove(0));
    }

    @Test
    void removeFromWrongPositionTest(){
        list.addLast(5);
        list.addLast(10);
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(2));
    }

}