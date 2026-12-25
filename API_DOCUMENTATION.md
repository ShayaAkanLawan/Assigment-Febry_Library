# API Documentation — AlgodatLibrary

Dokumentasi lengkap API publik untuk seluruh package di **AlgodatLibrary** (`linkedlist`, `queue`, `stack`, `sorting`, `tree`, `graph`).

---

## 1. Package `linkedlist`

### `linkedlist.Node`
Node untuk Singly Linked List generik bertipe `Object`.

- **Field:**
  - `public Object data` — nilai yang disimpan pada node.
  - `public Node next` — referensi ke node berikutnya.
- **Constructor:**
  - `public Node(Object data)` — membuat node baru dengan `next = null`.

### `linkedlist.LinkedList` *(abstract)*
Kelas abstrak yang mendefinisikan kontrak dasar ADT Linked List.

- **Protected Field:** `Node head`, `Node tail`, `int total`
- **Abstract Method:**
  - `public abstract boolean isEmpty()`
  - `public abstract void append(Object data)`
  - `public abstract void prepend(Object data)`
  - `public abstract void removeTail()`
  - `public abstract void removeHead()`
  - `public abstract void display()`

### `linkedlist.SinglyLinkedList` *(extends `LinkedList`)*
Implementasi Singly Linked List dengan pointer `head` dan `tail`.

| Method | Deskripsi | Kompleksitas |
| :--- | :--- | :--- |
| `public boolean isEmpty()` | Mengembalikan `true` jika list kosong. | $O(1)$ |
| `public void append(Object data)` | Menambahkan elemen di akhir list (`tail`). | $O(1)$ |
| `public void prepend(Object data)` | Menambahkan elemen di awal list (`head`). | $O(1)$ |
| `public void insertAt(int index, Object data)` | Menyisipkan elemen pada indeks tertentu. | $O(n)$ |
| `public void removeHead()` | Menghapus elemen pertama. | $O(1)$ |
| `public void removeTail()` | Menghapus elemen terakhir. | $O(n)$ |
| `public Object search(Object data)` | Mencari elemen berdasarkan `Objects.equals`; mengembalikan objek atau `null`. | $O(n)$ |
| `public void display()` | Mencetak seluruh isi list ke stdout (`a -> b -> null`). | $O(n)$ |

### `linkedlist.GenshinArchon` *(extends `SinglyLinkedList`)*
- `public Object searchArchon(Object archon)` — mencari data archon menggunakan `search(archon)`. ($O(n)$)

---

## 2. Package `queue`

### `queue.Queue`
Implementasi Circular Queue berbasis array `String[]` dengan kapasitas tetap.

- **Constructor:**
  - `public Queue(int capacity)` — membuat queue dengan kapasitas maksimum `capacity`.
- **Method:**

| Method | Deskripsi | Kompleksitas |
| :--- | :--- | :--- |
| `public boolean isEmpty()` | Mengembalikan `true` jika antrean kosong. | $O(1)$ |
| `public boolean isFull()` | Mengembalikan `true` jika antrean penuh. | $O(1)$ |
| `public void enqueue(String expression)` | Menambahkan string ke belakang antrean (jika belum penuh). | $O(1)$ |
| `public String dequeue()` | Mengambil dan menghapus elemen terdepan, atau `null` jika kosong. | $O(1)$ |
| `public String peek()` | Melihat elemen terdepan tanpa menghapusnya, atau `null` jika kosong. | $O(1)$ |
| `public int getSize()` | Mengembalikan jumlah elemen saat ini. | $O(1)$ |
| `public void display()` | Menampilkan seluruh isi antrean ke stdout. | $O(n)$ |

---

## 3. Package `stack`

### `stack.Node`
Node untuk Stack bertipe `char`.

- **Field:** `public char data`, `public Node next`
- **Constructor:** `public Node(char data)`

### `stack.Stack`
Implementasi Stack berbasis Singly Linked List untuk karakter (`char`).

- **Constructor:** `public Stack()`
- **Method:**

| Method | Deskripsi | Kompleksitas |
| :--- | :--- | :--- |
| `public boolean isEmpty()` | Mengembalikan `true` jika stack kosong. | $O(1)$ |
| `public void push(char data)` | Menambahkan karakter ke puncak stack. | $O(1)$ |
| `public char pop()` | Mengambil dan menghapus elemen teratas, atau `'\0'` jika kosong. | $O(1)$ |
| `public char peek()` | Melihat elemen teratas tanpa menghapusnya, atau `'\0'` jika kosong. | $O(1)$ |

### `stack.InfixToPostfix`
Utilitas konversi ekspresi aritmatika infix ke postfix.

- `public static int precedence(char op)` — mengembalikan tingkat prioritas operator (`+`/`-` = `1`, `*`/`/` = `2`, `^` = `3`, lainnya `0`). ($O(1)$)
- `public static String convert(String infix)` — mengonversi string infix ke postfix; melempar `IllegalArgumentException` jika kurung tidak berpasangan atau ada karakter tidak valid. ($O(n)$)

---

## 4. Package `sorting`

### `sorting.Node`
Node linked list bertipe `int`.

- **Field:** `public int data`, `public Node next`
- **Constructor:** `public Node(int data)`

### `sorting.LinkedList`
Linked list sederhana untuk menyimpan data `int` sebelum diurutkan.

- `public void add(int data)` — menambahkan integer di akhir list. ($O(1)$)
- `public Node getHead()` — mengembalikan node `head`. ($O(1)$)
- `public static void display(Node head)` — mencetak seluruh list mulai dari `head`. ($O(n)$)

### Kelas Algoritma Sorting
Seluruh kelas memiliki satu method statis `public static Node sort(Node head)` yang mengembalikan `head` baru dari list yang sudah terurut menaik:

| Class | Method | Kompleksitas Waktu (Rata-rata / Terburuk) | Kompleksitas Ruang |
| :--- | :--- | :--- | :--- |
| `sorting.Bubblesort` | `public static Node sort(Node head)` | $O(n^2)$ / $O(n^2)$ | $O(1)$ |
| `sorting.InsertionSort` | `public static Node sort(Node head)` | $O(n^2)$ / $O(n^2)$ | $O(1)$ |
| `sorting.SelectionSort` | `public static Node sort(Node head)` | $O(n^2)$ / $O(n^2)$ | $O(1)$ |
| `sorting.ShellSort` | `public static Node sort(Node head)` | $O(n \log n)$ / $O(n^2)$ | $O(1)$ |
| `sorting.MergeSort` | `public static Node sort(Node head)` | $O(n \log n)$ / $O(n \log n)$ | $O(\log n)$ |
| `sorting.QuickSort` | `public static Node sort(Node head)` | $O(n \log n)$ / $O(n^2)$ | $O(\log n)$ – $O(n)$ |

---

## 5. Package `tree`

### `tree.Node`
Node Binary / Expression Tree bertipe `char`.

- **Field:** `public char data`, `public Node left`, `public Node right`
- **Constructor:** `public Node(char data)`

### Traversal Tree
| Class | Method | Urutan Kunjungan | Kompleksitas |
| :--- | :--- | :--- | :--- |
| `tree.PreOrder` | `public static void tampilkan(Node root)` | Root → Left → Right | $O(n)$ |
| `tree.InOrder` | `public static void tampilkan(Node root)` | Left → Root → Right | $O(n)$ |
| `tree.PostOrder` | `public static void tampilkan(Node root)` | Left → Right → Root | $O(n)$ |

---

## 6. Package `graph`

### `graph.Edge`
Merepresentasikan sisi berbobot (jarak dalam km) menuju suatu simpul tujuan.

- **Constructor:** `public Edge(String tujuan, int jarakKm)`
- **Method:**
  - `public String getTujuan()` ($O(1)$)
  - `public int getJarakKm()` ($O(1)$)

### `graph.GraphPeta`
Weighted Undirected Graph berbasis Adjacency List (`Map<String, List<Edge>>`) dengan pencarian jalur terpendek Dijkstra.

| Method | Deskripsi | Kompleksitas |
| :--- | :--- | :--- |
| `public void tambahJalur(String asal, String tujuan, int jarakKm)` | Menambahkan jalur dua arah antara `asal` dan `tujuan`. | $O(1)$ |
| `public void cetakPeta()` | Menampilkan adjacency list seluruh simpul beserta bobotnya. | $O(V + E)$ |
| `public void cariRuteTerpendek(String mulai, String target)` | Mencari dan mencetak rute terpendek serta total jarak menggunakan algoritma Dijkstra (`PriorityQueue`). | $O((V + E) \log V)$ |
