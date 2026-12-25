package demo;

import queue.Queue;

public class MainQueue {
    public static void main(String[] args) {
        Queue queue = new Queue(3);

        queue.enqueue("(A+B)*C");
        queue.enqueue("A+B*C");
        queue.enqueue("X^Y-Z");
        queue.enqueue("Overflow");

        queue.display();
        System.out.println("\nPeek: " + queue.peek());
        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Ukuran tersisa: " + queue.getSize());
    }
}
