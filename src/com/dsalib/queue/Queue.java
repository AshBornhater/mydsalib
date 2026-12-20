package com.dsalib.queue;

/**
 * Circular resizable array implementation of {@link QueueADT}.
 *
 * @param <T> the type of elements stored in the queue
 */
public class Queue<T> implements QueueADT<T> {

    private static final int DEFAULT_CAPACITY = 10;

    private Object[] data;
    private int front;
    private int rear;
    private int size;

    /**
     * Creates an empty queue with default initial capacity.
     */
    public Queue() {
        this.data = new Object[DEFAULT_CAPACITY];
        this.front = 0;
        this.rear = 0;
        this.size = 0;
    }

    /**
     * Creates an empty queue with the given initial capacity.
     *
     * @param initialCapacity the initial capacity of the internal array
     * @throws IllegalArgumentException if initialCapacity is less than 1
     */
    public Queue(int initialCapacity) {
        if (initialCapacity < 1) {
            throw new IllegalArgumentException("Capacity must be at least 1");
        }
        this.data = new Object[initialCapacity];
        this.front = 0;
        this.rear = 0;
        this.size = 0;
    }

    /**
     * Adds an element to the back of the queue.
     * Time complexity: O(1) amortized.
     *
     * @param element the element to add
     */
    @Override
    public void enqueue(T element) {
        if (size == data.length) {
            grow();
        }
        data[rear] = element;
        rear = (rear + 1) % data.length;
        size++;
    }

    /**
     * Removes and returns the front element of the queue.
     * Time complexity: O(1).
     *
     * @return the removed front element
     * @throws IllegalStateException if the queue is empty
     */
    @Override
    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        T element = (T) data[front];
        data[front] = null;
        front = (front + 1) % data.length;
        size--;
        return element;
    }

    /**
     * Returns the front element without removing it.
     * Time complexity: O(1).
     *
     * @return the front element
     * @throws IllegalStateException if the queue is empty
     */
    @Override
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return (T) data[front];
    }

    /**
     * Checks whether the queue is empty.
     * Time complexity: O(1).
     *
     * @return true if empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Returns the number of elements in the queue.
     * Time complexity: O(1).
     *
     * @return the current size
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Removes all elements from the queue.
     * Time complexity: O(n).
     */
    @Override
    public void clear() {
        for (int i = 0; i < data.length; i++) {
            data[i] = null;
        }
        front = 0;
        rear = 0;
        size = 0;
    }

    private void grow() {
        Object[] newData = new Object[data.length * 2];
        //copy circular buffer in order
        for (int i = 0; i < size; i++) {
            newData[i] = data[(front + i) % data.length];
        }
        data = newData;
        front = 0;
        rear = size;
    }
}
