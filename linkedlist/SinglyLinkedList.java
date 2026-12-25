package linkedlist;

import java.util.Objects;

public class SinglyLinkedList extends LinkedList {
    @Override
    public boolean isEmpty() {
        return head == null;
    }

    @Override
    public void append(Object data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }

    @Override
    public void prepend(Object data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        if (tail == null) {
            tail = newNode;
        }
    }

    public void insertAt(int index, Object data) {
        if (index == 0) {
            prepend(data);
            return;
        }

        Node newNode = new Node(data);
        Node current = head;

        for (int i = 0; i < (index - 1); i++) {
            if (current == null) {
                return;
            }
            current = current.next;
        }

        if (current == null) {
            return;
        }

        Node after = current.next;
        current.next = newNode;
        newNode.next = after;
        if (after == null) {
            tail = newNode;
        }
    }

    @Override
    public void removeTail() {
        if (head == null) {
            return;
        }
        if (head.next == null) {
            head = null;
            tail = null;
            return;
        }

        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }

        current.next = null;
        tail = current;
    }

    @Override
    public void removeHead() {
        if (head == null) {
            return;
        }
        head = head.next;
        if (head == null) {
            tail = null;
        }
    }

    public Object search(Object data) {
        Node temp = head;

        while (temp != null) {
            if (Objects.equals(temp.data, data)) {
                return temp.data;
            }
            temp = temp.next;
        }

        System.out.println("Data tidak ditemukan.");
        return null;
    }

    @Override
    public void display() {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}
