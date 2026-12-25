# Package `graph`

Implementasi Weighted Undirected Graph menggunakan Adjacency List beserta pencarian rute terpendek dengan algoritma Dijkstra.

## Public API

- `Edge(String tujuan, int jarakKm)`:
  - `String getTujuan()` — $O(1)$
  - `int getJarakKm()` — $O(1)$
- `GraphPeta`:
  - `void tambahJalur(String asal, String tujuan, int jarakKm)` — $O(1)$
  - `void cetakPeta()` — $O(V + E)$
  - `void cariRuteTerpendek(String mulai, String target)` — $O((V + E) \log V)$ menggunakan Dijkstra + `PriorityQueue`

## Demo

```powershell
java -cp out demo.MainGraph
```
