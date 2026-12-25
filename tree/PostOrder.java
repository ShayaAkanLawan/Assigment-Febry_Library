package tree;

public class PostOrder {

    public static void tampilkan(Node root) {
        if (root != null) {
            tampilkan(root.left);
            tampilkan(root.right);
            System.out.print(root.data + " ");
        }
    }
}
