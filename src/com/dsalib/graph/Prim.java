package com.dsalib.graph;

/**
 * Prim's minimum spanning tree algorithm for undirected weighted graphs.
 */
public class Prim {

    private Prim() {
    }

    /**
     * Computes a minimum spanning tree of the given undirected graph.
     * Uses a linear scan to select the next minimum-key vertex.
     * Time complexity: O(V^2 + E).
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
            throw new IllegalStateException("Prim's algorithm requires an undirected graph");
        }
        int n = graph.getVertexCount();
        if (n <= 1) {
            return new Edge[0];
        }

        int[] key = new int[n];
        int[] parent = new int[n];
        boolean[] inMst = new boolean[n];

        for (int i = 0; i < n; i++) {
            key[i] = Integer.MAX_VALUE;
            parent[i] = -1;
        }
        key[0] = 0;

        for (int count = 0; count < n; count++) {
            int u = findMinKeyVertex(key, inMst);
            if (u == -1) {
                throw new IllegalStateException("Graph is disconnected");
            }
            inMst[u] = true;

            Node neighbor = graph.getNeighbors(u);
            while (neighbor != null) {
                int v = neighbor.destination;
                if (!inMst[v] && neighbor.weight < key[v]) {
                    key[v] = neighbor.weight;
                    parent[v] = u;
                }
                neighbor = neighbor.next;
            }
        }

        Edge[] mst = new Edge[n - 1];
        int index = 0;
        for (int v = 1; v < n; v++) {
            if (parent[v] == -1) {
                throw new IllegalStateException("Graph is disconnected");
            }
            mst[index] = new Edge(parent[v], v, key[v]);
            index++;
        }
        return mst;
    }

    private static int findMinKeyVertex(int[] key, boolean[] inMst) {
        int minVertex = -1;
        int minKey = Integer.MAX_VALUE;
        for (int i = 0; i < key.length; i++) {
            if (!inMst[i] && key[i] < minKey) {
                minKey = key[i];
                minVertex = i;
            }
        }
        return minVertex;
    }
}
