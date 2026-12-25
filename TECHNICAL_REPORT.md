# Technical Report: AlgodatLibrary

## 1. Ringkasan Proyek

**AlgodatLibrary** adalah pengemasan ulang seluruh implementasi struktur data dan algoritma dari proyek tugas mata kuliah Algoritma dan Struktur Data (`Algodat`) menjadi sebuah library Java modular yang mengikuti struktur standar package-per-direktori. Sebelumnya, setiap topik (`Expression Tree`, `Linkedlist`, `Queue`, `Short`, dan `Stack`) berdiri sebagai folder terpisah tanpa deklarasi `package`, memiliki duplikasi file (`Node.java`, `Stack.java`, `Queue.java`, `InfixToPostfix.java`), serta sebagian class masih bersifat *package-private*.

Melalui restrukturisasi ini, seluruh komponen inti dipisahkan ke dalam 6 package utama (`linkedlist`, `queue`, `stack`, `sorting`, `tree`, `graph`) dan 1 package pengujian (`demo`), dibuat `public` agar dapat di-import lintas package, serta dilengkapi dokumentasi `README.md` pada level root maupun per package dan laporan di `REPORT/`.

## 2. Tujuan

1. Menyatukan seluruh modul struktur data dan algoritma ke dalam satu library Java yang rapi dan terstruktur.
2. Menghilangkan konflik nama class (seperti `Node` dan `LinkedList`) menggunakan *namespace* package Java.
3. Menyediakan program demo terpisah (`demo/Main*.java`) untuk memvalidasi setiap modul secara mandiri.
4. Memperbaiki bug pada implementasi awal agar library aman digunakan oleh kode eksternal.

## 3. Arsitektur & Pemetaan Modul

| Folder Asal | Package Target | Class yang Disertakan | Catatan Restrukturisasi |
| :--- | :--- | :--- | :--- |
| `Linkedlist/` | `linkedlist` | `Node`, `LinkedList`, `SinglyLinkedList`, `GenshinArchon` | Menggabungkan definisi `Node` yang sebelumnya duplikat, mengubah visibilitas class/method menjadi `public`, dan memisahkan `Main.java` ke `demo/MainLinkedList.java`. |
| `Queue/` | `queue` | `Queue` | Mengambil implementasi `Queue` berbasis circular array; file duplikat (`Stack`, `Node`, `InfixToPostfix`) dipusatkan di package `stack`. |
| `Stack/` | `stack` | `Node`, `Stack`, `InfixToPostfix` | Menjadikan field `Node` (`data`, `next`) `public` dan membungkus seluruh class ke package `stack`. |
| `Short/` | `sorting` | `Node`, `LinkedList`, `Bubblesort`, `InsertionSort`, `MergeSort`, `QuickSort`, `SelectionSort`, `ShellSort` | Memisahkan `Node` dan `LinkedList` khusus `int` ke package `sorting` agar tidak bentrok dengan `linkedlist`. |
| `Expression Tree/` | `tree` | `Node`, `InOrder`, `PreOrder`, `PostOrder` | Mengubah `data`, `left`, dan `right` pada `tree.Node` menjadi `public` agar tree dapat dibangun dari luar package `tree`. |
| `Graph/` | `graph` | `Edge`, `GraphPeta` | Membungkus implementasi weighted undirected graph & Dijkstra ke package `graph`. |
| `MIMSE/` | `REPORT/` | `MIMSE REPORT.pdf` | Menyertakan laporan MIMSE ke dalam repository library sesuai ketentuan. |
| *(baru)* | `demo` | `MainLinkedList`, `MainQueue`, `MainStack`, `MainSort`, `MainTree`, `MainGraph` | Program demo untuk menguji seluruh API publik tiap package. |

## 4. Rincian Implementasi & Analisis Kompleksitas

### 4.1 Package `linkedlist`
- **`Node`**: Menyimpan `Object data` dan pointer `Node next`.
- **`LinkedList` (abstract)**: Mendefinisikan kontrak dasar `isEmpty()`, `append(Object)`, `prepend(Object)`, `removeTail()`, `removeHead()`, dan `display()`.
- **`SinglyLinkedList`**:
  - `append(Object)` & `prepend(Object)`: $O(1)$ berkat referensi `head` dan `tail`.
  - `insertAt(int, Object)`: $O(n)$ untuk traversal menuju indeks target.
  - `removeHead()`: $O(1)$.
  - `removeTail()` & `search(Object)`: $O(n)$.
- **`GenshinArchon`**: Subclass dari `SinglyLinkedList` dengan method helper `searchArchon(Object)`.

### 4.2 Package `queue`
- **`Queue`**: Implementasi Circular Queue berbasis array `String[]` berkapasitas tetap (`capacity`).
  - `enqueue(String)`, `dequeue()`, `peek()`, `isEmpty()`, `isFull()`, `getSize()`: $O(1)$.
  - `display()`: $O(n)$.
  - Kompleksitas ruang: $O(\text{capacity})$.

### 4.3 Package `stack`
- **`Stack`**: Implementasi Stack berbasis Singly Linked List untuk karakter (`char`).
  - `push(char)`, `pop()`, `peek()`, `isEmpty()`: $O(1)$.
- **`InfixToPostfix`**: Mengonversi ekspresi infix menjadi postfix menggunakan `Stack` dengan aturan presedensi operator (`+`/`-` = 1, `*`/`/` = 2, `^` = 3, asosiatif kanan untuk `^`) dan validasi tanda kurung.
  - Kompleksitas waktu & ruang: $O(n)$ terhadap panjang string input.

### 4.4 Package `sorting`
Seluruh algoritma pengurutan beroperasi pada Singly Linked List bertipe `int` (`sorting.Node`):

| Class | Kompleksitas Waktu (Rata-rata) | Kompleksitas Waktu (Terburuk) | Kompleksitas Ruang |
| :--- | :--- | :--- | :--- |
| `Bubblesort` | $O(n^2)$ | $O(n^2)$ | $O(1)$ |
| `InsertionSort` | $O(n^2)$ | $O(n^2)$ | $O(1)$ |
| `SelectionSort` | $O(n^2)$ | $O(n^2)$ | $O(1)$ |
| `ShellSort` | $O(n \log n)$ – $O(n^2)$ | $O(n^2)$ *(termasuk traversal indeks linked list)* | $O(1)$ |
| `MergeSort` | $O(n \log n)$ | $O(n \log n)$ | $O(\log n)$ *(rekursi)* |
| `QuickSort` | $O(n \log n)$ | $O(n^2)$ | $O(\log n)$ – $O(n)$ *(rekursi & partisi)* |

### 4.5 Package `tree`
- **`Node`**: Menyimpan `char data`, `Node left`, dan `Node right`.
- **`PreOrder`**, **`InOrder`**, **`PostOrder`**: Masing-masing menyediakan method statis `tampilkan(Node root)` untuk traversal rekursif dengan kompleksitas waktu $O(n)$ dan kompleksitas ruang $O(h)$ ($h$ = tinggi pohon).

### 4.6 Package `graph`
- **`Edge`**: Menyimpan tujuan (`String tujuan`) dan bobot jarak (`int jarakKm`).
- **`GraphPeta`**: Implementasi Weighted Undirected Graph berbasis `Map<String, List<Edge>>`.
  - `tambahJalur(String, String, int)`: $O(1)$.
  - `cetakPeta()`: $O(V + E)$.
  - `cariRuteTerpendek(String, String)`: Algoritma Dijkstra dengan `PriorityQueue`, kompleksitas waktu $O((V + E) \log V)$ dan ruang $O(V + E)$.

## 5. Perbaikan Bug dari Kode Asal

Pada `SinglyLinkedList.java` di folder asal `Linkedlist/`, ditemukan beberapa kondisi yang berpotensi menyebabkan *infinite loop* atau *NullPointerException*:
1. **`append(Object data)` saat list kosong (`head == null`)**: Sebelumnya tidak memiliki `return` atau blok `else`, sehingga setelah `head = newNode; tail = newNode;`, kode tetap mengeksekusi `tail.next = newNode;` yang membuat node menunjuk ke dirinya sendiri (*self-loop*). Sudah diperbaiki dengan menambahkan `return;` pada kondisi `head == null`.
2. **`prepend(Object data)` saat list kosong**: `tail` sebelumnya tetap `null`. Sudah diperbaiki dengan memperbarui `tail = newNode` jika `tail == null`.
3. **`insertAt(int index, Object data)` pada `index == 0`**: Sebelumnya memanggil `prepend(data)` tanpa `return`, sehingga node disisipkan dua kali. Sudah diperbaiki dengan `return;` setelah `prepend(data)` serta pengecekan batas `current == null`.
4. **`removeHead()` dan `removeTail()` saat elemen terakhir dihapus**: Memastikan `tail` ikut di-set ke `null` saat list menjadi kosong atau diperbarui ke node terakhir yang baru.

## 6. Kompilasi & Verifikasi

- **Lingkungan Kompilasi:** Java `25.0.4.1` (`javac 25.0.4.1`).
- **Perintah Kompilasi:** `javac -d out -encoding UTF-8 <seluruh file .java>` — seluruh class pada package `linkedlist`, `queue`, `stack`, `sorting`, `tree`, `graph`, dan `demo` dikompilasi ke folder `out/` tanpa error.
- **Pengujian Demo:** Seluruh demo (`demo.MainLinkedList`, `demo.MainQueue`, `demo.MainStack`, `demo.MainSort`, `demo.MainTree`, `demo.MainGraph`) dijalankan dan berjalan normal sesuai hasil yang diharapkan.
