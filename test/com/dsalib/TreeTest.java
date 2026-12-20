package com.dsalib;

import com.dsalib.tree.BinaryTree;
import com.dsalib.tree.BinaryTreeADT;
import com.dsalib.tree.HuffmanTree;

/**
 * Unit tests for BinaryTree and HuffmanTree.
 */
public class TreeTest {

    private TreeTest() {
    }

    /**
     * Runs all tree tests.
     */
    public static void run() {
        BinaryTreeADT<Integer> tree = new BinaryTree<Integer>();
        TestHelper.assertTrue("BinaryTree initially empty", tree.isEmpty());
        TestHelper.assertEquals("BinaryTree empty height", -1, tree.height());

        tree.insert(1);
        TestHelper.assertEquals("BinaryTree single height", 0, tree.height());
        tree.insert(2);
        tree.insert(3);
        tree.insert(4);
        tree.insert(5);

        TestHelper.assertEquals("BinaryTree size", 5, tree.size());
        TestHelper.assertEquals("BinaryTree height", 2, tree.height());
        TestHelper.assertTrue("BinaryTree contains 4", tree.contains(4));
        TestHelper.assertTrue("BinaryTree not contains 99", !tree.contains(99));

        TestHelper.assertArrayEquals("BinaryTree levelOrder", new Object[]{1, 2, 3, 4, 5}, tree.levelOrder());
        TestHelper.assertArrayEquals("BinaryTree preorder", new Object[]{1, 2, 4, 5, 3}, tree.preorder());
        TestHelper.assertArrayEquals("BinaryTree inorder", new Object[]{4, 2, 5, 1, 3}, tree.inorder());
        TestHelper.assertArrayEquals("BinaryTree postorder", new Object[]{4, 5, 2, 3, 1}, tree.postorder());

        tree.clear();
        TestHelper.assertTrue("BinaryTree empty after clear", tree.isEmpty());

        final HuffmanTree unbuilt = new HuffmanTree();
        TestHelper.assertThrows("Huffman encode before build", IllegalStateException.class,
                new TestHelper.ThrowingAction() {
                    @Override
                    public void run() {
                        unbuilt.encode("a");
                    }
                });
        TestHelper.assertThrows("Huffman build empty", IllegalArgumentException.class,
                new TestHelper.ThrowingAction() {
                    @Override
                    public void run() {
                        unbuilt.build("");
                    }
                });

        HuffmanTree singleChar = new HuffmanTree();
        singleChar.build("aaaa");
        String singleBits = singleChar.encode("aaa");
        TestHelper.assertEquals("Huffman single char encode", "000", singleBits);
        TestHelper.assertEquals("Huffman single char decode", "aaa", singleChar.decode(singleBits));

        final HuffmanTree huffman = new HuffmanTree();
        String sample = "banana bandana";
        huffman.build(sample);
        String encoded = huffman.encode(sample);
        TestHelper.assertEquals("Huffman roundtrip", sample, huffman.decode(encoded));
        TestHelper.assertTrue("Huffman code table has 'a'", huffman.getCodeTable()['a'] != null);

        TestHelper.assertThrows("Huffman decode invalid bit", IllegalArgumentException.class,
                new TestHelper.ThrowingAction() {
                    @Override
                    public void run() {
                        huffman.decode("012");
                    }
                });
    }
}
