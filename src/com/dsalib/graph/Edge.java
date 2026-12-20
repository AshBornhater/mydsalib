package com.dsalib.graph;

/**
 * Weighted edge between two vertices, comparable by weight.
 */
public class Edge implements Comparable<Edge> {

    /** The source vertex index. */
    public int source;

    /** The destination vertex index. */
    public int destination;

    /** The weight of the edge. */
    public int weight;

    /**
     * Creates a new weighted edge.
     *
     * @param source the source vertex index
     * @param destination the destination vertex index
     * @param weight the edge weight
     */
    public Edge(int source, int destination, int weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }

    /**
     * Compares this edge to another edge by weight.
     * Time complexity: O(1).
     *
     * @param other the other edge to compare with
     * @return negative if lighter, zero if equal, positive if heavier
     */
    @Override
    public int compareTo(Edge other) {
        return Integer.compare(this.weight, other.weight);
    }
}
