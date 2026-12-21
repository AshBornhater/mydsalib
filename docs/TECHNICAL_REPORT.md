# Technical report: mydsalib

**Student Name:** Lalu Muhammad Izza Abda Maulana
**Student ID:** F1D02510067
**Course:** Data Structures and Algorithms (Semester 3)  
**Language:** Java 17

## 1. Introduction

`mydsalib` is a standalone Java 17 library of core data structures and algorithms under the root package `com.dsalib`. Every structure and algorithm is built using primitive arrays, generic arrays, and custom node classes without external libraries or `java.util` collection classes. The codebase is organized into seven packages (`linkedlist`, `stack`, `queue`, `search`, `sort`, `tree`, and `graph`) and is compiled, packaged into `out/mydsalib.jar`, documented, and demonstrated with plain JDK tools (`javac`, `jar`, `java`, and `javadoc`).

## 2. Library design and ADT principles

`mydsalib` separates abstract operations from concrete implementations using Abstract Data Type (ADT) interfaces:

- `LinkedListADT<T>` defines list operations implemented independently by `SinglyLinkedList<T>`, `DoublyLinkedList<T>`, and `CircularLinkedList<T>`.
- `StackADT<T>` defines LIFO stack operations implemented by `Stack<T>` using a resizable `Object[]` array.
- `QueueADT<T>` defines FIFO queue operations implemented by `Queue<T>` using a circular `Object[]` buffer that doubles when full.
- `BinaryTreeADT<T>` defines general tree operations and traversals implemented by `BinaryTree<T>`.
- `GraphADT` defines adjacency list graph operations implemented by `Graph`.

Internal node classes in `linkedlist` and `tree` are private static inner classes so callers cannot depend on internal pointers. The `stack` and `queue` packages do not import or reference `linkedlist`. All fields in ADT implementations are private, and invalid inputs or empty-structure removals raise standard `java.lang` exceptions (`IllegalArgumentException`, `IllegalStateException`, or `IndexOutOfBoundsException`).

## 3. Algorithms and data structures

### Linked lists

- `SinglyLinkedList<T>` maintains `head` and `tail` references for `O(1)` insertion at both ends and `O(1)` removal from the front.
- `DoublyLinkedList<T>` adds a `prev` pointer to each node, enabling `O(1)` `removeLast()` and index traversal from whichever end is closer.
- `CircularLinkedList<T>` stores only a `tail` pointer whose `next` field points to the head, allowing `O(1)` insertion at both ends without a separate `head` field.

### Stack and queue

- `Stack<T>` stores elements in an `Object[]` array and doubles capacity via `System.arraycopy` when full.
- `Queue<T>` uses modular arithmetic (`(index + 1) % data.length`) on an `Object[]` array to keep `enqueue` and `dequeue` at `O(1)` amortized time without shifting elements.

### Searching

- `SequentialSearch.search` scans an array from left to right and returns the first matching index or `-1`.
- `BinarySearch.search` halves the search interval on a sorted ascending array using `mid = low + (high - low) / 2` to avoid integer overflow.

### Sorting

- `BubbleSort` compares adjacent elements and exits early if a pass makes no swaps.
- `SelectionSort` finds the minimum element in the unsorted suffix and swaps it into place.
- `InsertionSort` shifts larger elements right to insert each element into the sorted prefix.
- `ShellSort` runs gapped insertion passes starting at `n / 2` and halving the gap each round.
- `MergeSort` recursively splits the array and merges sorted halves using a temporary `Comparable[]` buffer.
- `QuickSort` selects the middle element as pivot, partitions elements around it, and recurses on both sides.

### Trees

- `BinaryTree<T>` inserts elements in level order using the library `Queue<T>` and provides recursive `preorder`, `inorder`, `postorder`, and iterative `levelOrder` traversals.
- `HuffmanTree` builds an optimal prefix code for ASCII text (256-entry `String[]` code table). It counts frequencies in an `int[256]` array and selects the two lowest-frequency nodes via linear scans.

### Graph and graph algorithms

`Graph` stores an array of `Node` chains (`destination`, `weight`, `next`), adding edges in both directions when undirected.

- `BreadthFirstSearch` traverses reachable vertices level by level using the library `Queue<Integer>`.
- `DepthFirstSearch` explores each branch recursively before backtracking.
- `Dijkstra` computes single-source shortest paths using a linear scan for the next unvisited minimum vertex and rejects negative edge weights.
- `Prim` grows a minimum spanning tree from vertex `0` using a linear scan over vertex keys, rejecting directed or disconnected graphs.
- `Kruskal` retrieves all undirected edges via `getAllEdges()`, sorts them with `MergeSort`, and merges components using an `int[]` union-find array with path halving.

## 4. Time complexity summary

| Component | Operation / Algorithm | Best | Average | Worst |
| --- | --- | --- | --- | --- |
| `SinglyLinkedList` | `addFirst` / `addLast` / `removeFirst` | `O(1)` | `O(1)` | `O(1)` |
| `SinglyLinkedList` | `removeLast` / `get` / `contains` | `O(1)` | `O(n)` | `O(n)` |
| `DoublyLinkedList` | `addFirst` / `addLast` / `removeFirst` / `removeLast` | `O(1)` | `O(1)` | `O(1)` |
| `CircularLinkedList` | `addFirst` / `addLast` / `removeFirst` | `O(1)` | `O(1)` | `O(1)` |
| `Stack` | `push` / `pop` / `peek` | `O(1)` | `O(1)` amortized | `O(n)` on resize |
| `Queue` | `enqueue` / `dequeue` / `peek` | `O(1)` | `O(1)` amortized | `O(n)` on resize |
| `SequentialSearch` | `search` | `O(1)` | `O(n)` | `O(n)` |
| `BinarySearch` | `search` | `O(1)` | `O(log n)` | `O(log n)` |
| `BubbleSort` | `sort` | `O(n)` | `O(n^2)` | `O(n^2)` |
| `SelectionSort` | `sort` | `O(n^2)` | `O(n^2)` | `O(n^2)` |
| `InsertionSort` | `sort` | `O(n)` | `O(n^2)` | `O(n^2)` |
| `ShellSort` | `sort` | `O(n log n)` | `O(n log^2 n)` | `O(n^2)` |
| `MergeSort` | `sort` | `O(n log n)` | `O(n log n)` | `O(n log n)` |
| `QuickSort` | `sort` | `O(n log n)` | `O(n log n)` | `O(n^2)` |
| `BinaryTree` | `insert` / `contains` / traversals | `O(n)` | `O(n)` | `O(n)` |
| `HuffmanTree` | `build` | `O(n + k^2)` | `O(n + k^2)` | `O(n + k^2)` |
| `HuffmanTree` | `encode` / `decode` | `O(n)` / `O(m)` | `O(n)` / `O(m)` | `O(n)` / `O(m)` |
| `BreadthFirstSearch` | `bfs` | `O(V + E)` | `O(V + E)` | `O(V + E)` |
| `DepthFirstSearch` | `dfs` | `O(V + E)` | `O(V + E)` | `O(V + E)` |
| `Dijkstra` | `shortestPaths` | `O(V^2 + E)` | `O(V^2 + E)` | `O(V^2 + E)` |
| `Prim` | `minimumSpanningTree` | `O(V^2 + E)` | `O(V^2 + E)` | `O(V^2 + E)` |
| `Kruskal` | `minimumSpanningTree` | `O(E log E + V)` | `O(E log E + V)` | `O(E log E + V)` |

## 5. Demonstration summary

All modules and algorithms are demonstrated end-to-end in `com.dsalib.Main` and executed via `scripts/demo.sh` or `scripts/demo.bat`.

| Module | Operations demonstrated in `Main` |
| --- | --- |
| Linked lists | `SinglyLinkedList`, `DoublyLinkedList`, and `CircularLinkedList` (`addFirst`, `addLast`, `addAt`, `get`, `contains`, `removeFirst`, `removeLast`, `removeAt`, `clear`) |
| Stack and queue | `Stack` dynamic resize beyond initial capacity, `peek`, `pop`, `clear`; `Queue` circular wrap-around, resize, `peek`, `dequeue` |
| Searching | `SequentialSearch` and `BinarySearch` on found targets, last element, and missing values (`-1`) |
| Sorting | `BubbleSort`, `SelectionSort`, `InsertionSort`, `ShellSort` (with duplicates), `MergeSort` (reverse-sorted), and `QuickSort` |
| Trees | `BinaryTree` (`insert`, `size`, `height`, `contains`, all four traversals) and `HuffmanTree` (code table, compression ratio, encode/decode roundtrip) |
| Graph | `Graph` adjacency list inspection, `BreadthFirstSearch`, `DepthFirstSearch`, `Dijkstra` distances and path reconstruction, `Prim` and `Kruskal` MST edges and weights |

## 6. Conclusion

`mydsalib` implements all required data structures and algorithms under ADT interfaces with zero external dependencies, includes a full runnable demonstration in `Main`, and provides both Javadoc HTML output and written API documentation.
