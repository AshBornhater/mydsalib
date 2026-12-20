package com.dsalib;

/**
 * Runs all test classes in the mydsalib test suite and exits with code 1 on failure.
 */
public class AllTests {

    private AllTests() {
    }

    /**
     * Entry point for running all unit test suites.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        TestHelper.reset();

        LinkedListTest.run();
        StackQueueTest.run();
        SearchTest.run();
        SortTest.run();
        TreeTest.run();
        GraphTest.run();

        TestHelper.printSummary();
        if (TestHelper.getFailed() > 0) {
            System.exit(1);
        }
    }
}
