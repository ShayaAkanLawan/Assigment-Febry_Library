# Package `queue`

Implementasi Circular Queue berbasis array `String` dengan kapasitas tetap.

## Public API

- `Queue(int capacity)` — inisialisasi antrean dengan kapasitas tertentu.
- `boolean isEmpty()` — $O(1)$
- `boolean isFull()` — $O(1)$
- `void enqueue(String expression)` — $O(1)$
- `String dequeue()` — $O(1)$
- `String peek()` — $O(1)$
- `int getSize()` — $O(1)$
- `void display()` — $O(n)$

## Demo

```powershell
java -cp out demo.MainQueue
```
