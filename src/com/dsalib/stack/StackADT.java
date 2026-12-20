package com.dsalib.stack;

/**
 * Abstract data type for a LIFO stack.
 *
 * @param <T> the type of elements stored in the stack
 */
public interface StackADT<T> {

    /**
     * Pushes an element onto the top of the stack.
     * Time complexity: O(1) amortized.
     *
     * @param element the element to push
     */
    void push(T element);

    /**
     * Removes and returns the top element of the stack.
     * Time complexity: O(1).
     *
     * @return the removed top element
     * @throws IllegalStateException if the stack is empty
     */
    T pop();

    /**
     * Returns the top element without removing it.
     * Time complexity: O(1).
     *
     * @return the top element
     * @throws IllegalStateException if the stack is empty
     */
    T peek();

    /**
     * Checks whether the stack has no elements.
     * Time complexity: O(1).
     *
     * @return true if the stack is empty, false otherwise
     */
    boolean isEmpty();

    /**
     * Returns the number of elements in the stack.
     * Time complexity: O(1).
     *
     * @return the current size of the stack
     */
    int size();

    /**
     * Removes all elements from the stack.
     * Time complexity: O(1).
     */
    void clear();
}
