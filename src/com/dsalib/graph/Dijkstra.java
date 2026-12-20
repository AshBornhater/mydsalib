package com.dsalib.graph;

/**
 * Dijkstra's shortest path algorithm for graphs with non-negative edge weights.
 */
public class Dijkstra {

    /**
     * Holds the shortest distances and previous-vertex pointers from a source vertex.
     */
    public static class Result {
        private final int[] distances;
        private final int[] previous;

        /**
         * Creates a new Dijkstra result container.
         *
         * @param distances the shortest distance array
         * @param previous the previous vertex array
         */
        public Result(int[] distances, int[] previous) {
            this.distances = distances;
            this.previous = previous;
        }

        /**
         * Returns the shortest distance from the source to each vertex.
         * Unreachable vertices have distance {@code Integer.MAX_VALUE}.
         *
         * @return the distance array
         */
        public int[] getDistances() {
            return distances;
        }

        /**
         * Returns the previous vertex on the shortest path for each vertex.
         * Vertices with no predecessor have value -1.
         *
         * @return the previous-vertex array
         */
        public int[] getPrevious() {
            return previous;
        }
    }

    private Dijkstra() {
    }

    /**
     * Computes shortest paths from startVertex to all other vertices.
     * Uses a linear scan to select the unvisited vertex with smallest distance.
     * Time complexity: O(V^2 + E).
     *
     * @param graph the weighted graph
     * @param startVertex the source vertex index
     * @return a {@link Result} containing distances and previous vertices
     * @throws IllegalArgumentException if graph is null, startVertex is invalid, or any edge has negative weight
     */
    public static Result shortestPaths(Graph graph, int startVertex) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph must not be null");
        }
        int n = graph.getVertexCount();
        if (startVertex < 0 || startVertex >= n) {
            throw new IllegalArgumentException("Invalid start vertex: " + startVertex);
        }

        //reject negative edge weights
        for (int v = 0; v < n; v++) {
            Node check = graph.getNeighbors(v);
            while (check != null) {
                if (check.weight < 0) {
                    throw new IllegalArgumentException("Dijkstra does not support negative edge weights");
                }
                check = check.next;
            }
        }

        int[] dist = new int[n];
        int[] prev = new int[n];
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            dist[i] = Integer.MAX_VALUE;
            prev[i] = -1;
        }
        dist[startVertex] = 0;

        for (int i = 0; i < n; i++) {
            int u = findMinVertex(dist, visited);
            if (u == -1) {
                break;
            }
            visited[u] = true;

            Node neighbor = graph.getNeighbors(u);
            while (neighbor != null) {
                int v = neighbor.destination;
                if (!visited[v] && dist[u] != Integer.MAX_VALUE) {
                    int newDist = dist[u] + neighbor.weight;
                    if (newDist < dist[v]) {
                        dist[v] = newDist;
                        prev[v] = u;
                    }
                }
                neighbor = neighbor.next;
            }
        }

        return new Result(dist, prev);
    }

    private static int findMinVertex(int[] dist, boolean[] visited) {
        int minVertex = -1;
        int minDist = Integer.MAX_VALUE;
        for (int i = 0; i < dist.length; i++) {
            if (!visited[i] && dist[i] < minDist) {
                minDist = dist[i];
                minVertex = i;
            }
        }
        return minVertex;
    }
}
