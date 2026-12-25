# AlgodatLibrary

Library struktur data dan algoritma berbahasa Java tanpa dependensi eksternal, disusun untuk mata kuliah Algoritma dan Struktur Data.

## Struktur Proyek

```text
AlgodatLibrary/
├── README.md
├── TECHNICAL_REPORT.md
├── .gitignore
├── REPORT/
│   └── MIMSE REPORT.pdf
├── linkedlist/
│   ├── README.md
│   ├── Node.java
│   ├── LinkedList.java
│   ├── SinglyLinkedList.java
│   └── GenshinArchon.java
├── queue/
│   ├── README.md
│   └── Queue.java
├── stack/
│   ├── README.md
│   ├── Node.java
│   ├── Stack.java
│   └── InfixToPostfix.java
├── sorting/
│   ├── README.md
│   ├── Node.java
│   ├── LinkedList.java
│   ├── Bubblesort.java
│   ├── SelectionSort.java
│   ├── InsertionSort.java
│   ├── ShellSort.java
│   ├── MergeSort.java
│   └── QuickSort.java
├── tree/
│   ├── README.md
│   ├── Node.java
│   ├── PreOrder.java
│   ├── InOrder.java
│   └── PostOrder.java
├── graph/
│   ├── README.md
│   ├── Edge.java
│   └── GraphPeta.java
└── demo/
    ├── README.md
    ├── MainLinkedList.java
    ├── MainQueue.java
    ├── MainStack.java
    ├── MainSort.java
    ├── MainTree.java
    └── MainGraph.java
```

Setiap package memiliki `README.md` tersendiri yang merinci Public API, kompleksitas, dan cara menjalankan demo.

## Persyaratan

- JDK 17 atau lebih baru (diuji pada Java 25)
- Tanpa library eksternal

## Kompilasi

Dari dalam folder `AlgodatLibrary` menggunakan PowerShell:

```powershell
$files = Get-ChildItem -Recurse -Filter *.java | ForEach-Object FullName
javac -d out -encoding UTF-8 $files
```

Hasil file `.class` akan tersimpan di folder `out/` (diabaikan oleh `.gitignore`).

## Menjalankan Demo

```powershell
java -cp out demo.MainLinkedList
java -cp out demo.MainQueue
java -cp out demo.MainStack
java -cp out demo.MainSort
java -cp out demo.MainTree
java -cp out demo.MainGraph
```
