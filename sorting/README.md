# Package `sorting`

Implementasi 6 algoritma pengurutan pada Singly Linked List bertipe `int`.

## Public API

- `Node(int data)` — node dengan field `public int data` dan `public Node next`.
- `LinkedList` — `add(int data)`, `getHead()`, dan `static void display(Node head)`.
- Algoritma sorting (semuanya `public static Node sort(Node head)`):
  - `Bubblesort.sort(Node head)` — $O(n^2)$
  - `InsertionSort.sort(Node head)` — $O(n^2)$
  - `SelectionSort.sort(Node head)` — $O(n^2)$
  - `ShellSort.sort(Node head)` — $O(n \log n)$ – $O(n^2)$
  - `MergeSort.sort(Node head)` — $O(n \log n)$
  - `QuickSort.sort(Node head)` — rata-rata $O(n \log n)$, terburuk $O(n^2)$

## Demo

```powershell
java -cp out demo.MainSort
```
