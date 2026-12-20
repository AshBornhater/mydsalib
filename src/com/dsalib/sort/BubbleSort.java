package com.dsalib.sort;

/**
 * Bubble sort algorithm for generic comparable arrays.
 */
public class BubbleSort {

    private BubbleSort() {
    }

    /**
     * Sorts the array in ascending order using bubble sort.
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
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (array[j].compareTo(array[j + 1]) > 0) {
                    //swap two adjacent elements
                    T temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }
}
