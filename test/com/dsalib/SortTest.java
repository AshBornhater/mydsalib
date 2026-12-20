package com.dsalib;

import com.dsalib.sort.BubbleSort;
import com.dsalib.sort.InsertionSort;
import com.dsalib.sort.MergeSort;
import com.dsalib.sort.QuickSort;
import com.dsalib.sort.SelectionSort;
import com.dsalib.sort.ShellSort;

/**
 * Unit tests for all sorting algorithms.
 */
public class SortTest {

    private SortTest() {
    }

    /**
     * Runs all sorting tests.
     */
    public static void run() {
        testAlgorithm("BubbleSort", 0);
        testAlgorithm("SelectionSort", 1);
        testAlgorithm("InsertionSort", 2);
        testAlgorithm("ShellSort", 3);
        testAlgorithm("MergeSort", 4);
        testAlgorithm("QuickSort", 5);
    }

    private static void testAlgorithm(String name, final int algoId) {
        Integer[] empty = new Integer[0];
        runSort(algoId, empty);
        TestHelper.assertArrayEquals(name + " empty", new Integer[0], empty);

        Integer[] single = {7};
        runSort(algoId, single);
        TestHelper.assertArrayEquals(name + " single", new Integer[]{7}, single);

        Integer[] normal = {9, 3, 7, 1, 5, 2};
        runSort(algoId, normal);
        TestHelper.assertArrayEquals(name + " normal", new Integer[]{1, 2, 3, 5, 7, 9}, normal);

        Integer[] duplicates = {4, 2, 4, 1, 2, 4};
        runSort(algoId, duplicates);
        TestHelper.assertArrayEquals(name + " duplicates", new Integer[]{1, 2, 2, 4, 4, 4}, duplicates);

        Integer[] reverse = {5, 4, 3, 2, 1};
        runSort(algoId, reverse);
        TestHelper.assertArrayEquals(name + " reverse", new Integer[]{1, 2, 3, 4, 5}, reverse);

        TestHelper.assertThrows(name + " null input", IllegalArgumentException.class,
                new TestHelper.ThrowingAction() {
                    @Override
                    public void run() {
                        runSort(algoId, null);
                    }
                });
    }

    private static void runSort(int algoId, Integer[] array) {
        if (algoId == 0) {
            BubbleSort.sort(array);
        } else if (algoId == 1) {
            SelectionSort.sort(array);
        } else if (algoId == 2) {
            InsertionSort.sort(array);
        } else if (algoId == 3) {
            ShellSort.sort(array);
        } else if (algoId == 4) {
            MergeSort.sort(array);
        } else {
            QuickSort.sort(array);
        }
    }
}
