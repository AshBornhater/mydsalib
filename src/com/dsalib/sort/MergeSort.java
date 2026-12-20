package com.dsalib.sort;

/**
 * Merge sort algorithm for generic comparable arrays.
 */
public class MergeSort {

    private MergeSort() {
    }

    /**
     * Sorts the array in ascending order using merge sort.
     * Time complexity: O(n log n).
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
        Comparable[] temp = new Comparable[array.length];
        mergeSort(array, temp, 0, array.length - 1);
    }

    private static <T extends Comparable<T>> void mergeSort(T[] array, Comparable[] temp, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSort(array, temp, left, mid);
        mergeSort(array, temp, mid + 1, right);
        merge(array, temp, left, mid, right);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Comparable<T>> void merge(T[] array, Comparable[] temp, int left, int mid, int right) {
        System.arraycopy(array, left, temp, left, right - left + 1);
        int i = left;
        int j = mid + 1;
        int k = left;
        //merge two sorted halves back
        while (i <= mid && j <= right) {
            T leftVal = (T) temp[i];
            T rightVal = (T) temp[j];
            if (leftVal.compareTo(rightVal) <= 0) {
                array[k] = leftVal;
                i++;
            } else {
                array[k] = rightVal;
                j++;
            }
            k++;
        }
        while (i <= mid) {
            array[k] = (T) temp[i];
            i++;
            k++;
        }
    }
}
