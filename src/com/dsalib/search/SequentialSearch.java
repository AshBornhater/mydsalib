package com.dsalib.search;

/**
 * Sequential (linear) search algorithm for generic arrays.
 */
public class SequentialSearch {

    private SequentialSearch() {
    }

    /**
     * Searches for the target element in the array from left to right.
     * Time complexity: O(n).
     *
     * @param <T> the comparable element type
     * @param array the array to search
     * @param target the value to find
     * @return the index of the target if found, or -1 otherwise
     * @throws IllegalArgumentException if array or target is null
     */
    public static <T extends Comparable<T>> int search(T[] array, T target) {
        if (array == null || target == null) {
            throw new IllegalArgumentException("Array and target must not be null");
        }
        for (int i = 0; i < array.length; i++) {
            if (array[i] != null && array[i].compareTo(target) == 0) {
                return i;
            }
        }
        return -1;
    }
}
