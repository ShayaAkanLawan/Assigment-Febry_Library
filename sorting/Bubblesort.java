package sorting;

public class Bubblesort {

    public static Node sort(Node head) {

        if (head == null) {
            return head;
        }

        boolean swapped;

        do {
            swapped = false;
            Node current = head;

            while (current.next != null) {

                if (current.data > current.next.data) {

                    int temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;

                    swapped = true;
                }

                current = current.next;
            }

        } while (swapped);

        return head;
    }
}
