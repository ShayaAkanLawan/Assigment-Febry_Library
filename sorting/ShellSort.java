package sorting;

public class ShellSort {

    private static Node getNodeAt(Node head, int index) {

        Node current = head;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current;
    }

    private static void swap(Node a, Node b) {

        int temp = a.data;
        a.data = b.data;
        b.data = temp;
    }

    public static Node sort(Node head) {

        int n = 0;
        Node current = head;

        while (current != null) {
            n++;
            current = current.next;
        }

        for (int gap = n / 2; gap > 0; gap /= 2) {

            for (int i = gap; i < n; i++) {

                int j = i;

                while (j >= gap) {

                    Node a = getNodeAt(head, j - gap);
                    Node b = getNodeAt(head, j);

                    if (a.data > b.data) {

                        swap(a, b);
                        j -= gap;

                    } else {
                        break;
                    }
                }
            }
        }

        return head;
    }
}
