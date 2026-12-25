package demo;

import tree.InOrder;
import tree.Node;
import tree.PostOrder;
import tree.PreOrder;

public class MainTree {
    public static void main(String[] args) {
        Node root = new Node('*');
        root.left = new Node('+');
        root.right = new Node('-');
        root.left.left = new Node('A');
        root.left.right = new Node('B');
        root.right.left = new Node('C');
        root.right.right = new Node('D');

        System.out.print("Pre-order  : ");
        PreOrder.tampilkan(root);

        System.out.print("\nIn-order   : ");
        InOrder.tampilkan(root);

        System.out.print("\nPost-order : ");
        PostOrder.tampilkan(root);
        System.out.println();
    }
}
