package tree;

public class InOrder {

    public static void tampilkan(Node root) {
        if (root != null) {
            tampilkan(root.left);
            System.out.print(root.data + " ");
            tampilkan(root.right);
        }
    }
}
