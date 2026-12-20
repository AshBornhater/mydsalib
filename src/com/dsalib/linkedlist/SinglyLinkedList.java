package com.dsalib.linkedlist;

/**
 * Singly linked list implementation of {@link LinkedListADT}.
 *
 * @param <T> the type of elements stored in the list
 */
public class SinglyLinkedList<T> implements LinkedListADT<T> {

    private static class Node<T> {
        private T data;
        private Node<T> next;

        private Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    /**
     * Creates an empty singly linked list.
     */
    public SinglyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /**
     * Inserts an element at the beginning of the list.
     * Time complexity: O(1).
     *
     * @param element the element to insert
     */
    @Override
    public void addFirst(T element) {
        Node<T> newNode = new Node<T>(element);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        size++;
    }

    /**
     * Inserts an element at the end of the list.
     * Time complexity: O(1).
     *
     * @param element the element to insert
     */
    @Override
    public void addLast(T element) {
        Node<T> newNode = new Node<T>(element);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    /**
     * Inserts an element at the given index.
     * Time complexity: O(n).
     *
     * @param index the position where the element is inserted
     * @param element the element to insert
     * @throws IndexOutOfBoundsException if the index is negative or greater than size
     */
    @Override
    public void addAt(int index, T element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index out of bounds: " + index);
        }
        if (index == 0) {
            addFirst(element);
            return;
        }
        if (index == size) {
            addLast(element);
            return;
        }
        Node<T> prev = getNode(index - 1);
        Node<T> newNode = new Node<T>(element);
        newNode.next = prev.next;
        prev.next = newNode;
        size++;
    }

    /**
     * Removes and returns the first element of the list.
     * Time complexity: O(1).
     *
     * @return the removed first element
     * @throws IllegalStateException if the list is empty
     */
    @Override
    public T removeFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("List is empty");
        }
        T data = head.data;
        head = head.next;
        size--;
        if (head == null) {
            tail = null;
        }
        return data;
    }

    /**
     * Removes and returns the last element of the list.
     * Time complexity: O(n).
     *
     * @return the removed last element
     * @throws IllegalStateException if the list is empty
     */
    @Override
    public T removeLast() {
        if (isEmpty()) {
            throw new IllegalStateException("List is empty");
        }
        if (size == 1) {
            return removeFirst();
        }
        //find node before tail
        Node<T> prev = getNode(size - 2);
        T data = tail.data;
        prev.next = null;
        tail = prev;
        size--;
        return data;
    }

    /**
     * Removes and returns the element at the given index.
     * Time complexity: O(n).
     *
     * @param index the position of the element to remove
     * @return the removed element
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    @Override
    public T removeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds: " + index);
        }
        if (index == 0) {
            return removeFirst();
        }
        if (index == size - 1) {
            return removeLast();
        }
        Node<T> prev = getNode(index - 1);
        T data = prev.next.data;
        prev.next = prev.next.next;
        size--;
        return data;
    }

    /**
     * Returns the element at the given index.
     * Time complexity: O(n).
     *
     * @param index the position of the element
     * @return the element at the given index
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    @Override
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds: " + index);
        }
        return getNode(index).data;
    }

    /**
     * Checks whether the list contains the given element.
     * Time complexity: O(n).
     *
     * @param element the element to search for
     * @return true if found, false otherwise
     */
    @Override
    public boolean contains(T element) {
        Node<T> current = head;
        while (current != null) {
            if (element == null) {
                if (current.data == null) {
                    return true;
                }
            } else if (element.equals(current.data)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Returns the number of elements in the list.
     * Time complexity: O(1).
     *
     * @return the current size
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Checks whether the list is empty.
     * Time complexity: O(1).
     *
     * @return true if empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Removes all elements from the list.
     * Time complexity: O(1).
     */
    @Override
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    /**
     * Returns an array containing all elements from first to last.
     * Time complexity: O(n).
     *
     * @return an array of all list elements
     */
    @Override
    public Object[] toArray() {
        Object[] result = new Object[size];
        Node<T> current = head;
        int i = 0;
        while (current != null) {
            result[i] = current.data;
            current = current.next;
            i++;
        }
        return result;
    }

    private Node<T> getNode(int index) {
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }
}
