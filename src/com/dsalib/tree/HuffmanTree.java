package com.dsalib.tree;

/**
 * Huffman coding tree for ASCII text compression and decompression.
 */
public class HuffmanTree {

    private static final int ASCII_SIZE = 256;

    private static class Node {
        private char ch;
        private int freq;
        private Node left;
        private Node right;

        private Node(char ch, int freq) {
            this.ch = ch;
            this.freq = freq;
            this.left = null;
            this.right = null;
        }

        private Node(int freq, Node left, Node right) {
            this.ch = '\0';
            this.freq = freq;
            this.left = left;
            this.right = right;
        }

        private boolean isLeaf() {
            return left == null && right == null;
        }
    }

    private Node root;
    private String[] codes;

    /**
     * Creates an empty Huffman tree.
     */
    public HuffmanTree() {
        this.root = null;
        this.codes = new String[ASCII_SIZE];
    }

    /**
     * Builds the Huffman tree and code table from the given ASCII text.
     * Time complexity: O(n + k^2) where n is text length and k is unique characters.
     *
     * @param text the input text used to count character frequencies
     * @throws IllegalArgumentException if text is null, empty, or contains non-ASCII characters
     */
    public void build(String text) {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("Input text must not be null or empty");
        }
        int[] freq = new int[ASCII_SIZE];
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= ASCII_SIZE) {
                throw new IllegalArgumentException("Only ASCII characters are supported");
            }
            freq[c]++;
        }

        Node[] nodes = new Node[ASCII_SIZE];
        int count = 0;
        for (int i = 0; i < ASCII_SIZE; i++) {
            if (freq[i] > 0) {
                nodes[count] = new Node((char) i, freq[i]);
                count++;
            }
        }

        //merge two smallest nodes until one remains
        while (count > 1) {
            int firstMin = findMinIndex(nodes, count);
            Node left = nodes[firstMin];
            nodes[firstMin] = nodes[count - 1];
            count--;

            int secondMin = findMinIndex(nodes, count);
            Node right = nodes[secondMin];
            nodes[secondMin] = new Node(left.freq + right.freq, left, right);
        }

        root = nodes[0];
        codes = new String[ASCII_SIZE];
        if (root.isLeaf()) {
            codes[root.ch] = "0";
        } else {
            buildCodes(root, "");
        }
    }

    private int findMinIndex(Node[] nodes, int count) {
        int minIndex = 0;
        for (int i = 1; i < count; i++) {
            if (nodes[i].freq < nodes[minIndex].freq) {
                minIndex = i;
            }
        }
        return minIndex;
    }

    private void buildCodes(Node node, String prefix) {
        if (node == null) {
            return;
        }
        if (node.isLeaf()) {
            codes[node.ch] = prefix;
            return;
        }
        buildCodes(node.left, prefix + "0");
        buildCodes(node.right, prefix + "1");
    }

    /**
     * Encodes the given text into a binary string using the built Huffman tree.
     * Time complexity: O(n) where n is the length of text.
     *
     * @param text the text to encode
     * @return a string of '0' and '1' characters
     * @throws IllegalStateException if the tree has not been built
     * @throws IllegalArgumentException if text is null or contains an unmapped character
     */
    public String encode(String text) {
        if (root == null) {
            throw new IllegalStateException("Huffman tree has not been built");
        }
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= ASCII_SIZE || codes[c] == null) {
                throw new IllegalArgumentException("Character not in Huffman table: " + c);
            }
            sb.append(codes[c]);
        }
        return sb.toString();
    }

    /**
     * Decodes a binary string back into the original text.
     * Time complexity: O(m) where m is the length of the encoded bit string.
     *
     * @param encoded the binary string of '0' and '1' characters
     * @return the decoded text
     * @throws IllegalStateException if the tree has not been built
     * @throws IllegalArgumentException if encoded is null or contains invalid bits
     */
    public String decode(String encoded) {
        if (root == null) {
            throw new IllegalStateException("Huffman tree has not been built");
        }
        if (encoded == null) {
            throw new IllegalArgumentException("Encoded string must not be null");
        }
        if (encoded.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (root.isLeaf()) {
            //single unique character case
            for (int i = 0; i < encoded.length(); i++) {
                if (encoded.charAt(i) != '0') {
                    throw new IllegalArgumentException("Invalid bit in encoded string");
                }
                sb.append(root.ch);
            }
            return sb.toString();
        }
        Node current = root;
        for (int i = 0; i < encoded.length(); i++) {
            char bit = encoded.charAt(i);
            if (bit == '0') {
                current = current.left;
            } else if (bit == '1') {
                current = current.right;
            } else {
                throw new IllegalArgumentException("Invalid bit in encoded string: " + bit);
            }
            if (current.isLeaf()) {
                sb.append(current.ch);
                current = root;
            }
        }
        if (current != root) {
            throw new IllegalArgumentException("Incomplete Huffman code at end of input");
        }
        return sb.toString();
    }

    /**
     * Returns a copy of the ASCII code table.
     * Time complexity: O(1) (fixed size 256).
     *
     * @return a String array of length 256 indexed by character code
     */
    public String[] getCodeTable() {
        String[] copy = new String[ASCII_SIZE];
        System.arraycopy(codes, 0, copy, 0, ASCII_SIZE);
        return copy;
    }
}
