# Package `tree`

Implementasi node binary/expression tree bertipe `char` dan traversal rekursif.

## Public API

- `Node(char data)` — node dengan field `public char data`, `public Node left`, `public Node right`.
- `PreOrder.tampilkan(Node root)` — Root → Left → Right, $O(n)$
- `InOrder.tampilkan(Node root)` — Left → Root → Right, $O(n)$
- `PostOrder.tampilkan(Node root)` — Left → Right → Root, $O(n)$

## Demo

```powershell
java -cp out demo.MainTree
```
