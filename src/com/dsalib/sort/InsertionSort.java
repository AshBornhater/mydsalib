package com.dsalib.sort;

/**
 * Insertion sort algorithm for generic comparable arrays.
 */
public class InsertionSort {

    private InsertionSort() {
    }

    /**
     * Sorts the array in ascending order using insertion sort.
     * Time complexity: O(n^2) average and worst, O(n) best.
     *
     * @param <T> the comparable element type
     * @param array the array to sort in place
     * @throws IllegalArgumentException if array is null
     */
    public static <T extends Comparable<T>> void sort(T[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        int n = array.length;
        for (int i = 1; i < n; i++) {
            T key = array[i];
            int j = i - 1;
            //shift larger elements one position right
            while (j >= 0 && array[j].compareTo(key) > 0) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }
}
