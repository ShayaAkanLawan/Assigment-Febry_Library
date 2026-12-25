# Package `stack`

Implementasi Stack berbasis linked list untuk tipe `char` beserta konverter ekspresi aritmatika infix ke postfix.

## Public API

- `Node(char data)` — node dengan field `public char data` dan `public Node next`.
- `Stack`:
  - `boolean isEmpty()` — $O(1)$
  - `void push(char data)` — $O(1)$
  - `char pop()` — $O(1)$
  - `char peek()` — $O(1)$
- `InfixToPostfix`:
  - `static int precedence(char op)` — $O(1)$
  - `static String convert(String infix)` — $O(n)$

## Demo

```powershell
java -cp out demo.MainStack
```
