package sorting;

public class InsertionSort {

    public static Node sort(Node head) {

        Node sorted = null;
        Node current = head;

        while (current != null) {

            Node nextNode = current.next;

            if (sorted == null || sorted.data >= current.data) {

                current.next = sorted;
                sorted = current;

            } else {

                Node temp = sorted;

                while (temp.next != null &&
                       temp.next.data < current.data) {

                    temp = temp.next;
                }

                current.next = temp.next;
                temp.next = current;
            }

            current = nextNode;
        }

        return sorted;
    }
}
