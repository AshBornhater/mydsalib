# Package `com.dsalib.queue`

This package implements a First-In, First-Out (FIFO) queue using a circular `Object[]` buffer. It does not import or use any class from `com.dsalib.linkedlist`.

## Contents

- `QueueADT<T>`: Interface defining `enqueue`, `dequeue`, `peek`, `isEmpty`, `size`, and `clear`.
- `Queue<T>`: Circular array implementation with a default initial capacity of 10 and an overloaded `Queue(int initialCapacity)` constructor. Both `front` and `rear` wrap around using `(index + 1) % data.length`. When the buffer is full, `grow()` doubles the array size and copies elements in FIFO order starting at index `0`.

## Time complexity

| Operation | Time complexity | Notes |
| --- | --- | --- |
| `enqueue(T)` | `O(1)` amortized | `O(n)` when the circular buffer resizes |
| `dequeue()` | `O(1)` | Advances `front` modulo array length |
| `peek()` | `O(1)` | Returns `data[front]` without removing it |
| `isEmpty()` | `O(1)` | Checks `size == 0` |
| `size()` | `O(1)` | Returns the element count |
| `clear()` | `O(n)` | Clears array slots and resets `front`, `rear`, and `size` |

## Error handling

- Constructing `Queue(int initialCapacity)` with a value less than 1 throws `IllegalArgumentException`.
- Calling `dequeue()` or `peek()` on an empty queue throws `IllegalStateException`.

## API documentation

Full method signatures and parameter details are listed in [API_DOCUMENTATION.md](https://ashbornhater.github.io/mydsalib/javadoc/com/dsalib/queue/package-summary.html).
