package sorting;

public class QuickSort {

    private static class Part {

        Node head;
        Node tail;

        void add(Node node) {

            node.next = null;

            if (head == null) {
                head = node;
                tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
        }
    }

    private static Node concatenate(Node a, Node b, Node c) {

        Node result = null;
        Node last = null;

        Node[] lists = {a, b, c};

        for (Node list : lists) {

            if (list == null) {
                continue;
            }

            if (result == null) {
                result = list;
            } else {
                last.next = list;
            }

            last = list;

            while (last.next != null) {
                last = last.next;
            }
        }

        return result;
    }

    public static Node sort(Node head) {

        if (head == null || head.next == null) {
            return head;
        }

        int pivot = head.data;

        Part smaller = new Part();
        Part equal = new Part();
        Part greater = new Part();

        Node current = head;

        while (current != null) {

            Node nextNode = current.next;
            current.next = null;

            if (current.data < pivot) {
                smaller.add(current);

            } else if (current.data == pivot) {
                equal.add(current);

            } else {
                greater.add(current);
            }

            current = nextNode;
        }

        smaller.head = sort(smaller.head);
        greater.head = sort(greater.head);

        return concatenate(
            smaller.head,
            equal.head,
            greater.head
        );
    }
}
