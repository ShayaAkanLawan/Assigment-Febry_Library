package linkedlist;

public abstract class LinkedList {
    protected Node head;
    protected Node tail;
    protected int total;

    public abstract boolean isEmpty();
    public abstract void append(Object data);
    public abstract void prepend(Object data);
    public abstract void removeTail();
    public abstract void removeHead();
    public abstract void display();
}
