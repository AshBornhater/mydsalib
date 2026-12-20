package com.dsalib;

import com.dsalib.search.BinarySearch;
import com.dsalib.search.SequentialSearch;

/**
 * Unit tests for SequentialSearch and BinarySearch.
 */
public class SearchTest {

    private SearchTest() {
    }

    /**
     * Runs all searching tests.
     */
    public static void run() {
        Integer[] empty = new Integer[0];
        TestHelper.assertEquals("SequentialSearch empty", -1, SequentialSearch.search(empty, 5));
        TestHelper.assertEquals("BinarySearch empty", -1, BinarySearch.search(empty, 5));

        Integer[] single = {42};
        TestHelper.assertEquals("SequentialSearch single found", 0, SequentialSearch.search(single, 42));
        TestHelper.assertEquals("SequentialSearch single missing", -1, SequentialSearch.search(single, 7));
        TestHelper.assertEquals("BinarySearch single found", 0, BinarySearch.search(single, 42));
        TestHelper.assertEquals("BinarySearch single missing", -1, BinarySearch.search(single, 7));

        Integer[] sorted = {2, 5, 5, 10, 14, 20};
        TestHelper.assertEquals("SequentialSearch duplicate first", 1, SequentialSearch.search(sorted, 5));
        TestHelper.assertEquals("SequentialSearch missing", -1, SequentialSearch.search(sorted, 99));
        TestHelper.assertTrue("BinarySearch duplicate found", BinarySearch.search(sorted, 5) >= 1);
        TestHelper.assertEquals("BinarySearch last element", 5, BinarySearch.search(sorted, 20));
        TestHelper.assertEquals("BinarySearch missing", -1, BinarySearch.search(sorted, 15));

        TestHelper.assertThrows("SequentialSearch null array", IllegalArgumentException.class,
                new TestHelper.ThrowingAction() {
                    @Override
                    public void run() {
                        SequentialSearch.search(null, 1);
                    }
                });
        TestHelper.assertThrows("BinarySearch null target", IllegalArgumentException.class,
                new TestHelper.ThrowingAction() {
                    @Override
                    public void run() {
                        BinarySearch.search(new Integer[]{1, 2}, null);
                    }
                });
    }
}
