package com.dsalib.graph;

import com.dsalib.queue.Queue;

/**
 * Breadth-first search traversal for a {@link Graph}.
 */
public class BreadthFirstSearch {

    private BreadthFirstSearch() {
    }

    /**
     * Performs breadth-first search starting from startVertex.
     * Time complexity: O(V + E).
     *
     * @param graph the graph to traverse
     * @param startVertex the starting vertex index
     * @return an array of visited vertex indices in BFS order
     * @throws IllegalArgumentException if graph is null or startVertex is invalid
     */
    public static int[] bfs(Graph graph, int startVertex) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph must not be null");
        }
        int n = graph.getVertexCount();
        if (startVertex < 0 || startVertex >= n) {
            throw new IllegalArgumentException("Invalid start vertex: " + startVertex);
        }

        boolean[] visited = new boolean[n];
        int[] order = new int[n];
        int count = 0;

        Queue<Integer> queue = new Queue<Integer>();
        visited[startVertex] = true;
        queue.enqueue(startVertex);

        while (!queue.isEmpty()) {
            int current = queue.dequeue();
            order[count] = current;
            count++;

            Node neighbor = graph.getNeighbors(current);
            while (neighbor != null) {
                if (!visited[neighbor.destination]) {
                    visited[neighbor.destination] = true;
                    queue.enqueue(neighbor.destination);
                }
                neighbor = neighbor.next;
            }
        }

        int[] result = new int[count];
        System.arraycopy(order, 0, result, 0, count);
        return result;
    }
}
