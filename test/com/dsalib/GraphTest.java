package com.dsalib;

import com.dsalib.graph.BreadthFirstSearch;
import com.dsalib.graph.DepthFirstSearch;
import com.dsalib.graph.Dijkstra;
import com.dsalib.graph.Edge;
import com.dsalib.graph.Graph;
import com.dsalib.graph.Kruskal;
import com.dsalib.graph.Prim;

/**
 * Unit tests for Graph, BFS, DFS, Dijkstra, Prim, and Kruskal.
 */
public class GraphTest {

    private GraphTest() {
    }

    /**
     * Runs all graph tests.
     */
    public static void run() {
        final Graph g = new Graph(3, false);
        g.addEdge(0, 1, 5);
        g.addEdge(1, 2, 3);
        TestHelper.assertTrue("Graph hasEdge 0-1", g.hasEdge(0, 1));
        TestHelper.assertTrue("Graph undirected hasEdge 1-0", g.hasEdge(1, 0));
        TestHelper.assertTrue("Graph not hasEdge 0-2", !g.hasEdge(0, 2));
        TestHelper.assertEquals("Graph getAllEdges count", 2, g.getAllEdges().length);
        TestHelper.assertThrows("Graph invalid vertex", IllegalArgumentException.class,
                new TestHelper.ThrowingAction() {
                    @Override
                    public void run() {
                        g.addEdge(0, 5, 1);
                    }
                });

        Graph traverseGraph = new Graph(5, false);
        traverseGraph.addEdge(0, 1, 1);
        traverseGraph.addEdge(0, 2, 1);
        traverseGraph.addEdge(1, 3, 1);
        int[] bfsOrder = BreadthFirstSearch.bfs(traverseGraph, 0);
        int[] dfsOrder = DepthFirstSearch.dfs(traverseGraph, 0);
        TestHelper.assertEquals("BFS reachable count", 4, bfsOrder.length);
        TestHelper.assertEquals("BFS start vertex", 0, bfsOrder[0]);
        TestHelper.assertEquals("DFS reachable count", 4, dfsOrder.length);
        TestHelper.assertEquals("DFS start vertex", 0, dfsOrder[0]);

        Graph spGraph = new Graph(4, true);
        spGraph.addEdge(0, 1, 4);
        spGraph.addEdge(0, 2, 1);
        spGraph.addEdge(2, 1, 2);
        spGraph.addEdge(1, 3, 1);
        Dijkstra.Result res = Dijkstra.shortestPaths(spGraph, 0);
        TestHelper.assertIntArrayEquals("Dijkstra distances", new int[]{0, 3, 1, 4}, res.getDistances());
        TestHelper.assertEquals("Dijkstra previous of 3", 1, res.getPrevious()[3]);

        Graph unreachableGraph = new Graph(3, true);
        unreachableGraph.addEdge(0, 1, 2);
        Dijkstra.Result res2 = Dijkstra.shortestPaths(unreachableGraph, 0);
        TestHelper.assertEquals("Dijkstra unreachable vertex", Integer.MAX_VALUE, res2.getDistances()[2]);

        final Graph negGraph = new Graph(2, true);
        negGraph.addEdge(0, 1, -3);
        TestHelper.assertThrows("Dijkstra negative weight", IllegalArgumentException.class,
                new TestHelper.ThrowingAction() {
                    @Override
                    public void run() {
                        Dijkstra.shortestPaths(negGraph, 0);
                    }
                });

        Graph mstGraph = new Graph(4, false);
        mstGraph.addEdge(0, 1, 10);
        mstGraph.addEdge(0, 2, 6);
        mstGraph.addEdge(0, 3, 5);
        mstGraph.addEdge(1, 3, 15);
        mstGraph.addEdge(2, 3, 4);
        Edge[] primEdges = Prim.minimumSpanningTree(mstGraph);
        Edge[] kruskalEdges = Kruskal.minimumSpanningTree(mstGraph);
        TestHelper.assertEquals("Prim MST edge count", 3, primEdges.length);
        TestHelper.assertEquals("Kruskal MST edge count", 3, kruskalEdges.length);
        TestHelper.assertEquals("Prim MST total weight", 19, totalWeight(primEdges));
        TestHelper.assertEquals("Kruskal MST total weight", 19, totalWeight(kruskalEdges));

        final Graph disconnected = new Graph(3, false);
        disconnected.addEdge(0, 1, 2);
        TestHelper.assertThrows("Prim disconnected graph", IllegalStateException.class,
                new TestHelper.ThrowingAction() {
                    @Override
                    public void run() {
                        Prim.minimumSpanningTree(disconnected);
                    }
                });
        TestHelper.assertThrows("Kruskal disconnected graph", IllegalStateException.class,
                new TestHelper.ThrowingAction() {
                    @Override
                    public void run() {
                        Kruskal.minimumSpanningTree(disconnected);
                    }
                });

        final Graph directed = new Graph(2, true);
        directed.addEdge(0, 1, 1);
        TestHelper.assertThrows("Prim directed graph", IllegalStateException.class,
                new TestHelper.ThrowingAction() {
                    @Override
                    public void run() {
                        Prim.minimumSpanningTree(directed);
                    }
                });
    }

    private static int totalWeight(Edge[] edges) {
        int sum = 0;
        for (int i = 0; i < edges.length; i++) {
            sum += edges[i].weight;
        }
        return sum;
    }
}
