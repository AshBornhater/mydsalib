package com.dsalib.graph;

/**
 * Abstract data type for a weighted graph using an adjacency list.
 */
public interface GraphADT {

    /**
     * Adds a weighted edge between source and destination.
     * Time complexity: O(1).
     *
     * @param source the source vertex index
     * @param destination the destination vertex index
     * @param weight the edge weight
     * @throws IllegalArgumentException if either vertex index is invalid
     */
    void addEdge(int source, int destination, int weight);

    /**
     * Checks whether an edge exists from source to destination.
     * Time complexity: O(deg(source)).
     *
     * @param source the source vertex index
     * @param destination the destination vertex index
     * @return true if the edge exists, false otherwise
     * @throws IllegalArgumentException if either vertex index is invalid
     */
    boolean hasEdge(int source, int destination);

    /**
     * Returns the number of vertices in the graph.
     * Time complexity: O(1).
     *
     * @return the vertex count
     */
    int getVertexCount();

    /**
     * Returns whether the graph is directed.
     * Time complexity: O(1).
     *
     * @return true if directed, false if undirected
     */
    boolean isDirected();

    /**
     * Returns the head of the adjacency list for the given vertex.
     * Time complexity: O(1).
     *
     * @param vertex the vertex index
     * @return the head {@link Node} of the neighbor chain, or null if none
     * @throws IllegalArgumentException if vertex is invalid
     */
    Node getNeighbors(int vertex);

    /**
     * Returns all edges in the graph.
     * For undirected graphs, each edge is listed once.
     * Time complexity: O(V + E).
     *
     * @return an array of all edges
     */
    Edge[] getAllEdges();
}
