package com.dsalib.queue;

/**
 * Abstract data type for a FIFO queue.
 *
 * @param <T> the type of elements stored in the queue
 */
public interface QueueADT<T> {

    /**
     * Adds an element to the back of the queue.
     * Time complexity: O(1) amortized.
     *
     * @param element the element to add
     */
    void enqueue(T element);

    /**
     * Removes and returns the front element of the queue.
     * Time complexity: O(1).
     *
     * @return the removed front element
     * @throws IllegalStateException if the queue is empty
     */
    T dequeue();

    /**
     * Returns the front element without removing it.
     * Time complexity: O(1).
     *
     * @return the front element
     * @throws IllegalStateException if the queue is empty
     */
    T peek();

    /**
     * Checks whether the queue has no elements.
     * Time complexity: O(1).
     *
     * @return true if the queue is empty, false otherwise
     */
    boolean isEmpty();

    /**
     * Returns the number of elements in the queue.
     * Time complexity: O(1).
     *
     * @return the current size of the queue
     */
    int size();

    /**
     * Removes all elements from the queue.
     * Time complexity: O(1).
     */
    void clear();
}
