package com.dsalib;

import com.dsalib.queue.Queue;
import com.dsalib.queue.QueueADT;
import com.dsalib.stack.Stack;
import com.dsalib.stack.StackADT;

/**
 * Unit tests for Stack and Queue.
 */
public class StackQueueTest {

    private StackQueueTest() {
    }

    /**
     * Runs all stack and queue tests.
     */
    public static void run() {
        final StackADT<Integer> stack = new Stack<Integer>(2);
        TestHelper.assertTrue("Stack initially empty", stack.isEmpty());
        TestHelper.assertEquals("Stack initial size", 0, stack.size());
        stack.push(10);
        TestHelper.assertEquals("Stack single peek", Integer.valueOf(10), stack.peek());
        TestHelper.assertEquals("Stack single pop", Integer.valueOf(10), stack.pop());
        TestHelper.assertTrue("Stack empty after pop", stack.isEmpty());

        for (int i = 1; i <= 5; i++) {
            stack.push(i);
        }
        TestHelper.assertEquals("Stack size after resize", 5, stack.size());
        TestHelper.assertEquals("Stack LIFO pop 5", Integer.valueOf(5), stack.pop());
        TestHelper.assertEquals("Stack LIFO pop 4", Integer.valueOf(4), stack.pop());
        stack.clear();
        TestHelper.assertTrue("Stack empty after clear", stack.isEmpty());

        TestHelper.assertThrows("Stack pop empty", IllegalStateException.class,
                new TestHelper.ThrowingAction() {
                    @Override
                    public void run() {
                        stack.pop();
                    }
                });
        TestHelper.assertThrows("Stack peek empty", IllegalStateException.class,
                new TestHelper.ThrowingAction() {
                    @Override
                    public void run() {
                        stack.peek();
                    }
                });

        final QueueADT<String> queue = new Queue<String>(2);
        TestHelper.assertTrue("Queue initially empty", queue.isEmpty());
        TestHelper.assertEquals("Queue initial size", 0, queue.size());
        queue.enqueue("A");
        TestHelper.assertEquals("Queue single peek", "A", queue.peek());
        TestHelper.assertEquals("Queue single dequeue", "A", queue.dequeue());
        TestHelper.assertTrue("Queue empty after dequeue", queue.isEmpty());

        queue.enqueue("B");
        queue.enqueue("C");
        TestHelper.assertEquals("Queue dequeue B", "B", queue.dequeue());
        queue.enqueue("D");
        queue.enqueue("E");
        queue.enqueue("F");
        TestHelper.assertEquals("Queue size after resize", 4, queue.size());
        TestHelper.assertEquals("Queue FIFO C", "C", queue.dequeue());
        TestHelper.assertEquals("Queue FIFO D", "D", queue.dequeue());
        queue.clear();
        TestHelper.assertTrue("Queue empty after clear", queue.isEmpty());

        TestHelper.assertThrows("Queue dequeue empty", IllegalStateException.class,
                new TestHelper.ThrowingAction() {
                    @Override
                    public void run() {
                        queue.dequeue();
                    }
                });
        TestHelper.assertThrows("Queue peek empty", IllegalStateException.class,
                new TestHelper.ThrowingAction() {
                    @Override
                    public void run() {
                        queue.peek();
                    }
                });
    }
}
