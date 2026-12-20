package com.dsalib.graph;

/**
 * Adjacency list node representing one outgoing edge from a vertex.
 */
public class Node {

    /** The destination vertex index. */
    public int destination;

    /** The weight of the edge. */
    public int weight;

    /** The next node in the adjacency chain. */
    public Node next;

    /**
     * Creates a new adjacency list node.
     *
     * @param destination the destination vertex index
     * @param weight the edge weight
     * @param next the next node in the chain
     */
    public Node(int destination, int weight, Node next) {
        this.destination = destination;
        this.weight = weight;
        this.next = next;
    }
}
