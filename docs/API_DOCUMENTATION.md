# mydsalib API documentation

This document summarizes every public interface, class, constructor, and method in `mydsalib` (`com.dsalib`). Each entry matches the Javadoc comments in the source files.

## Package `com.dsalib.linkedlist`

### `LinkedListADT<T>` (interface)

Implemented by `SinglyLinkedList<T>`, `DoublyLinkedList<T>`, and `CircularLinkedList<T>`.

| Method | Parameters | Return value | Exceptions | Time complexity |
| --- | --- | --- | --- | --- |
| `addFirst(T element)` | `element`: value to insert | `void` | None | `O(1)` |
| `addLast(T element)` | `element`: value to insert | `void` | None | `O(1)` |
| `addAt(int index, T element)` | `index`: target position; `element`: value | `void` | `IndexOutOfBoundsException` | `O(n)` |
| `removeFirst()` | None | `T`: removed element | `IllegalStateException` if empty | `O(1)` |
| `removeLast()` | None | `T`: removed element | `IllegalStateException` if empty | `O(1)` doubly, `O(n)` singly/circular |
| `removeAt(int index)` | `index`: position to remove | `T`: removed element | `IndexOutOfBoundsException` | `O(n)` |
| `get(int index)` | `index`: position to read | `T`: element at index | `IndexOutOfBoundsException` | `O(n)` |
| `contains(T element)` | `element`: value to find | `boolean` | None | `O(n)` |
| `size()` | None | `int`: element count | None | `O(1)` |
| `isEmpty()` | None | `boolean` | None | `O(1)` |
| `clear()` | None | `void` | None | `O(1)` |
| `toArray()` | None | `Object[]`: elements in order | None | `O(n)` |

Constructors: `SinglyLinkedList()`, `DoublyLinkedList()`, `CircularLinkedList()` each take no arguments and create an empty list.

## Package `com.dsalib.stack`

### `StackADT<T>` (interface) and `Stack<T>` (class)

Constructors:
- `Stack()`: creates a stack with default initial capacity (10).
- `Stack(int initialCapacity)`: creates a stack with the given capacity; throws `IllegalArgumentException` if `initialCapacity < 1`.

| Method | Parameters | Return value | Exceptions | Time complexity |
| --- | --- | --- | --- | --- |
| `push(T element)` | `element`: value to push | `void` | None | `O(1)` amortized |
| `pop()` | None | `T`: top element | `IllegalStateException` if empty | `O(1)` |
| `peek()` | None | `T`: top element | `IllegalStateException` if empty | `O(1)` |
| `isEmpty()` | None | `boolean` | None | `O(1)` |
| `size()` | None | `int`: element count | None | `O(1)` |
| `clear()` | None | `void` | None | `O(n)` in `Stack`, `O(1)` in ADT contract |

## Package `com.dsalib.queue`

### `QueueADT<T>` (interface) and `Queue<T>` (class)

Constructors:
- `Queue()`: creates a queue with default initial capacity (10).
- `Queue(int initialCapacity)`: creates a queue with the given capacity; throws `IllegalArgumentException` if `initialCapacity < 1`.

| Method | Parameters | Return value | Exceptions | Time complexity |
| --- | --- | --- | --- | --- |
| `enqueue(T element)` | `element`: value to add | `void` | None | `O(1)` amortized |
| `dequeue()` | None | `T`: front element | `IllegalStateException` if empty | `O(1)` |
| `peek()` | None | `T`: front element | `IllegalStateException` if empty | `O(1)` |
| `isEmpty()` | None | `boolean` | None | `O(1)` |
| `size()` | None | `int`: element count | None | `O(1)` |
| `clear()` | None | `void` | None | `O(n)` in `Queue`, `O(1)` in ADT contract |

## Package `com.dsalib.search`

### `SequentialSearch` and `BinarySearch`

| Method | Parameters | Return value | Exceptions | Time complexity |
| --- | --- | --- | --- | --- |
| `SequentialSearch.search(T[] array, T target)` | `array`: array to search; `target`: value | `int`: index or `-1` | `IllegalArgumentException` if `array` or `target` is null | `O(n)` |
| `BinarySearch.search(T[] array, T target)` | `array`: sorted ascending array; `target`: value | `int`: index or `-1` | `IllegalArgumentException` if `array` or `target` is null | `O(log n)` |

## Package `com.dsalib.sort`

All sorting classes provide `public static <T extends Comparable<T>> void sort(T[] array)`. Each throws `IllegalArgumentException` if `array` is null.

| Class and method | Parameters | Return value | Exceptions | Time complexity |
| --- | --- | --- | --- | --- |
| `BubbleSort.sort(T[] array)` | `array`: array to sort | `void` | `IllegalArgumentException` | `O(n^2)` average/worst, `O(n)` best |
| `SelectionSort.sort(T[] array)` | `array`: array to sort | `void` | `IllegalArgumentException` | `O(n^2)` |
| `InsertionSort.sort(T[] array)` | `array`: array to sort | `void` | `IllegalArgumentException` | `O(n^2)` average/worst, `O(n)` best |
| `ShellSort.sort(T[] array)` | `array`: array to sort | `void` | `IllegalArgumentException` | `O(n log^2 n)` to `O(n^2)` |
| `MergeSort.sort(T[] array)` | `array`: array to sort | `void` | `IllegalArgumentException` | `O(n log n)` |
| `QuickSort.sort(T[] array)` | `array`: array to sort | `void` | `IllegalArgumentException` | `O(n log n)` average, `O(n^2)` worst |

## Package `com.dsalib.tree`

### `BinaryTreeADT<T>` (interface) and `BinaryTree<T>` (class)

Constructor: `BinaryTree()` creates an empty binary tree.

| Method | Parameters | Return value | Exceptions | Time complexity |
| --- | --- | --- | --- | --- |
| `insert(T element)` | `element`: value to insert | `void` | None | `O(n)` |
| `contains(T element)` | `element`: value to find | `boolean` | None | `O(n)` |
| `size()` | None | `int`: node count | None | `O(1)` |
| `isEmpty()` | None | `boolean` | None | `O(1)` |
| `height()` | None | `int`: height or `-1` if empty | None | `O(n)` |
| `clear()` | None | `void` | None | `O(1)` |
| `preorder()` | None | `Object[]` | None | `O(n)` |
| `inorder()` | None | `Object[]` | None | `O(n)` |
| `postorder()` | None | `Object[]` | None | `O(n)` |
| `levelOrder()` | None | `Object[]` | None | `O(n)` |

### `HuffmanTree` (class)

Constructor: `HuffmanTree()` creates an empty Huffman tree.

| Method | Parameters | Return value | Exceptions | Time complexity |
| --- | --- | --- | --- | --- |
| `build(String text)` | `text`: ASCII sample text | `void` | `IllegalArgumentException` if null, empty, or non-ASCII | `O(n + k^2)` |
| `encode(String text)` | `text`: ASCII text to encode | `String`: bit string | `IllegalStateException` if not built; `IllegalArgumentException` if invalid | `O(n)` |
| `decode(String encoded)` | `encoded`: bit string of `'0'` and `'1'` | `String`: decoded text | `IllegalStateException` if not built; `IllegalArgumentException` if invalid | `O(m)` |
| `getCodeTable()` | None | `String[]`: copy of 256-entry ASCII table | None | `O(1)` |

## Package `com.dsalib.graph`

### `Node` and `Edge`

- `Node(int destination, int weight, Node next)`: public fields `destination`, `weight`, and `next`.
- `Edge(int source, int destination, int weight)`: public fields `source`, `destination`, and `weight`. Implements `Comparable<Edge>` via `compareTo(Edge other)` in `O(1)` time.

### `GraphADT` (interface) and `Graph` (class)

Constructor: `Graph(int vertexCount, boolean directed)`; throws `IllegalArgumentException` if `vertexCount < 1`.

| Method | Parameters | Return value | Exceptions | Time complexity |
| --- | --- | --- | --- | --- |
| `addEdge(int source, int destination, int weight)` | `source`, `destination`, `weight` | `void` | `IllegalArgumentException` if vertex invalid | `O(1)` |
| `hasEdge(int source, int destination)` | `source`, `destination` | `boolean` | `IllegalArgumentException` if vertex invalid | `O(deg(source))` |
| `getVertexCount()` | None | `int` | None | `O(1)` |
| `isDirected()` | None | `boolean` | None | `O(1)` |
| `getNeighbors(int vertex)` | `vertex`: vertex index | `Node`: head of chain or null | `IllegalArgumentException` if vertex invalid | `O(1)` |
| `getAllEdges()` | None | `Edge[]`: all edges (undirected once) | None | `O(V + E)` |

### Graph algorithms

| Method | Parameters | Return value | Exceptions | Time complexity |
| --- | --- | --- | --- | --- |
| `BreadthFirstSearch.bfs(Graph graph, int startVertex)` | `graph`, `startVertex` | `int[]`: visit order | `IllegalArgumentException` | `O(V + E)` |
| `DepthFirstSearch.dfs(Graph graph, int startVertex)` | `graph`, `startVertex` | `int[]`: visit order | `IllegalArgumentException` | `O(V + E)` |
| `Dijkstra.shortestPaths(Graph graph, int startVertex)` | `graph`, `startVertex` | `Dijkstra.Result` (`getDistances()`, `getPrevious()`) | `IllegalArgumentException` (including negative weights) | `O(V^2 + E)` |
| `Prim.minimumSpanningTree(Graph graph)` | `graph` | `Edge[]`: `V - 1` MST edges | `IllegalArgumentException`, `IllegalStateException` if directed or disconnected | `O(V^2 + E)` |
| `Kruskal.minimumSpanningTree(Graph graph)` | `graph` | `Edge[]`: `V - 1` MST edges | `IllegalArgumentException`, `IllegalStateException` if directed or disconnected | `O(E log E + V)` |
