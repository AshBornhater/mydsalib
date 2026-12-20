# Package `com.dsalib.sort`

This package provides six in-place sorting algorithms for generic `T[]` arrays where `T extends Comparable<T>`. Every class exposes a `public static <T extends Comparable<T>> void sort(T[] array)` method that sorts in ascending order.

## Contents

- `BubbleSort`: Compares adjacent elements and swaps out-of-order pairs, stopping early if a full pass makes no swaps.
- `SelectionSort`: Repeatedly finds the minimum element in the unsorted suffix and swaps it into position `i`.
- `InsertionSort`: Shifts larger elements in the sorted prefix one slot to the right to insert each next element.
- `ShellSort`: Runs gapped insertion passes starting with `gap = n / 2` and halving the gap on each outer iteration.
- `MergeSort`: Splits the array recursively and merges sorted halves using a temporary `Comparable[]` buffer. Used by `Kruskal` in `com.dsalib.graph` to sort edges by weight.
- `QuickSort`: Chooses the middle element as the pivot, partitions elements around it, and recurses on both subarrays.

## Time complexity

| Algorithm | Best | Average | Worst | Extra space |
| --- | --- | --- | --- | --- |
| `BubbleSort.sort` | `O(n)` | `O(n^2)` | `O(n^2)` | `O(1)` |
| `SelectionSort.sort` | `O(n^2)` | `O(n^2)` | `O(n^2)` | `O(1)` |
| `InsertionSort.sort` | `O(n)` | `O(n^2)` | `O(n^2)` | `O(1)` |
| `ShellSort.sort` | `O(n log n)` | `O(n log^2 n)` | `O(n^2)` | `O(1)` |
| `MergeSort.sort` | `O(n log n)` | `O(n log n)` | `O(n log n)` | `O(n)` |
| `QuickSort.sort` | `O(n log n)` | `O(n log n)` | `O(n^2)` | `O(log n)` |

## Error handling

- Passing a `null` array to any `sort` method throws `IllegalArgumentException`.

## API documentation

Full method signatures and parameter details are listed in [API_DOCUMENTATION.md](https://ashbornhater.github.io/mydsalib/javadoc/com/dsalib/sort/package-summary.html).
