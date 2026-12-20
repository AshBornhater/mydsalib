# Package `com.dsalib.graph`

This package implements a weighted adjacency list graph along with traversal, shortest path, and minimum spanning tree algorithms.

## Contents

- `Node`: Adjacency list entry storing `int destination`, `int weight`, and `Node next`.
- `Edge`: Plain edge storing `int source`, `int destination`, and `int weight`. Implements `Comparable<Edge>` by weight.
- `GraphADT`: Interface defining `addEdge`, `hasEdge`, `getVertexCount`, `isDirected`, `getNeighbors`, and `getAllEdges`.
- `Graph`: Adjacency list implementation of `GraphADT` using a `Node[]` array. Undirected graphs add both `(source, destination)` and `(destination, source)` entries in `addEdge`, and `getAllEdges()` returns each undirected edge once (`v <= current.destination`).
- `BreadthFirstSearch`: Static `bfs(Graph, int)` returning visited vertex indices in level order using `com.dsalib.queue.Queue`.
- `DepthFirstSearch`: Static `dfs(Graph, int)` returning visited vertex indices using recursive traversal.
- `Dijkstra`: Static `shortestPaths(Graph, int)` returning a `Dijkstra.Result` with `getDistances()` and `getPrevious()`. Uses a linear scan to pick the next unvisited minimum-distance vertex. Unreachable vertices have distance `Integer.MAX_VALUE` and previous `-1`.
- `Prim`: Static `minimumSpanningTree(Graph)` returning `V - 1` `Edge` objects for an undirected connected graph using a linear scan over vertex keys.
- `Kruskal`: Static `minimumSpanningTree(Graph)` sorting `graph.getAllEdges()` with `com.dsalib.sort.MergeSort` and detecting cycles with an `int[]` union-find array using path halving.

## Time complexity

| Component | Operation / Algorithm | Time complexity |
| --- | --- | --- |
| `Graph` | `addEdge` / `getVertexCount` / `isDirected` / `getNeighbors` | `O(1)` |
| `Graph` | `hasEdge` | `O(deg(source))` |
| `Graph` | `getAllEdges` | `O(V + E)` |
| `BreadthFirstSearch` | `bfs(Graph, int)` | `O(V + E)` |
| `DepthFirstSearch` | `dfs(Graph, int)` | `O(V + E)` |
| `Dijkstra` | `shortestPaths(Graph, int)` | `O(V^2 + E)` |
| `Prim` | `minimumSpanningTree(Graph)` | `O(V^2 + E)` |
| `Kruskal` | `minimumSpanningTree(Graph)` | `O(E log E + V)` |

## Error handling

- `Graph(int vertexCount, boolean directed)` throws `IllegalArgumentException` if `vertexCount < 1`.
- Passing an out-of-range vertex index to `Graph`, `BreadthFirstSearch`, `DepthFirstSearch`, or `Dijkstra` throws `IllegalArgumentException`.
- `Dijkstra.shortestPaths` throws `IllegalArgumentException` if any edge has a negative weight.
- `Prim.minimumSpanningTree` and `Kruskal.minimumSpanningTree` throw `IllegalStateException` if the graph is directed or disconnected.

## API documentation

Full method signatures and parameter details are listed in [API_DOCUMENTATION.md](https://ashbornhater.github.io/mydsalib/javadoc/com/dsalib/graph/package-summary.html).
