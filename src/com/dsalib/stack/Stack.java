package com.dsalib.stack;

/**
 * Resizable array implementation of {@link StackADT}.
 *
 * @param <T> the type of elements stored in the stack
 */
public class Stack<T> implements StackADT<T> {

    private static final int DEFAULT_CAPACITY = 10;

    private Object[] data;
    private int size;

    /**
     * Creates an empty stack with default initial capacity.
     */
    public Stack() {
        this.data = new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    /**
     * Creates an empty stack with the given initial capacity.
     *
     * @param initialCapacity the initial capacity of the internal array
     * @throws IllegalArgumentException if initialCapacity is less than 1
     */
    public Stack(int initialCapacity) {
        if (initialCapacity < 1) {
            throw new IllegalArgumentException("Capacity must be at least 1");
        }
        this.data = new Object[initialCapacity];
        this.size = 0;
    }

    /**
     * Pushes an element onto the top of the stack.
     * Time complexity: O(1) amortized.
     *
     * @param element the element to push
     */
    @Override
    public void push(T element) {
        if (size == data.length) {
            grow();
        }
        data[size] = element;
        size++;
    }

    /**
     * Removes and returns the top element of the stack.
     * Time complexity: O(1).
     *
     * @return the removed top element
     * @throws IllegalStateException if the stack is empty
     */
    @Override
    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        size--;
        T element = (T) data[size];
        data[size] = null;
        return element;
    }

    /**
     * Returns the top element without removing it.
     * Time complexity: O(1).
     *
     * @return the top element
     * @throws IllegalStateException if the stack is empty
     */
    @Override
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return (T) data[size - 1];
    }

    /**
     * Checks whether the stack is empty.
     * Time complexity: O(1).
     *
     * @return true if empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Returns the number of elements in the stack.
     * Time complexity: O(1).
     *
     * @return the current size
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Removes all elements from the stack.
     * Time complexity: O(n).
     */
    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            data[i] = null;
        }
        size = 0;
    }

    private void grow() {
        Object[] newData = new Object[data.length * 2];
        System.arraycopy(data, 0, newData, 0, data.length);
        data = newData;
    }
}
