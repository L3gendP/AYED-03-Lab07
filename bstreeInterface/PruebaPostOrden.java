package bstreeInterface;

import Exceptions.ItemDuplicated;

public class PruebaPostOrden {

    public static void main(String[] args) {

        LinkedBST<Integer> tree = new LinkedBST<>();

        try {

            tree.insert(50);
            tree.insert(30);
            tree.insert(70);
            tree.insert(20);
            tree.insert(40);
            tree.insert(60);
            tree.insert(80);

            System.out.println("ÁRBOL BST:");
            tree.printTree();

            System.out.println("\nRECORRIDO POSTORDER:");
            tree.postOrden();

        } catch (ItemDuplicated e) {

            System.out.println(e.getMessage());
        }
    }
}
