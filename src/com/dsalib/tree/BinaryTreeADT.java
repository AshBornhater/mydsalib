package com.dsalib.tree;

/**
 * Abstract data type for a general binary tree.
 *
 * @param <T> the type of elements stored in the tree
 */
public interface BinaryTreeADT<T> {

    /**
     * Inserts an element into the tree.
     * Time complexity: O(n) for level-order insertion.
     *
     * @param element the element to insert
     */
    void insert(T element);

    /**
     * Checks whether the tree contains the given element.
     * Time complexity: O(n).
     *
     * @param element the element to search for
     * @return true if found, false otherwise
     */
    boolean contains(T element);

    /**
     * Returns the number of nodes in the tree.
     * Time complexity: O(1).
     *
     * @return the number of nodes
     */
    int size();

    /**
     * Checks whether the tree has no nodes.
     * Time complexity: O(1).
     *
     * @return true if empty, false otherwise
     */
    boolean isEmpty();

    /**
     * Returns the height of the tree, or -1 if empty.
     * Time complexity: O(n).
     *
     * @return the tree height
     */
    int height();

    /**
     * Removes all nodes from the tree.
     * Time complexity: O(1).
     */
    void clear();

    /**
     * Returns the preorder traversal of the tree.
     * Time complexity: O(n).
     *
     * @return an array of elements in preorder
     */
    Object[] preorder();

    /**
     * Returns the inorder traversal of the tree.
     * Time complexity: O(n).
     *
     * @return an array of elements in inorder
     */
    Object[] inorder();

    /**
     * Returns the postorder traversal of the tree.
     * Time complexity: O(n).
     *
     * @return an array of elements in postorder
     */
    Object[] postorder();

    /**
     * Returns the level-order traversal of the tree.
     * Time complexity: O(n).
     *
     * @return an array of elements in level order
     */
    Object[] levelOrder();
}
