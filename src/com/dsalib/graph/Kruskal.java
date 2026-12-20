package com.dsalib.graph;

import com.dsalib.sort.MergeSort;

/**
 * Kruskal's minimum spanning tree algorithm for undirected weighted graphs.
 */
public class Kruskal {

    private Kruskal() {
    }

    /**
     * Computes a minimum spanning tree of the given undirected graph.
     * Sorts edges with {@link MergeSort} and uses union-find to detect cycles.
     * Time complexity: O(E log E + V).
     *
     * @param graph the undirected weighted graph
     * @return an array of V - 1 edges forming the minimum spanning tree
     * @throws IllegalArgumentException if graph is null
     * @throws IllegalStateException if graph is directed or disconnected
     */
    public static Edge[] minimumSpanningTree(Graph graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph must not be null");
        }
        if (graph.isDirected()) {
            throw new IllegalStateException("Kruskal's algorithm requires an undirected graph");
        }
        int n = graph.getVertexCount();
        if (n <= 1) {
            return new Edge[0];
        }

        Edge[] edges = graph.getAllEdges();
        MergeSort.sort(edges);

        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        Edge[] mst = new Edge[n - 1];
        int mstCount = 0;

        for (int i = 0; i < edges.length && mstCount < n - 1; i++) {
            Edge edge = edges[i];
            int rootU = find(parent, edge.source);
            int rootV = find(parent, edge.destination);
            //add edge if no cycle formed
            if (rootU != rootV) {
                mst[mstCount] = edge;
                mstCount++;
                parent[rootU] = rootV;
            }
        }

        if (mstCount < n - 1) {
            throw new IllegalStateException("Graph is disconnected");
        }
        return mst;
    }

    private static int find(int[] parent, int vertex) {
        while (parent[vertex] != vertex) {
            parent[vertex] = parent[parent[vertex]];
            vertex = parent[vertex];
        }
        return vertex;
    }
}
