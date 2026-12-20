package com.dsalib.tree;

import com.dsalib.queue.Queue;

/**
 * General binary tree implementation of {@link BinaryTreeADT} using level-order insertion.
 *
 * @param <T> the type of elements stored in the tree
 */
public class BinaryTree<T> implements BinaryTreeADT<T> {

    private static class Node<T> {
        private T data;
        private Node<T> left;
        private Node<T> right;

        private Node(T data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    private Node<T> root;
    private int size;

    /**
     * Creates an empty binary tree.
     */
    public BinaryTree() {
        this.root = null;
        this.size = 0;
    }

    /**
     * Inserts an element at the first open position in level order.
     * Time complexity: O(n).
     *
     * @param element the element to insert
     */
    @Override
    public void insert(T element) {
        Node<T> newNode = new Node<T>(element);
        if (root == null) {
            root = newNode;
            size++;
            return;
        }
        Queue<Node<T>> queue = new Queue<Node<T>>();
        queue.enqueue(root);
        //find first node with open child
        while (!queue.isEmpty()) {
            Node<T> current = queue.dequeue();
            if (current.left == null) {
                current.left = newNode;
                size++;
                return;
            }
            queue.enqueue(current.left);
            if (current.right == null) {
                current.right = newNode;
                size++;
                return;
            }
            queue.enqueue(current.right);
        }
    }

    /**
     * Checks whether the tree contains the given element.
     * Time complexity: O(n).
     *
     * @param element the element to search for
     * @return true if found, false otherwise
     */
    @Override
    public boolean contains(T element) {
        return containsRecursive(root, element);
    }

    private boolean containsRecursive(Node<T> node, T element) {
        if (node == null) {
            return false;
        }
        if (element == null) {
            if (node.data == null) {
                return true;
            }
        } else if (element.equals(node.data)) {
            return true;
        }
        return containsRecursive(node.left, element) || containsRecursive(node.right, element);
    }

    /**
     * Returns the number of nodes in the tree.
     * Time complexity: O(1).
     *
     * @return the current node count
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Checks whether the tree is empty.
     * Time complexity: O(1).
     *
     * @return true if empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Returns the height of the tree, or -1 if empty.
     * Time complexity: O(n).
     *
     * @return the tree height
     */
    @Override
    public int height() {
        return heightRecursive(root);
    }

    private int heightRecursive(Node<T> node) {
        if (node == null) {
            return -1;
        }
        int leftHeight = heightRecursive(node.left);
        int rightHeight = heightRecursive(node.right);
        return 1 + Math.max(leftHeight, rightHeight);
    }

    /**
     * Removes all nodes from the tree.
     * Time complexity: O(1).
     */
    @Override
    public void clear() {
        root = null;
        size = 0;
    }

    /**
     * Returns the preorder traversal (root, left, right).
     * Time complexity: O(n).
     *
     * @return an array of elements in preorder
     */
    @Override
    public Object[] preorder() {
        Object[] result = new Object[size];
        int[] index = new int[1];
        preorderRecursive(root, result, index);
        return result;
    }

    private void preorderRecursive(Node<T> node, Object[] result, int[] index) {
        if (node == null) {
            return;
        }
        result[index[0]] = node.data;
        index[0]++;
        preorderRecursive(node.left, result, index);
        preorderRecursive(node.right, result, index);
    }

    /**
     * Returns the inorder traversal (left, root, right).
     * Time complexity: O(n).
     *
     * @return an array of elements in inorder
     */
    @Override
    public Object[] inorder() {
        Object[] result = new Object[size];
        int[] index = new int[1];
        inorderRecursive(root, result, index);
        return result;
    }

    private void inorderRecursive(Node<T> node, Object[] result, int[] index) {
        if (node == null) {
            return;
        }
        inorderRecursive(node.left, result, index);
        result[index[0]] = node.data;
        index[0]++;
        inorderRecursive(node.right, result, index);
    }

    /**
     * Returns the postorder traversal (left, right, root).
     * Time complexity: O(n).
     *
     * @return an array of elements in postorder
     */
    @Override
    public Object[] postorder() {
        Object[] result = new Object[size];
        int[] index = new int[1];
        postorderRecursive(root, result, index);
        return result;
    }

    private void postorderRecursive(Node<T> node, Object[] result, int[] index) {
        if (node == null) {
            return;
        }
        postorderRecursive(node.left, result, index);
        postorderRecursive(node.right, result, index);
        result[index[0]] = node.data;
        index[0]++;
    }

    /**
     * Returns the level-order (breadth-first) traversal of the tree.
     * Time complexity: O(n).
     *
     * @return an array of elements in level order
     */
    @Override
    public Object[] levelOrder() {
        Object[] result = new Object[size];
        if (root == null) {
            return result;
        }
        Queue<Node<T>> queue = new Queue<Node<T>>();
        queue.enqueue(root);
        int i = 0;
        while (!queue.isEmpty()) {
            Node<T> current = queue.dequeue();
            result[i] = current.data;
            i++;
            if (current.left != null) {
                queue.enqueue(current.left);
            }
            if (current.right != null) {
                queue.enqueue(current.right);
            }
        }
        return result;
    }
}
