package bstreeInterface;
import Exceptions.*;

public class LinkedBST<E extends Comparable<E>> implements BinarySearchTree<E>{
		private class Node {

			E data;
	        Node left;
	        Node right;

	        public Node(E data) {
	            this(data, null, null);
	        }

	        public Node(E data, Node left, Node right) {
	            this.data = data;
	            this.left = left;
	            this.right = right;
	        }
	    }

	    private Node root;

	    public LinkedBST() {
	        root = null;
	    }

	    @Override
	    public void insert(E data) throws ItemDuplicated {
	        root = insert(root, data);
	    }

	    private Node insert(Node node, E data) throws ItemDuplicated {

	        if (node == null) {
	            return new Node(data);
	        }

	        int compare = data.compareTo(node.data);

	        if (compare < 0) {
	            node.left = insert(node.left, data);

	        } else if (compare > 0) {
	            node.right = insert(node.right, data);

	        } else {
	            throw new ItemDuplicated("Elemento duplicado");
	        }

	        return node;
	    }

	    // SEARCH
	    @Override
	    public E search(E data) throws ItemNoFound {

	        Node result = search(root, data);

	        if (result == null) {
	            throw new ItemNoFound("Elemento no encontrado");
	        }

	        return result.data;
	    }

	    private Node search(Node node, E data) {

	        if (node == null) {
	            return null;
	        }

	        int compare = data.compareTo(node.data);

	        if (compare == 0) {
	            return node;
	        }

	        if (compare < 0) {
	            return search(node.left, data);
	        }

	        return search(node.right, data);
	    }

	    // DELETE
	    @Override
	    public void delete(E data) throws ExceptionIsEmpty {

	        if (isEmpty()) {
	            throw new ExceptionIsEmpty("El árbol está vacío");
	        }

	        root = delete(root, data);
	    }

	    private Node delete(Node node, E data) {

	        if (node == null) {
	            return null;
	        }

	        int compare = data.compareTo(node.data);

	        if (compare < 0) {
	            node.left = delete(node.left, data);

	        } else if (compare > 0) {
	            node.right = delete(node.right, data);

	        } else {

	            // Nodo hoja
	            if (node.left == null && node.right == null) {
	                return null;
	            }

	            // Un hijo
	            if (node.left == null) {
	                return node.right;
	            }

	            if (node.right == null) {
	                return node.left;
	            }

	            // Dos hijos
	            Node successor = min(node.right);

	            node.data = successor.data;

	            node.right = delete(node.right, successor.data);
	        }

	        return node;
	    }

	    private Node min(Node node) {

	        while (node.left != null) {
	            node = node.left;
	        }

	        return node;
	    }
	    
	 // MÉTODO PÚBLICO
	    public void inOrden() {
	        inOrden(root);
	    }

	    // INORDEN
	    private void inOrden(Node node) {

	        if (node != null) {

	            inOrden(node.left);

	            System.out.print(node.data + " ");

	            inOrden(node.right);
	        }
	    }
	    
	 // MOSTRAR ÁRBOL
	    public void printTree() {
	        printTree(root, 0);
	    }

	    private void printTree(Node node, int level) {

	        if (node != null) {

	            printTree(node.right, level + 1);

	            for (int i = 0; i < level; i++) {
	                System.out.print("    ");
	            }

	            System.out.println(node.data);

	            printTree(node.left, level + 1);
	        }
	    }
	    
	 // PREORDEN
	    public void preOrden() {
	        preOrden(root);
	    }

	    private void preOrden(Node node) {

	        if (node != null) {

	            System.out.print(node.data + " ");

	            preOrden(node.left);

	            preOrden(node.right);
	        }
	    }
	    
	 // POSTORDEN
	    public void postOrden() {
	        postOrden(root);
	    }

	    private void postOrden(Node node) {

	        if (node != null) {

	            postOrden(node.left);

	            postOrden(node.right);

	            System.out.print(node.data + " ");
	        }
	    }
	    
	 // FIND MIN
	 public E findMin() throws ItemNoFound {

	     if (isEmpty()) {
	         throw new ItemNoFound("El árbol está vacío");
	     }

	     return findMinNode(root);
	 }

	 private E findMinNode(Node node) throws ItemNoFound {

	     if (node == null) {
	         throw new ItemNoFound("No se encontró el mínimo");
	     }

	     Node current = node;

	     while (current.left != null) {
	         current = current.left;
	     }

	     // usando search()
	     return search(current.data);
	 }

	 // FIND MAX
	 public E findMax() throws ItemNoFound {

	     if (isEmpty()) {
	         throw new ItemNoFound("El árbol está vacío");
	     }

	     return findMaxNode(root);
	 }

	 private E findMaxNode(Node node) throws ItemNoFound {

	     if (node == null) {
	         throw new ItemNoFound("No se encontró el máximo");
	     }

	     Node current = node;

	     while (current.right != null) {
	         current = current.right;
	     }

	     // usando search()
	     return search(current.data);
	 }

	    // EMPTY
	    @Override
	    public boolean isEmpty() {
	        return root == null;
	    }

	    // TOSTRING
	    @Override
	    public String toString() {

	        StringBuilder sb = new StringBuilder();

	        toString(root, sb);

	        return sb.toString();
	    }

	    private void toString(Node node, StringBuilder sb) {

	        if (node != null) {

	            toString(node.left, sb);

	            sb.append(node.data).append(" ");

	            toString(node.right, sb);
	        }
	    }
}
