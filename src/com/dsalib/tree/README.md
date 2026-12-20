# Package `com.dsalib.tree`

This package implements a general binary tree and a Huffman coding tree for ASCII text compression.

## Contents

- `BinaryTreeADT<T>`: Interface defining `insert`, `contains`, `size`, `isEmpty`, `height`, `clear`, `preorder`, `inorder`, `postorder`, and `levelOrder`.
- `BinaryTree<T>`: Stores nodes using a private static `Node<T>` inner class. `insert(T)` places each new element into the first open child slot using level-order traversal backed by `com.dsalib.queue.Queue`. Recursive helpers compute `contains`, `height`, `preorder`, `inorder`, and `postorder`, while `levelOrder` uses `Queue`.
- `HuffmanTree`: Builds prefix codes for ASCII characters (codes `0` to `255`). `build(String)` counts character frequencies in an `int[256]` array, creates leaf nodes, and merges the two lowest-frequency nodes via linear scans. Codes are stored in a `String[256]` table rather than a `HashMap`. Single-character inputs receive the code `"0"`.

## Time complexity

| Class | Operation | Time complexity |
| --- | --- | --- |
| `BinaryTree` | `insert(T)` | `O(n)` |
| `BinaryTree` | `contains(T)` / `height()` | `O(n)` |
| `BinaryTree` | `preorder()` / `inorder()` / `postorder()` / `levelOrder()` | `O(n)` |
| `BinaryTree` | `size()` / `isEmpty()` / `clear()` | `O(1)` |
| `HuffmanTree` | `build(String)` | `O(n + k^2)` (`n` = text length, `k` = unique characters) |
| `HuffmanTree` | `encode(String)` | `O(n)` |
| `HuffmanTree` | `decode(String)` | `O(m)` (`m` = bit string length) |
| `HuffmanTree` | `getCodeTable()` | `O(1)` (fixed 256-entry copy) |

## Error handling

- `HuffmanTree.build(String)` throws `IllegalArgumentException` if the text is `null`, empty, or contains non-ASCII characters (`>= 256`).
- `HuffmanTree.encode(String)` and `decode(String)` throw `IllegalStateException` if `build` has not been called, and `IllegalArgumentException` for `null` input, unmapped characters, invalid bit characters, or truncated codes.

## API documentation

Full method signatures and parameter details are listed in [API_DOCUMENTATION.md](https://ashbornhater.github.io/mydsalib/javadoc/com/dsalib/tree/package-summary.html).
