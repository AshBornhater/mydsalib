# mydsalib

[![Language](https://img.shields.io/badge/LANGUAGE-JAVA%2017-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Build](https://img.shields.io/badge/BUILD-JDK-3178C6?style=for-the-badge&logo=openjdk&logoColor=white)](https://docs.oracle.com/en/java/)
[![Project](https://img.shields.io/badge/PROJECT-DATA%20STRUCTURES-00875A?style=for-the-badge)](#features)
[![Tests](https://img.shields.io/badge/TESTS-156%20PASSING-2EA44F?style=for-the-badge&logo=checkmarx&logoColor=white)](#how-to-run-tests)
[![Documentation](https://img.shields.io/badge/DOCUMENTATION-JAVADOC-0969DA?style=for-the-badge&logo=readthedocs&logoColor=white)](https://AshBornhater.github.io/mydsalib/javadoc/)
[![API](https://img.shields.io/badge/API-JAVA%20API-8250DF?style=for-the-badge&logo=coffeescript&logoColor=white)](docs/API_DOCUMENTATION.md)
 
**Author:** Lalu Muhammad Izza Abda Maulana  
**Student ID:** F1D02510067

`mydsalib` is a Java 17 library of data structures and algorithms built from scratch with arrays and node classes under the root package `com.dsalib`. It uses no external libraries, no `java.util` collections, and no Maven or Gradle plugins.
 
## About This Project
 
`mydsalib` is the final project for the Data Structures and Algorithms course. It collects the topics from the course in one library. Everything is written by hand instead of using the Java standard collections, so node linking, array resizing, and edge relaxation are all handled directly in the code.
 
Each structure has an abstract data type interface (`LinkedListADT<T>`, `StackADT<T>`, `QueueADT<T>`, `BinaryTreeADT<T>`, `GraphADT`) that is kept separate from its implementations. The `docs/` folder holds the Javadoc, a written API summary, and a technical report with the design notes, time complexity table, and test summary.

## Features
 
- Linked lists (`LinkedListADT<T>`): `SinglyLinkedList<T>`, `DoublyLinkedList<T>`, `CircularLinkedList<T>`
- Stack (`StackADT<T>`): `Stack<T>` backed by a resizable array
- Queue (`QueueADT<T>`): `Queue<T>` backed by a circular resizable array
- Searching: `SequentialSearch`, `BinarySearch`
- Sorting: `BubbleSort`, `SelectionSort`, `InsertionSort`, `ShellSort`, `MergeSort`, `QuickSort`
- Trees: `BinaryTree<T>` (`BinaryTreeADT<T>`), `HuffmanTree`
- Graph (`GraphADT`, adjacency list `Graph`): `BreadthFirstSearch`, `DepthFirstSearch`, `Dijkstra`, `Prim`, `Kruskal`
 
## Requirements
 
- JDK 17 or newer (`javac`, `jar`, `java`, and `javadoc`)
 
## How to build
 
### Using scripts
 
On Linux or macOS:
 
```bash
./scripts/build.sh
```
 
On Windows:
 
```bat
scripts\build.bat
```
 
### Using plain JDK commands
 
Compile the library and build `out/mydsalib.jar`:
 
```bash
mkdir -p out/classes
javac -encoding UTF-8 -d out/classes $(find src -name "*.java")
jar cf out/mydsalib.jar -C out/classes .
```

## How to run tests

All unit tests are written in plain Java under `test/com/dsalib/` with no external testing framework. `TestHelper.java` provides assertions (`assertTrue`, `assertEquals`, `assertArrayEquals`, `assertIntArrayEquals`, `assertThrows`) and tracks pass/fail counts, while `AllTests.java` runs all six test suites (156 test cases covering normal inputs, empty inputs, single elements, duplicates, and error cases) and exits with code `1` if any test fails. All 156 test cases pass with a 100% pass rate (0 failures):

- `LinkedListTest`: `SinglyLinkedList`, `DoublyLinkedList`, and `CircularLinkedList` (45/45 passed)
- `StackQueueTest`: `Stack` and `Queue` (including dynamic resize and circular wrap-around; 23/23 passed)
- `SearchTest`: `SequentialSearch` and `BinarySearch` (13/13 passed)
- `SortTest`: `BubbleSort`, `SelectionSort`, `InsertionSort`, `ShellSort`, `MergeSort`, and `QuickSort` (36/36 passed)
- `TreeTest`: `BinaryTree` and `HuffmanTree` (19/19 passed)
- `GraphTest`: `Graph`, `BreadthFirstSearch`, `DepthFirstSearch`, `Dijkstra`, `Prim`, and `Kruskal` (20/20 passed)

```text
Total: 156 | Passed: 156 | Failed: 0
```

### Using scripts

On Linux or macOS:

```bash
./scripts/test.sh
```

On Windows:

```bat
scripts\test.bat
```

### Using plain JDK commands

```bash
mkdir -p out/classes out/test-classes
javac -encoding UTF-8 -d out/classes $(find src -name "*.java")
javac -encoding UTF-8 -cp out/classes -d out/test-classes $(find test -name "*.java")
java -cp out/classes:out/test-classes com.dsalib.AllTests
```

(On Windows, use `;` instead of `:` in `-cp`.)
 
## How to run the demo
 
On Linux or macOS:
 
```bash
./scripts/demo.sh
```
 
On Windows:
 
```bat
scripts\demo.bat
```
 
Or using plain JDK commands:
 
```bash
mkdir -p out/classes
javac -encoding UTF-8 -d out/classes -sourcepath src src/com/dsalib/Main.java
java -cp out/classes com.dsalib.Main
```
 
Sample output:
 
```text
============================================================
                  MYDSALIB LIBRARY DEMO
============================================================
 
+----------------------------------------------------------+
| 1. LINKED LISTS                                          |
+----------------------------------------------------------+
  [SinglyLinkedList]
    After adds            : [A, B, C, D] (size=4)
    get(2) / contains(C)  : C / true
    After removeAt(1)     : B removed -> [A, C, D]
 
  [DoublyLinkedList]
    After adds            : [5, 10, 20, 30]
    removeFirst / Last    : 5, 30 -> [10, 20]
 
  [CircularLinkedList]
    After adds            : [50, 100, 200]
    removeFirst           : 50 (contains 200: true)
    After clear()         : isEmpty=true
 
+----------------------------------------------------------+
| 2. STACK AND QUEUE                                       |
+----------------------------------------------------------+
  [Stack (initial capacity=2)]
    Pushed [10,20,30,40]  : size=4, peek=40
    Pop twice             : 40, 30 (remaining size=2)
    After clear()         : isEmpty=true
 
  [Queue (circular buffer, capacity=2)]
    Dequeue first         : task1
    Wrap & resize         : size=4, peek=task2
    Dequeue next two      : task2, task3
 
+----------------------------------------------------------+
| 3. SEARCHING                                             |
+----------------------------------------------------------+
  [SequentialSearch]
    Input array           : [14, 3, 27, 8, 27, 19]
    Search 27             : index 2
    Search 99 (missing)   : index -1
 
  [BinarySearch]
    Sorted input          : [3, 8, 14, 19, 27, 35]
    Search 19             : index 3
    Search 35 (last)      : index 5
    Search 10 (missing)   : index -1
 
+----------------------------------------------------------+
| 4. SORTING                                               |
+----------------------------------------------------------+
    Normal input          : [9, 3, 7, 1, 5, 2]
    BubbleSort            : [1, 2, 3, 5, 7, 9]
    SelectionSort         : [1, 2, 3, 5, 7, 9]
    InsertionSort         : [1, 2, 3, 5, 7, 9]
    QuickSort             : [1, 2, 3, 5, 7, 9]
 
    Duplicates input      : [4, 2, 4, 1, 2, 4]
    ShellSort             : [1, 2, 2, 4, 4, 4]
 
    Reversed input        : [6, 5, 4, 3, 2, 1]
    MergeSort             : [1, 2, 3, 4, 5, 6]
 
+----------------------------------------------------------+
| 5. TREES                                                 |
+----------------------------------------------------------+
  [BinaryTree [1..7]]
    Size / Height         : 7 / 2
    Contains 5 / 99       : true / false
    Preorder              : [1, 2, 4, 5, 3, 6, 7]
    Inorder               : [4, 2, 5, 1, 6, 3, 7]
    Postorder             : [4, 5, 2, 6, 7, 3, 1]
    Level-order           : [1, 2, 3, 4, 5, 6, 7]
 
  [HuffmanTree]
    Sample text           : abracadabra (88 raw bits)
    Code table            : 'a':0  'b':110  'c':1110  'd':1111  'r':10
    Encoded bits          : 01101001110011110110100 (23 bits)
    Decoded text          : abracadabra
 
+----------------------------------------------------------+
| 6. GRAPH (ADJACENCY LIST)                                |
+----------------------------------------------------------+
  [Structure & Traversals]
    Vertices / Edges      : 5 vertices, 6 undirected edges
    Neighbors of 2        : 3(w=5), 1(w=2), 0(w=1)
    BFS from 0            : [0, 2, 1, 3, 4]
    DFS from 0            : [0, 2, 3, 4, 1]
 
  [Shortest Path (Dijkstra)]
    Distances from 0      : [0, 3, 1, 4, 7]
    Path 0 -> 4           : 0 -> 2 -> 1 -> 3 -> 4 (total cost=7)
 
  [Minimum Spanning Tree]
    Prim MST              : [2-1:2, 0-2:1, 1-3:1, 3-4:3] (weight=7)
    Kruskal MST           : [0-2:1, 1-3:1, 1-2:2, 3-4:3] (weight=7)
```
 
## How to import into another project
 
You can import `mydsalib` in two ways:
 
1. Add `out/mydsalib.jar` to your compile and runtime classpath:
   ```bash
   javac -cp out/mydsalib.jar YourProgram.java
   java -cp .:out/mydsalib.jar YourProgram
   ```
2. Copy the `src/com/dsalib` folder into your project's `src/` directory.
 
Then import the classes you need, for example:
 
```java
import com.dsalib.sort.MergeSort;
```
 
## Usage examples
 
### Linked lists
 
```java
import com.dsalib.linkedlist.LinkedListADT;
import com.dsalib.linkedlist.SinglyLinkedList;
 
LinkedListADT<String> list = new SinglyLinkedList<String>();
list.addFirst("A");
list.addLast("B");
String first = list.removeFirst();
```
 
`DoublyLinkedList<T>` and `CircularLinkedList<T>` implement the same `LinkedListADT<T>` interface.
 
### Stack
 
```java
import com.dsalib.stack.Stack;
import com.dsalib.stack.StackADT;
 
StackADT<Integer> stack = new Stack<Integer>();
stack.push(10);
stack.push(20);
int top = stack.pop();
```
 
### Queue
 
```java
import com.dsalib.queue.Queue;
import com.dsalib.queue.QueueADT;
 
QueueADT<String> queue = new Queue<String>();
queue.enqueue("first");
queue.enqueue("second");
String front = queue.dequeue();
```
 
### Searching
 
```java
import com.dsalib.search.BinarySearch;
import com.dsalib.search.SequentialSearch;
 
Integer[] data = {2, 5, 8, 12, 16};
int idx1 = SequentialSearch.search(data, 12);
int idx2 = BinarySearch.search(data, 12);
```
 
### Sorting
 
```java
import com.dsalib.sort.QuickSort;
 
Integer[] values = {9, 3, 7, 1, 5};
QuickSort.sort(values);
```
 
`BubbleSort`, `SelectionSort`, `InsertionSort`, `ShellSort`, and `MergeSort` share the same `sort(T[] array)` signature.
 
### Trees
 
```java
import com.dsalib.tree.BinaryTree;
import com.dsalib.tree.BinaryTreeADT;
import com.dsalib.tree.HuffmanTree;
 
BinaryTreeADT<Integer> tree = new BinaryTree<Integer>();
tree.insert(1);
tree.insert(2);
tree.insert(3);
Object[] inorder = tree.inorder();
 
HuffmanTree huffman = new HuffmanTree();
huffman.build("abracadabra");
String bits = huffman.encode("abra");
String text = huffman.decode(bits);
```
 
### Graph and graph algorithms
 
```java
import com.dsalib.graph.BreadthFirstSearch;
import com.dsalib.graph.DepthFirstSearch;
import com.dsalib.graph.Dijkstra;
import com.dsalib.graph.Edge;
import com.dsalib.graph.Graph;
import com.dsalib.graph.Kruskal;
import com.dsalib.graph.Prim;
 
Graph graph = new Graph(4, false);
graph.addEdge(0, 1, 4);
graph.addEdge(0, 2, 1);
graph.addEdge(2, 1, 2);
graph.addEdge(1, 3, 1);
 
int[] bfsOrder = BreadthFirstSearch.bfs(graph, 0);
int[] dfsOrder = DepthFirstSearch.dfs(graph, 0);
Dijkstra.Result shortest = Dijkstra.shortestPaths(graph, 0);
Edge[] primMst = Prim.minimumSpanningTree(graph);
Edge[] kruskalMst = Kruskal.minimumSpanningTree(graph);
```
 
## Folder structure
 
```text
mydsalib/
├── README.md
├── .gitignore
├── scripts/
│   ├── build.sh
│   ├── build.bat
│   ├── test.sh
│   ├── test.bat
│   ├── demo.sh
│   ├── demo.bat
│   ├── javadoc.sh
│   └── javadoc.bat
├── docs/
│   ├── TECHNICAL_REPORT.md
│   ├── API_DOCUMENTATION.md
│   └── javadoc/
│       └── index.html
├── src/com/dsalib/
│   ├── linkedlist/
│   ├── stack/
│   ├── queue/
│   ├── search/
│   ├── sort/
│   ├── tree/
│   ├── graph/
│   └── Main.java
└── test/com/dsalib/
    ├── TestHelper.java
    ├── AllTests.java
    ├── LinkedListTest.java
    ├── StackQueueTest.java
    ├── SearchTest.java
    ├── SortTest.java
    ├── TreeTest.java
    └── GraphTest.java
```
 
## API Documentation
 
- View Javadoc online (rendered as a web page): [API_DOCUMENTATION](https://AshBornhater.github.io/mydsalib/javadoc/)
- Generated HTML Javadoc (built from source comments, in repo): [docs/javadoc/index.html](docs/javadoc/index.html)
- Written API summary: [docs/API_DOCUMENTATION.md](docs/API_DOCUMENTATION.md)
 
To regenerate the Javadoc HTML files:
 
```bash
./scripts/javadoc.sh
```
 
Or on Windows:
 
```bat
scripts\javadoc.bat
```
 
## Technical Report
 
The full design explanation, time complexity table, and test summary are in [docs/TECHNICAL_REPORT.md](docs/TECHNICAL_REPORT.md).
 
