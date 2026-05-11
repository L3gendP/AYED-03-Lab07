package bstreeInterface;

import Exceptions.*;

public class PruebaMinMax {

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
            System.out.println("Árbol en inOrden:");
            tree.inOrden();

            System.out.println("\n");

            System.out.println("Mínimo del árbol: " + tree.findMin());

            System.out.println("Máximo del árbol: " + tree.findMax());

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}