package com.innowise.rudkovskii;

public class CustomLinkedList<T> {

    //first list element
    private Node<T> first;

    //last list element
    private Node<T> last;

    //list size
    private int size;

    /**
     *Default constructor:
     * creates first and last nodes, that links to each other
     * feel first and last elements with NULL
     */
    public CustomLinkedList(){
        this.size = 0;
        this.first = new Node<>(null);
        this.last = new Node<>(null);
        this.first.next = this.last;
        this.last.prev = this.first;
    }

    public int getSize(){
        return size;
    }

    /**
     * Add element at the beginning of list
     * @param element element to add
     */
    public void addFirst(T element){
        Node<T> node = new Node<>(element);

        if(this.size == 0){
            //if list is empty
            this.first.setData(node.getData());
            this.last.setData(node.getData());
        }else if(this.size == 1){
            //if list contains of one element
            this.first.setData(node.getData());
        }else {
            node.next = this.first;
            this.first.prev = node;
            this.first = node;
        }
        this.size++;
    }

    /**
     * Add element at the end of list
     * @param element element to add
     */
    public void addLast(T element){
        Node<T> node = new Node<>(element);
        if(this.size == 0){
            //if list is empty
            this.first.setData(node.getData());
            this.last.setData(node.getData());
        }else if(this.size == 1){
            //if list contains of one element
            this.last.setData(node.getData());
        }else {
            node.prev = this.last;
            this.last.next = node;
            this.last = node;
        }
        this.size++;
    }

    /**
     * Adds element in the current position
     * @param index position of the element
     * @param element element to add
     * @throws IndexOutOfBoundsException when comes wrong position
     */
    public void add(int index, T element) throws IndexOutOfBoundsException{
        if(index == 0){
            addFirst(element);
        }else if(index == size){
            addLast(element);
        }else{
            Node<T> newNode = new Node<>(element);
            Node<T> node = getNode(index);

            newNode.prev = node.prev;
            newNode.next = node;
            node.prev.next = newNode;
            node.prev = newNode;
        }
        this.size++;
    }

    /**
     * @return first element of the list
     */
    public T getFirst(){
        return this.first.getData();
    }

    /**
     * @return last element of the list
     */
    public T getLast(){
        return this.last.getData();
    }

    /**
     * Get element from the input index
     * @param index position on required element
     * @return element of collection in the required position
     * @throws IndexOutOfBoundsException when comes wrong position
     */
    public T get(int index) throws IndexOutOfBoundsException{
        return getNode(index).getData();
    }

    /**
     * Get node if list by position
     * @param index position of node
     * @return node in required position
     */
    private Node<T> getNode(int index){

        //throws exception when index is out of bounds
        if(index < 0 || index >= size){
            throw new IndexOutOfBoundsException("Index out of bounds!");
        }

        if(index == 0){
            return first;
        }else if(index == size-1){
            return last;
        }else {
            Node<T> node = this.first;
            for(int i = 0; i < index; i++){
                node = node.next;
            }
            return node;
        }
    }

    /**
     * Removes first element of the list
     * @return removed element
     */
    public T removeFirst(){
        Node<T> node = this.first;
        first = first.next;
        this.size--;
        return node.getData();
    }

    /**
     * Removes last element of the list
     * @return removed element
     */
    public T removeLast(){
        Node<T> node = this.last;
        last = last.prev;
        this.size--;
        return node.getData();
    }

    /**
     * Removes element from required position
     * @param index of element to remove
     * @return removed element
     * @throws IndexOutOfBoundsException when comes wrong position
     */
    public T remove(int index) throws IndexOutOfBoundsException{
        if(index == 0){
            return removeFirst();
        }else if(index == size-1){
            return removeLast();
        }else {
            Node<T> node = getNode(index);
            node.prev.next = node.next;
            node.next.prev = node.prev;
            this.size--;
            return node.getData();
        }
    }

    /**
     * Override of toString method
     * @return String in the format: position:element1.toString
     *                               position:element2.toString
     */
    public String toString(){
        StringBuilder sb = new StringBuilder();
        Node<T> node = this.first;
        for(int i = 0; i < size; i++){
            sb.append(i).append(":").append(node.getData().toString()).append('\n');
            node = node.next;
        }
        return sb.toString();
    }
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
}
