package com.dsalib.linkedlist;

/**
 * Abstract data type for a linear linked list.
 *
 * @param <T> the type of elements stored in the list
 */
public interface LinkedListADT<T> {

    /**
     * Inserts an element at the beginning of the list.
     * Time complexity: O(1).
     *
     * @param element the element to insert
     */
    void addFirst(T element);

    /**
     * Inserts an element at the end of the list.
     * Time complexity: O(1) with a tail pointer, or O(n) without one.
     *
     * @param element the element to insert
     */
    void addLast(T element);

    /**
     * Inserts an element at the given index.
     * Time complexity: O(n).
     *
     * @param index the position where the element is inserted
     * @param element the element to insert
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    void addAt(int index, T element);

    /**
     * Removes and returns the first element of the list.
     * Time complexity: O(1).
     *
     * @return the removed first element
     * @throws IllegalStateException if the list is empty
     */
    T removeFirst();

    /**
     * Removes and returns the last element of the list.
     * Time complexity: O(1) for doubly linked, O(n) for singly or circular.
     *
     * @return the removed last element
     * @throws IllegalStateException if the list is empty
     */
    T removeLast();

    /**
     * Removes and returns the element at the given index.
     * Time complexity: O(n).
     *
     * @param index the position of the element to remove
     * @return the removed element
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    T removeAt(int index);

    /**
     * Returns the element at the given index without removing it.
     * Time complexity: O(n).
     *
     * @param index the position of the element to retrieve
     * @return the element at the given index
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    T get(int index);

    /**
     * Checks whether the list contains the given element.
     * Time complexity: O(n).
     *
     * @param element the element to search for
     * @return true if found, false otherwise
     */
    boolean contains(T element);

    /**
     * Returns the number of elements in the list.
     * Time complexity: O(1).
     *
     * @return the current size of the list
     */
    int size();

    /**
     * Checks whether the list has no elements.
     * Time complexity: O(1).
     *
     * @return true if the list is empty, false otherwise
     */
    boolean isEmpty();

    /**
     * Removes all elements from the list.
     * Time complexity: O(1).
     */
    void clear();

    /**
     * Returns an array containing all elements from first to last.
     * Time complexity: O(n).
     *
     * @return an array of all list elements
     */
    Object[] toArray();
}
