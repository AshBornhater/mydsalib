package com.dsalib.graph;

/**
 * Depth-first search traversal for a {@link Graph}.
 */
public class DepthFirstSearch {

    private DepthFirstSearch() {
    }

    /**
     * Performs depth-first search starting from startVertex.
     * Time complexity: O(V + E).
     *
     * @param graph the graph to traverse
     * @param startVertex the starting vertex index
     * @return an array of visited vertex indices in DFS order
     * @throws IllegalArgumentException if graph is null or startVertex is invalid
     */
    public static int[] dfs(Graph graph, int startVertex) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph must not be null");
        }
        int n = graph.getVertexCount();
        if (startVertex < 0 || startVertex >= n) {
            throw new IllegalArgumentException("Invalid start vertex: " + startVertex);
        }

        boolean[] visited = new boolean[n];
        int[] order = new int[n];
        int[] count = new int[1];

        dfsRecursive(graph, startVertex, visited, order, count);

        int[] result = new int[count[0]];
        System.arraycopy(order, 0, result, 0, count[0]);
        return result;
    }

    private static void dfsRecursive(Graph graph, int vertex, boolean[] visited, int[] order, int[] count) {
        visited[vertex] = true;
        order[count[0]] = vertex;
        count[0]++;

        Node neighbor = graph.getNeighbors(vertex);
        while (neighbor != null) {
            if (!visited[neighbor.destination]) {
                dfsRecursive(graph, neighbor.destination, visited, order, count);
            }
            neighbor = neighbor.next;
        }
    }
}
