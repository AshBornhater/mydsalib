# Package `com.dsalib.linkedlist`

This package provides linear linked list structures built around the `LinkedListADT<T>` interface. Each implementation uses private static inner `Node` classes and maintains its own references without depending on `java.util` collections.

## Contents

- `LinkedListADT<T>`: Interface defining `addFirst`, `addLast`, `addAt`, `removeFirst`, `removeLast`, `removeAt`, `get`, `contains`, `size`, `isEmpty`, `clear`, and `toArray`.
- `SinglyLinkedList<T>`: Maintains `head` and `tail` pointers. Front and back insertions run in constant time, while removing the last element walks from `head` to update `tail`.
- `DoublyLinkedList<T>`: Stores `prev` and `next` links on every node. Both `removeFirst` and `removeLast` run in constant time, and `getNode(index)` walks from whichever end is closer to the target index.
- `CircularLinkedList<T>`: Stores a single `tail` pointer where `tail.next` points to the head node. `addLast` calls `addFirst` and advances `tail` by one step.

## Time complexity

| Operation | `SinglyLinkedList` | `DoublyLinkedList` | `CircularLinkedList` |
| --- | --- | --- | --- |
| `addFirst(T)` | `O(1)` | `O(1)` | `O(1)` |
| `addLast(T)` | `O(1)` | `O(1)` | `O(1)` |
| `addAt(int, T)` | `O(n)` | `O(n)` | `O(n)` |
| `removeFirst()` | `O(1)` | `O(1)` | `O(1)` |
| `removeLast()` | `O(n)` | `O(1)` | `O(n)` |
| `removeAt(int)` | `O(n)` | `O(n)` | `O(n)` |
| `get(int)` | `O(n)` | `O(n)` | `O(n)` |
| `contains(T)` | `O(n)` | `O(n)` | `O(n)` |
| `size()` / `isEmpty()` / `clear()` | `O(1)` | `O(1)` | `O(1)` |
| `toArray()` | `O(n)` | `O(n)` | `O(n)` |

## Error handling

- Calling `removeFirst()` or `removeLast()` on an empty list throws `IllegalStateException`.
- Passing an out-of-range index to `addAt`, `removeAt`, or `get` throws `IndexOutOfBoundsException`.

## API documentation

Full method signatures and parameter details are listed in [API_DOCUMENTATION.md](https://ashbornhater.github.io/mydsalib/javadoc/com/dsalib/linkedlist/package-summary.html).
