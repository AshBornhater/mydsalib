package com.dsalib;

import com.dsalib.graph.BreadthFirstSearch;
import com.dsalib.graph.DepthFirstSearch;
import com.dsalib.graph.Dijkstra;
import com.dsalib.graph.Edge;
import com.dsalib.graph.Graph;
import com.dsalib.graph.Kruskal;
import com.dsalib.graph.Node;
import com.dsalib.graph.Prim;
import com.dsalib.linkedlist.CircularLinkedList;
import com.dsalib.linkedlist.DoublyLinkedList;
import com.dsalib.linkedlist.LinkedListADT;
import com.dsalib.linkedlist.SinglyLinkedList;
import com.dsalib.queue.Queue;
import com.dsalib.queue.QueueADT;
import com.dsalib.search.BinarySearch;
import com.dsalib.search.SequentialSearch;
import com.dsalib.sort.BubbleSort;
import com.dsalib.sort.InsertionSort;
import com.dsalib.sort.MergeSort;
import com.dsalib.sort.QuickSort;
import com.dsalib.sort.SelectionSort;
import com.dsalib.sort.ShellSort;
import com.dsalib.stack.Stack;
import com.dsalib.stack.StackADT;
import com.dsalib.tree.BinaryTree;
import com.dsalib.tree.BinaryTreeADT;
import com.dsalib.tree.HuffmanTree;

/**
 * Detailed runnable demonstration of every module and algorithm in mydsalib.
 */
public class Main {

    private Main() {
    }

    /**
     * Runs fixed-input demonstrations for all library modules.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("                  MYDSALIB LIBRARY DEMO                     ");
        System.out.println("============================================================");
        System.out.println();

        demoLinkedLists();
        demoStackAndQueue();
        demoSearch();
        demoSort();
        demoTrees();
        demoGraph();
    }

    private static void demoLinkedLists() {
        printHeader("1. LINKED LISTS");

        LinkedListADT<String> singly = new SinglyLinkedList<String>();
        singly.addLast("B");
        singly.addFirst("A");
        singly.addLast("D");
        singly.addAt(2, "C");
        printSubTitle("SinglyLinkedList");
        printRow("After adds", arrayToString(singly.toArray()) + " (size=" + singly.size() + ")");
        printRow("get(2) / contains(C)", singly.get(2) + " / " + singly.contains("C"));
        printRow("After removeAt(1)", singly.removeAt(1) + " removed -> " + arrayToString(singly.toArray()));
        System.out.println();

        LinkedListADT<Integer> doubly = new DoublyLinkedList<Integer>();
        doubly.addLast(10);
        doubly.addLast(20);
        doubly.addLast(30);
        doubly.addFirst(5);
        printSubTitle("DoublyLinkedList");
        printRow("After adds", arrayToString(doubly.toArray()));
        printRow("removeFirst / Last", doubly.removeFirst() + ", " + doubly.removeLast()
                + " -> " + arrayToString(doubly.toArray()));
        System.out.println();

        LinkedListADT<Integer> circular = new CircularLinkedList<Integer>();
        circular.addLast(100);
        circular.addLast(200);
        circular.addFirst(50);
        printSubTitle("CircularLinkedList");
        printRow("After adds", arrayToString(circular.toArray()));
        printRow("removeFirst", circular.removeFirst() + " (contains 200: " + circular.contains(200) + ")");
        circular.clear();
        printRow("After clear()", "isEmpty=" + circular.isEmpty());
        System.out.println();
    }

    private static void demoStackAndQueue() {
        printHeader("2. STACK AND QUEUE");

        StackADT<Integer> stack = new Stack<Integer>(2);
        stack.push(10);
        stack.push(20);
        //push beyond initial capacity 2
        stack.push(30);
        stack.push(40);
        printSubTitle("Stack (initial capacity=2)");
        printRow("Pushed [10,20,30,40]", "size=" + stack.size() + ", peek=" + stack.peek());
        printRow("Pop twice", stack.pop() + ", " + stack.pop() + " (remaining size=" + stack.size() + ")");
        stack.clear();
        printRow("After clear()", "isEmpty=" + stack.isEmpty());
        System.out.println();

        QueueADT<String> queue = new Queue<String>(2);
        queue.enqueue("task1");
        queue.enqueue("task2");
        printSubTitle("Queue (circular buffer, capacity=2)");
        printRow("Dequeue first", queue.dequeue());
        //wrap around and grow circular buffer
        queue.enqueue("task3");
        queue.enqueue("task4");
        queue.enqueue("task5");
        printRow("Wrap & resize", "size=" + queue.size() + ", peek=" + queue.peek());
        printRow("Dequeue next two", queue.dequeue() + ", " + queue.dequeue());
        System.out.println();
    }

    private static void demoSearch() {
        printHeader("3. SEARCHING");

        Integer[] unsorted = {14, 3, 27, 8, 27, 19};
        printSubTitle("SequentialSearch");
        printRow("Input array", arrayToString(unsorted));
        printRow("Search 27", "index " + SequentialSearch.search(unsorted, 27));
        printRow("Search 99 (missing)", "index " + SequentialSearch.search(unsorted, 99));
        System.out.println();

        Integer[] sorted = {3, 8, 14, 19, 27, 35};
        printSubTitle("BinarySearch");
        printRow("Sorted input", arrayToString(sorted));
        printRow("Search 19", "index " + BinarySearch.search(sorted, 19));
        printRow("Search 35 (last)", "index " + BinarySearch.search(sorted, 35));
        printRow("Search 10 (missing)", "index " + BinarySearch.search(sorted, 10));
        System.out.println();
    }

    private static void demoSort() {
        printHeader("4. SORTING");

        Integer[] normal = {9, 3, 7, 1, 5, 2};
        Integer[] withDups = {4, 2, 4, 1, 2, 4};
        Integer[] reversed = {6, 5, 4, 3, 2, 1};

        printRow("Normal input", arrayToString(normal));
        Integer[] b = copyArray(normal);
        BubbleSort.sort(b);
        printRow("BubbleSort", arrayToString(b));

        Integer[] s = copyArray(normal);
        SelectionSort.sort(s);
        printRow("SelectionSort", arrayToString(s));

        Integer[] ins = copyArray(normal);
        InsertionSort.sort(ins);
        printRow("InsertionSort", arrayToString(ins));

        Integer[] q = copyArray(normal);
        QuickSort.sort(q);
        printRow("QuickSort", arrayToString(q));
        System.out.println();

        Integer[] sh = copyArray(withDups);
        ShellSort.sort(sh);
        printRow("Duplicates input", arrayToString(withDups));
        printRow("ShellSort", arrayToString(sh));
        System.out.println();

        Integer[] m = copyArray(reversed);
        MergeSort.sort(m);
        printRow("Reversed input", arrayToString(reversed));
        printRow("MergeSort", arrayToString(m));
        System.out.println();
    }

    private static void demoTrees() {
        printHeader("5. TREES");

        BinaryTreeADT<Integer> tree = new BinaryTree<Integer>();
        for (int i = 1; i <= 7; i++) {
            tree.insert(i);
        }
        printSubTitle("BinaryTree [1..7]");
        printRow("Size / Height", tree.size() + " / " + tree.height());
        printRow("Contains 5 / 99", tree.contains(5) + " / " + tree.contains(99));
        printRow("Preorder", arrayToString(tree.preorder()));
        printRow("Inorder", arrayToString(tree.inorder()));
        printRow("Postorder", arrayToString(tree.postorder()));
        printRow("Level-order", arrayToString(tree.levelOrder()));
        System.out.println();

        String sample = "abracadabra";
        HuffmanTree huffman = new HuffmanTree();
        huffman.build(sample);
        String[] table = huffman.getCodeTable();
        StringBuilder codes = new StringBuilder();
        for (int i = 0; i < table.length; i++) {
            if (table[i] != null) {
                if (codes.length() > 0) {
                    codes.append("  ");
                }
                codes.append("'").append((char) i).append("':").append(table[i]);
            }
        }
        String encoded = huffman.encode(sample);
        String decoded = huffman.decode(encoded);
        int rawBits = sample.length() * 8;
        printSubTitle("HuffmanTree");
        printRow("Sample text", sample + " (" + rawBits + " raw bits)");
        printRow("Code table", codes.toString());
        printRow("Encoded bits", encoded + " (" + encoded.length() + " bits)");
        printRow("Decoded text", decoded);
        System.out.println();
    }

    private static void demoGraph() {
        printHeader("6. GRAPH (ADJACENCY LIST)");

        Graph graph = new Graph(5, false);
        graph.addEdge(0, 1, 4);
        graph.addEdge(0, 2, 1);
        graph.addEdge(2, 1, 2);
        graph.addEdge(1, 3, 1);
        graph.addEdge(2, 3, 5);
        graph.addEdge(3, 4, 3);

        printSubTitle("Structure & Traversals");
        printRow("Vertices / Edges", graph.getVertexCount() + " vertices, " + graph.getAllEdges().length + " undirected edges");
        printRow("Neighbors of 2", neighborsToString(graph.getNeighbors(2)));
        printRow("BFS from 0", intArrayToString(BreadthFirstSearch.bfs(graph, 0)));
        printRow("DFS from 0", intArrayToString(DepthFirstSearch.dfs(graph, 0)));
        System.out.println();

        Dijkstra.Result shortest = Dijkstra.shortestPaths(graph, 0);
        int[] dist = shortest.getDistances();
        int[] prev = shortest.getPrevious();
        printSubTitle("Shortest Path (Dijkstra)");
        printRow("Distances from 0", intArrayToString(dist));
        printRow("Path 0 -> 4", formatPath(prev, 4) + " (total cost=" + dist[4] + ")");
        System.out.println();

        Edge[] primMst = Prim.minimumSpanningTree(graph);
        Edge[] kruskalMst = Kruskal.minimumSpanningTree(graph);
        printSubTitle("Minimum Spanning Tree");
        printRow("Prim MST", edgesToString(primMst) + " (weight=" + totalWeight(primMst) + ")");
        printRow("Kruskal MST", edgesToString(kruskalMst) + " (weight=" + totalWeight(kruskalMst) + ")");
        System.out.println();
    }

    private static void printHeader(String title) {
        System.out.println("+----------------------------------------------------------+");
        System.out.println("| " + padRight(title, 56) + " |");
        System.out.println("+----------------------------------------------------------+");
    }

    private static void printSubTitle(String subtitle) {
        System.out.println("  [" + subtitle + "]");
    }

    private static void printRow(String label, String value) {
        System.out.println("    " + padRight(label, 22) + ": " + value);
    }

    private static String padRight(String text, int width) {
        if (text.length() >= width) {
            return text;
        }
        StringBuilder sb = new StringBuilder(text);
        while (sb.length() < width) {
            sb.append(' ');
        }
        return sb.toString();
    }

    private static Integer[] copyArray(Integer[] source) {
        Integer[] copy = new Integer[source.length];
        System.arraycopy(source, 0, copy, 0, source.length);
        return copy;
    }

    private static String arrayToString(Object[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(arr[i]);
        }
        sb.append("]");
        return sb.toString();
    }

    private static String intArrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(arr[i]);
        }
        sb.append("]");
        return sb.toString();
    }

    private static String neighborsToString(Node head) {
        StringBuilder sb = new StringBuilder();
        Node current = head;
        while (current != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(current.destination).append("(w=").append(current.weight).append(")");
            current = current.next;
        }
        return sb.toString();
    }

    private static String formatPath(int[] prev, int target) {
        int[] reversed = new int[prev.length];
        int count = 0;
        int curr = target;
        while (curr != -1) {
            reversed[count] = curr;
            count++;
            curr = prev[curr];
        }
        StringBuilder sb = new StringBuilder();
        for (int i = count - 1; i >= 0; i--) {
            sb.append(reversed[i]);
            if (i > 0) {
                sb.append(" -> ");
            }
        }
        return sb.toString();
    }

    private static String edgesToString(Edge[] edges) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < edges.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(edges[i].source).append("-").append(edges[i].destination).append(":").append(edges[i].weight);
        }
        sb.append("]");
        return sb.toString();
    }

    private static int totalWeight(Edge[] edges) {
        int sum = 0;
        for (int i = 0; i < edges.length; i++) {
            sum += edges[i].weight;
        }
        return sum;
    }
}
