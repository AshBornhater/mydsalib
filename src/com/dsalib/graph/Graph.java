package com.dsalib.graph;

/**
 * Adjacency list implementation of {@link GraphADT}.
 */
public class Graph implements GraphADT {

    private final int vertexCount;
    private final boolean directed;
    private final Node[] adjacencyList;

    /**
     * Creates a graph with the given number of vertices.
     *
     * @param vertexCount the number of vertices (must be positive)
     * @param directed true for a directed graph, false for undirected
     * @throws IllegalArgumentException if vertexCount is less than 1
     */
    public Graph(int vertexCount, boolean directed) {
        if (vertexCount < 1) {
            throw new IllegalArgumentException("Vertex count must be at least 1");
        }
        this.vertexCount = vertexCount;
        this.directed = directed;
        this.adjacencyList = new Node[vertexCount];
    }

    /**
     * Adds a weighted edge between source and destination.
     * Adds both directions when the graph is undirected.
     * Time complexity: O(1).
     *
     * @param source the source vertex index
     * @param destination the destination vertex index
     * @param weight the edge weight
     * @throws IllegalArgumentException if either vertex index is out of range
     */
    @Override
    public void addEdge(int source, int destination, int weight) {
        validateVertex(source);
        validateVertex(destination);
        adjacencyList[source] = new Node(destination, weight, adjacencyList[source]);
        if (!directed && source != destination) {
            adjacencyList[destination] = new Node(source, weight, adjacencyList[destination]);
        }
    }

    /**
     * Checks whether an edge exists from source to destination.
     * Time complexity: O(deg(source)).
     *
     * @param source the source vertex index
     * @param destination the destination vertex index
     * @return true if the edge exists, false otherwise
     * @throws IllegalArgumentException if either vertex index is out of range
     */
    @Override
    public boolean hasEdge(int source, int destination) {
        validateVertex(source);
        validateVertex(destination);
        Node current = adjacencyList[source];
        while (current != null) {
            if (current.destination == destination) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Returns the number of vertices in the graph.
     * Time complexity: O(1).
     *
     * @return the vertex count
     */
    @Override
    public int getVertexCount() {
        return vertexCount;
    }

    /**
     * Returns whether the graph is directed.
     * Time complexity: O(1).
     *
     * @return true if directed, false if undirected
     */
    @Override
    public boolean isDirected() {
        return directed;
    }

    /**
     * Returns the head of the adjacency chain for the given vertex.
     * Time complexity: O(1).
     *
     * @param vertex the vertex index
     * @return the head {@link Node}, or null if the vertex has no neighbors
     * @throws IllegalArgumentException if vertex is out of range
     */
    @Override
    public Node getNeighbors(int vertex) {
        validateVertex(vertex);
        return adjacencyList[vertex];
    }

    /**
     * Returns all edges in the graph.
     * Each undirected edge is included once.
     * Time complexity: O(V + E).
     *
     * @return an array containing all edges
     */
    @Override
    public Edge[] getAllEdges() {
        int edgeCount = 0;
        for (int v = 0; v < vertexCount; v++) {
            Node current = adjacencyList[v];
            while (current != null) {
                if (directed || v <= current.destination) {
                    edgeCount++;
                }
                current = current.next;
            }
        }
        Edge[] edges = new Edge[edgeCount];
        int index = 0;
        for (int v = 0; v < vertexCount; v++) {
            Node current = adjacencyList[v];
            while (current != null) {
                //list undirected edge once
                if (directed || v <= current.destination) {
                    edges[index] = new Edge(v, current.destination, current.weight);
                    index++;
                }
                current = current.next;
            }
        }
        return edges;
    }

    private void validateVertex(int vertex) {
        if (vertex < 0 || vertex >= vertexCount) {
            throw new IllegalArgumentException("Invalid vertex index: " + vertex);
        }
    }
}
