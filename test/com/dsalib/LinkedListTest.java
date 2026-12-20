package com.dsalib;

import com.dsalib.linkedlist.CircularLinkedList;
import com.dsalib.linkedlist.DoublyLinkedList;
import com.dsalib.linkedlist.LinkedListADT;
import com.dsalib.linkedlist.SinglyLinkedList;

/**
 * Unit tests for SinglyLinkedList, DoublyLinkedList, and CircularLinkedList.
 */
public class LinkedListTest {

    private LinkedListTest() {
    }

    /**
     * Runs all linked list tests.
     */
    public static void run() {
        testImpl("SinglyLinkedList", new SinglyLinkedList<Integer>());
        testImpl("DoublyLinkedList", new DoublyLinkedList<Integer>());
        testImpl("CircularLinkedList", new CircularLinkedList<Integer>());
    }

    private static void testImpl(String name, final LinkedListADT<Integer> list) {
        TestHelper.assertTrue(name + " initially empty", list.isEmpty());
        TestHelper.assertEquals(name + " initial size", 0, list.size());

        list.addFirst(10);
        TestHelper.assertEquals(name + " single get", Integer.valueOf(10), list.get(0));
        TestHelper.assertEquals(name + " single removeLast", Integer.valueOf(10), list.removeLast());
        TestHelper.assertTrue(name + " empty after remove", list.isEmpty());

        list.addLast(1);
        list.addLast(2);
        list.addLast(2);
        list.addFirst(0);
        list.addAt(2, 99);
        TestHelper.assertArrayEquals(name + " toArray", new Object[]{0, 1, 99, 2, 2}, list.toArray());

        TestHelper.assertTrue(name + " contains 99", list.contains(99));
        TestHelper.assertTrue(name + " not contains 50", !list.contains(50));

        TestHelper.assertEquals(name + " removeAt(2)", Integer.valueOf(99), list.removeAt(2));
        TestHelper.assertEquals(name + " removeFirst", Integer.valueOf(0), list.removeFirst());
        TestHelper.assertEquals(name + " removeLast", Integer.valueOf(2), list.removeLast());
        TestHelper.assertEquals(name + " size after removes", 2, list.size());

        list.clear();
        TestHelper.assertTrue(name + " empty after clear", list.isEmpty());

        TestHelper.assertThrows(name + " removeFirst empty", IllegalStateException.class,
                new TestHelper.ThrowingAction() {
                    @Override
                    public void run() {
                        list.removeFirst();
                    }
                });
        TestHelper.assertThrows(name + " get out of bounds", IndexOutOfBoundsException.class,
                new TestHelper.ThrowingAction() {
                    @Override
                    public void run() {
                        list.get(0);
                    }
                });
    }
}
