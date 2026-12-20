package com.dsalib.sort;

/**
 * Shell sort algorithm for generic comparable arrays.
 */
public class ShellSort {

    private ShellSort() {
    }

    /**
     * Sorts the array in ascending order using Shell sort.
     * Time complexity: O(n log^2 n) to O(n^2) depending on gaps.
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
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                T temp = array[i];
                int j = i;
                //shift gapped elements until insertion point
                while (j >= gap && array[j - gap].compareTo(temp) > 0) {
                    array[j] = array[j - gap];
                    j -= gap;
                }
                array[j] = temp;
            }
        }
    }
}
