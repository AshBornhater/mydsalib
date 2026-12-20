# Package `com.dsalib.stack`

This package implements a Last-In, First-Out (LIFO) stack backed by a resizable `Object[]` array. It is completely independent of `com.dsalib.linkedlist`.

## Contents

- `StackADT<T>`: Interface defining `push`, `pop`, `peek`, `isEmpty`, `size`, and `clear`.
- `Stack<T>`: Array-based implementation with a default initial capacity of 10 and an overloaded `Stack(int initialCapacity)` constructor. When the internal array fills up, `push` allocates a new array of double the capacity and copies elements with `System.arraycopy`.

## Time complexity

| Operation | Time complexity | Notes |
| --- | --- | --- |
| `push(T)` | `O(1)` amortized | `O(n)` when the backing array doubles |
| `pop()` | `O(1)` | Clears the popped slot to `null` |
| `peek()` | `O(1)` | Reads `data[size - 1]` without modifying the stack |
| `isEmpty()` | `O(1)` | Checks `size == 0` |
| `size()` | `O(1)` | Returns the element count |
| `clear()` | `O(n)` | Sets active slots to `null` and resets `size` |

## Error handling

- Constructing `Stack(int initialCapacity)` with a value less than 1 throws `IllegalArgumentException`.
- Calling `pop()` or `peek()` on an empty stack throws `IllegalStateException`.

## API documentation

Full method signatures and parameter details are listed in [API_DOCUMENTATION.md](https://ashbornhater.github.io/mydsalib/javadoc/com/dsalib/stack/package-summary.html).
