package com.dsalib;

/**
 * Plain-Java assertion and summary helper for unit tests.
 */
public class TestHelper {

    /**
     * Callback interface for checking expected exceptions.
     */
    public interface ThrowingAction {
        /**
         * Executes an action expected to throw an exception.
         */
        void run();
    }

    private static int passed = 0;
    private static int failed = 0;

    private TestHelper() {
    }

    /**
     * Resets the pass and fail counters to zero.
     */
    public static void reset() {
        passed = 0;
        failed = 0;
    }

    /**
     * Asserts that a boolean condition is true.
     *
     * @param name the test case name
     * @param condition the condition to verify
     */
    public static void assertTrue(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name + " (expected true, got false)");
        }
    }

    /**
     * Asserts that two integers are equal.
     *
     * @param name the test case name
     * @param expected the expected value
     * @param actual the actual value
     */
    public static void assertEquals(String name, int expected, int actual) {
        if (expected == actual) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name + " (expected " + expected + ", got " + actual + ")");
        }
    }

    /**
     * Asserts that two objects are equal or both null.
     *
     * @param name the test case name
     * @param expected the expected object
     * @param actual the actual object
     */
    public static void assertEquals(String name, Object expected, Object actual) {
        boolean equal = (expected == null) ? (actual == null) : expected.equals(actual);
        if (equal) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name + " (expected " + expected + ", got " + actual + ")");
        }
    }

    /**
     * Asserts that two integer arrays have identical length and elements.
     *
     * @param name the test case name
     * @param expected the expected array
     * @param actual the actual array
     */
    public static void assertIntArrayEquals(String name, int[] expected, int[] actual) {
        if (expected == null && actual == null) {
            passed++;
            System.out.println("PASS: " + name);
            return;
        }
        if (expected == null || actual == null || expected.length != actual.length) {
            failed++;
            System.out.println("FAIL: " + name + " (array length mismatch)");
            return;
        }
        for (int i = 0; i < expected.length; i++) {
            if (expected[i] != actual[i]) {
                failed++;
                System.out.println("FAIL: " + name + " (mismatch at index " + i + ")");
                return;
            }
        }
        passed++;
        System.out.println("PASS: " + name);
    }

    /**
     * Asserts that two object arrays have identical length and equal elements.
     *
     * @param name the test case name
     * @param expected the expected array
     * @param actual the actual array
     */
    public static void assertArrayEquals(String name, Object[] expected, Object[] actual) {
        if (expected == null && actual == null) {
            passed++;
            System.out.println("PASS: " + name);
            return;
        }
        if (expected == null || actual == null || expected.length != actual.length) {
            failed++;
            System.out.println("FAIL: " + name + " (array length mismatch)");
            return;
        }
        for (int i = 0; i < expected.length; i++) {
            boolean eq = (expected[i] == null) ? (actual[i] == null) : expected[i].equals(actual[i]);
            if (!eq) {
                failed++;
                System.out.println("FAIL: " + name + " (mismatch at index " + i + ")");
                return;
            }
        }
        passed++;
        System.out.println("PASS: " + name);
    }

    /**
     * Asserts that running the action throws the expected exception type.
     *
     * @param name the test case name
     * @param expectedType the expected exception class
     * @param action the action to run
     */
    public static void assertThrows(String name, Class<? extends Throwable> expectedType, ThrowingAction action) {
        try {
            action.run();
            failed++;
            System.out.println("FAIL: " + name + " (no exception thrown)");
        } catch (Throwable thrown) {
            if (expectedType.isInstance(thrown)) {
                passed++;
                System.out.println("PASS: " + name);
            } else {
                failed++;
                System.out.println("FAIL: " + name + " (unexpected exception: " + thrown.getClass().getSimpleName() + ")");
            }
        }
    }

    /**
     * Returns the number of failed tests.
     *
     * @return the fail count
     */
    public static int getFailed() {
        return failed;
    }

    /**
     * Prints the final pass and fail summary.
     */
    public static void printSummary() {
        int total = passed + failed;
        System.out.println("========================================");
        System.out.println("Total: " + total + " | Passed: " + passed + " | Failed: " + failed);
        System.out.println("========================================");
    }
}
