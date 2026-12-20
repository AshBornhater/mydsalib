# Package `com.dsalib.search`

This package contains array searching algorithms for generic `T[]` arrays whose elements implement `Comparable<T>`. Both classes expose static `search(T[] array, T target)` methods and return `-1` when the target is absent.

## Contents

- `SequentialSearch`: Scans the array from index `0` to `array.length - 1` and returns the first index where `array[i].compareTo(target) == 0`. Works on unsorted arrays.
- `BinarySearch`: Searches a sorted ascending array by halving the `[low, high]` range on each step, computing `mid = low + (high - low) / 2` to avoid integer overflow.

## Time complexity

| Algorithm | Best | Average | Worst | Space |
| --- | --- | --- | --- | --- |
| `SequentialSearch.search` | `O(1)` | `O(n)` | `O(n)` | `O(1)` |
| `BinarySearch.search` | `O(1)` | `O(log n)` | `O(log n)` | `O(1)` |

## Error handling

- Passing a `null` array or `null` target to either `search` method throws `IllegalArgumentException`.

## API documentation

Full method signatures and parameter details are listed in [API_DOCUMENTATION.md](https://ashbornhater.github.io/mydsalib/javadoc/com/dsalib/search/package-summary.html).
