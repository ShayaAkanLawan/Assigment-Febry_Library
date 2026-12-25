package sorting;

public class MergeSort {

    private static Node getMiddle(Node head) {

        Node slow = head;
        Node fast = head.next;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    private static Node merge(Node a, Node b) {

        Node dummy = new Node(0);
        Node current = dummy;

        while (a != null && b != null) {

            if (a.data <= b.data) {

                current.next = a;
                a = a.next;

            } else {

                current.next = b;
                b = b.next;
            }

            current = current.next;
        }

        if (a != null) {
            current.next = a;
        } else {
            current.next = b;
        }

        return dummy.next;
    }

    public static Node sort(Node head) {

        if (head == null || head.next == null) {
            return head;
        }

        Node middle = getMiddle(head);
        Node nextMiddle = middle.next;

        middle.next = null;

        Node left = sort(head);
        Node right = sort(nextMiddle);

        return merge(left, right);
    }
}
