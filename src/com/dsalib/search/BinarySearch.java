package com.dsalib.search;

/**
 * Binary search algorithm for sorted generic arrays.
 */
public class BinarySearch {

    private BinarySearch() {
    }

    /**
     * Searches for the target element in a sorted ascending array.
     * Time complexity: O(log n).
     *
     * @param <T> the comparable element type
     * @param array the sorted array to search
     * @param target the value to find
     * @return the index of the target if found, or -1 otherwise
     * @throws IllegalArgumentException if array or target is null
     */
    public static <T extends Comparable<T>> int search(T[] array, T target) {
        if (array == null || target == null) {
            throw new IllegalArgumentException("Array and target must not be null");
        }
        int low = 0;
        int high = array.length - 1;
        while (low <= high) {
            //avoid potential integer overflow
            int mid = low + (high - low) / 2;
            int cmp = array[mid].compareTo(target);
            if (cmp == 0) {
                return mid;
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}
