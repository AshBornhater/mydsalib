package com.dsalib.sort;

/**
 * Quick sort algorithm for generic comparable arrays.
 */
public class QuickSort {

    private QuickSort() {
    }

    /**
     * Sorts the array in ascending order using quick sort.
     * Time complexity: O(n log n) average, O(n^2) worst.
     *
     * @param <T> the comparable element type
     * @param array the array to sort in place
     * @throws IllegalArgumentException if array is null
     */
    public static <T extends Comparable<T>> void sort(T[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        if (array.length <= 1) {
            return;
        }
        quickSort(array, 0, array.length - 1);
    }

    private static <T extends Comparable<T>> void quickSort(T[] array, int low, int high) {
        if (low >= high) {
            return;
        }
        int pivotIndex = partition(array, low, high);
        quickSort(array, low, pivotIndex - 1);
        quickSort(array, pivotIndex + 1, high);
    }

    private static <T extends Comparable<T>> int partition(T[] array, int low, int high) {
        //use middle element as pivot
        int mid = low + (high - low) / 2;
        swap(array, mid, high);
        T pivot = array[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (array[j].compareTo(pivot) <= 0) {
                i++;
                swap(array, i, j);
            }
        }
        swap(array, i + 1, high);
        return i + 1;
    }

    private static <T> void swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
