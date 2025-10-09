package com.innowise.rudkovskii;

public class Node<T> {

    //data of node
    private T data;

    //link to the next node
    Node<T> next;

    //link to the previous node
    Node<T> prev;

    /**
     * Parametrise constructor
     * @param data data of current node
     */
    public Node(T data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }

    /**
     * Get data of the node
     * @return data of the node
     */
    public T getData() {
        return data;
    }

    /**
     * Set data to the node
     * @param data data of the node
     */
    public void setData(T data) {
        this.data = data;
    }

}
