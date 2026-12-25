# Package `linkedlist`

Implementasi Singly Linked List bertipe `Object` beserta contoh turunannya (`GenshinArchon`).

## Public API

- `Node(Object data)` — node dengan field `public Object data` dan `public Node next`.
- `LinkedList` (abstract) — kontrak dasar `isEmpty`, `append`, `prepend`, `removeTail`, `removeHead`, `display`.
- `SinglyLinkedList`:
  - `boolean isEmpty()` — $O(1)$
  - `void append(Object data)` — $O(1)$
  - `void prepend(Object data)` — $O(1)$
  - `void insertAt(int index, Object data)` — $O(n)$
  - `void removeHead()` — $O(1)$
  - `void removeTail()` — $O(n)$
  - `Object search(Object data)` — $O(n)$
  - `void display()` — $O(n)$
- `GenshinArchon extends SinglyLinkedList`:
  - `Object searchArchon(Object archon)` — $O(n)$

## Demo

```powershell
java -cp out demo.MainLinkedList
```
