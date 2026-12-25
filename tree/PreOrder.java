package tree;

public class PreOrder {

    public static void tampilkan(Node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            tampilkan(root.left);
            tampilkan(root.right);
        }
    }
}
