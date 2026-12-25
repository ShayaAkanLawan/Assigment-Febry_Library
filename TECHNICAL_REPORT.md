# Technical Report: AlgodatLibrary

| Metadata | Keterangan |
| :--- | :--- |
| **Nama Proyek** | AlgodatLibrary (`AlgoDat_Febry.jar`) |
| **Penulis** | Muhammad Febryan Syach Fahlevi (`F1D02510082`) |
| **Mata Kuliah** | Algoritma dan Struktur Data |
| **Lingkungan** | Java SE 25 (`JDK 25.0.4.1`, tanpa dependensi eksternal) |
| **Repository GitHub** | https://github.com/ShayaAkanLawan/Assigment-Febry_Library.git |

---

## 1. Ringkasan Eksekutif

**AlgodatLibrary** adalah library struktur data dan algoritma berbahasa Java yang dirancang secara modular, *dependency-free*, dan siap pakai. Sebelumnya, seluruh implementasi tugas mata kuliah Algoritma dan Struktur Data (`Expression Tree`, `Linkedlist`, `Queue`, `Short`, `Stack`, dan `Graph`) tersimpan sebagai proyek terpisah tanpa deklarasi `package`, memiliki duplikasi kelas utilitas (`Node.java`, `Stack.java`, `Queue.java`, `InfixToPostfix.java`), serta sebagian kelas bersifat *package-private*.

Melalui proses *refactoring* dan *packaging*, seluruh modul kini dikonsolidasikan ke dalam **6 package library utama** (`linkedlist`, `queue`, `stack`, `sorting`, `tree`, `graph`) dan **1 package pengujian** (`demo`), dilengkapi dokumentasi API ([API_DOCUMENTATION.md](../API_DOCUMENTATION.md)), dokumentasi per-package, serta distribusi artefak `.jar` (`AlgoDat_Febry.jar`) pada GitHub Releases.

---

## 2. Tujuan Perancangan

1. **Modularitas & Enkapsulasi:** Mengorganisasi seluruh topik mata kuliah ke dalam *namespace* package Java yang bersih tanpa konflik nama class (seperti `linkedlist.Node`, `stack.Node`, `sorting.Node`, dan `tree.Node`).
2. **Reusabilitas ADT:** Membuka aksesibilitas API publik (`public` class, constructor, dan method) agar dapat di-import dari proyek eksternal maupun dikemas menjadi `AlgoDat_Febry.jar`.
3. **Kebenaran & Keandalan:** Memperbaiki bug pada implementasi awal (khususnya manajemen pointer `head`/`tail` pada `SinglyLinkedList`) dan memverifikasi setiap modul melalui program demo terpisah.
4. **Dokumentasi Profesional:** Menyediakan dokumentasi teknis, API reference lengkap, serta laporan MIMSE dalam satu repositori terpadu.

---

## 3. Arsitektur & Pemetaan Modul

| Folder Asal | Package Target | Class yang Disertakan | Catatan Restrukturisasi |
| :--- | :--- | :--- | :--- |
| `Linkedlist/` | `linkedlist` | `Node`, `LinkedList`, `SinglyLinkedList`, `GenshinArchon` | Menyatukan definisi `Node`, membuka visibilitas API menjadi `public`, memperbaiki bug pointer, dan memisahkan `Main.java` ke `demo/MainLinkedList.java`. |
| `Queue/` | `queue` | `Queue` | Mengambil implementasi `Queue` berbasis circular array; file duplikat (`Stack`, `Node`, `InfixToPostfix`) dipusatkan di package `stack`. |
| `Stack/` | `stack` | `Node`, `Stack`, `InfixToPostfix` | Menjadikan field `Node` (`data`, `next`) `public` dan membungkus seluruh class ke package `stack`. |
| `Short/` | `sorting` | `Node`, `LinkedList`, `Bubblesort`, `InsertionSort`, `MergeSort`, `QuickSort`, `SelectionSort`, `ShellSort` | Memisahkan `Node` dan `LinkedList` khusus `int` ke package `sorting` agar terisolasi dari `linkedlist`. |
| `Expression Tree/` | `tree` | `Node`, `InOrder`, `PreOrder`, `PostOrder` | Mengubah `data`, `left`, dan `right` pada `tree.Node` menjadi `public` agar ekspresi tree dapat dibangun lintas package. |
| `Graph/` | `graph` | `Edge`, `GraphPeta` | Membungkus implementasi weighted undirected graph & algoritma Dijkstra ke package `graph`. |
| `MIMSE/` | `REPORT/` | `MIMSE REPORT.pdf`, `Technical Report.pdf` | Menyertakan laporan MIMSE dan Technical Report PDF ke dalam repositori sesuai ketentuan. |
| *(baru)* | `demo` | `MainLinkedList`, `MainQueue`, `MainStack`, `MainSort`, `MainTree`, `MainGraph` | Suite program demo untuk memvalidasi seluruh API publik tiap package. |

---

## 4. Rincian Implementasi & Analisis Kompleksitas

### 4.1 Package `linkedlist`
- **`Node`**: Menyimpan `Object data` dan pointer `Node next`.
- **`LinkedList` (abstract)**: Kontrak ADT dasar (`isEmpty`, `append`, `prepend`, `removeTail`, `removeHead`, `display`).
- **`SinglyLinkedList`**:
  - `append(Object)` & `prepend(Object)`: $O(1)$ berkat referensi `head` dan `tail`.
  - `insertAt(int, Object)`: $O(n)$ untuk traversal menuju indeks target.
  - `removeHead()`: $O(1)$.
  - `removeTail()` & `search(Object)`: $O(n)$.
- **`GenshinArchon`**: Subclass dari `SinglyLinkedList` dengan method helper `searchArchon(Object)`.

### 4.2 Package `queue`
- **`Queue`**: Circular Queue berbasis array `String[]` berkapasitas tetap (`capacity`).
  - `enqueue(String)`, `dequeue()`, `peek()`, `isEmpty()`, `isFull()`, `getSize()`: $O(1)$.
  - `display()`: $O(n)$.
  - Kompleksitas ruang: $O(\text{capacity})$.

### 4.3 Package `stack`
- **`Stack`**: Stack berbasis Singly Linked List untuk karakter (`char`) dengan `push`, `pop`, `peek`, dan `isEmpty` pada $O(1)$.
- **`InfixToPostfix`**: Konverter ekspresi aritmatika infix ke postfix menggunakan `Stack` dengan aturan presedensi operator (`+`/`-` = 1, `*`/`/` = 2, `^` = 3, asosiatif kanan untuk `^`) serta validasi tanda kurung. Kompleksitas waktu dan ruang $O(n)$.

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
- **`PreOrder`**, **`InOrder`**, **`PostOrder`**: Method statis `tampilkan(Node root)` untuk traversal rekursif dengan kompleksitas waktu $O(n)$ dan ruang $O(h)$ ($h$ = tinggi pohon).

### 4.6 Package `graph`
- **`Edge`**: Menyimpan simpul tujuan (`String tujuan`) dan bobot jarak (`int jarakKm`).
- **`GraphPeta`**: Weighted Undirected Graph berbasis Adjacency List (`Map<String, List<Edge>>`).
  - `tambahJalur(String, String, int)`: $O(1)$.
  - `cetakPeta()`: $O(V + E)$.
  - `cariRuteTerpendek(String, String)`: Algoritma Dijkstra dengan `PriorityQueue`, kompleksitas waktu $O((V + E) \log V)$ dan ruang $O(V + E)$.

---

## 5. Perbaikan Bug dari Implementasi Awal

Pada `SinglyLinkedList.java` di folder asal `Linkedlist/`, ditemukan dan diperbaiki 4 kondisi *edge case*:
1. **`append(Object data)` saat list kosong (`head == null`)**: Sebelumnya tidak memiliki `return`, sehingga `tail.next = newNode` menyebabkan *self-loop*. Diperbaiki dengan `return;` pada kondisi `head == null`.
2. **`prepend(Object data)` saat list kosong**: `tail` sebelumnya tetap `null`. Diperbaiki dengan memperbarui `tail = newNode` jika `tail == null`.
3. **`insertAt(int index, Object data)` pada `index == 0`**: Sebelumnya memanggil `prepend(data)` tanpa `return`, sehingga node disisipkan dua kali. Diperbaiki dengan `return;` serta validasi batas `current == null`.
4. **`removeHead()` dan `removeTail()` saat elemen terakhir dihapus**: Memastikan `tail` di-set ke `null` saat list kosong atau diperbarui ke node terakhir yang baru.

---

## 6. Pengemasan, Kompilasi & Verifikasi

- **Kompilasi:** `javac -d out -encoding UTF-8 <seluruh file .java>` pada `JDK 25.0.4.1` berhasil mengompilasi seluruh package (`linkedlist`, `queue`, `stack`, `sorting`, `tree`, `graph`, `demo`) tanpa error.
- **Distribusi JAR:** Seluruh 6 package library dikemas ke dalam `AlgoDat_Febry.jar` (16.507 bytes) dan diuji eksekusinya melalui classpath (`java -cp "AlgoDat_Febry.jar;out" demo.MainGraph`).
- **Hasil Pengujian Demo:**
  - `demo.MainLinkedList`: Operasi `append`, `searchArchon("Zhongli")`, `removeHead`, dan `removeTail` berjalan sesuai spesifikasi.
  - `demo.MainQueue`: Operasi `enqueue`, deteksi penuh (`Antrean penuh!`), `peek`, `dequeue`, dan `getSize` berjalan normal.
  - `demo.MainStack`: Operasi `push`, `peek`, `pop`, dan `InfixToPostfix.convert("(A+B)*C-D/E^F")` menghasilkan `AB+C*DEF^/-`.
  - `demo.MainSort`: Keenam algoritma (`Bubblesort`, `SelectionSort`, `InsertionSort`, `ShellSort`, `MergeSort`, `QuickSort`) mengurutkan `[42, 17, 8, 99, 23, 5]` menjadi `5 -> 8 -> 17 -> 23 -> 42 -> 99 -> null`.
  - `demo.MainTree`: Traversal ekspresi `((A+B)*(C-D))` menghasilkan Pre-order `* + A B - C D`, In-order `A + B * C - D`, dan Post-order `A B + C D - *`.
  - `demo.MainGraph`: Pencarian rute terpendek Dijkstra dari `Praya` ke `Mataram` menghasilkan `Praya -> Jonggat -> Kuripan -> Mataram` dengan total jarak `33 km`.
