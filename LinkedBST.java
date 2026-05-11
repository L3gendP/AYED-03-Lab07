import java.util.Stack;
import java.util.LinkedList;
import java.util.Queue;

class ExceptionIsEmpty extends RuntimeException {
    public ExceptionIsEmpty(String msg) { super(msg); }
}

class BSTNode {
    public int     data;
    public BSTNode left;
    public BSTNode right;

    public BSTNode(int data) {
        this.data  = data;
        this.left  = null;
        this.right = null;
    }

    @Override
    public String toString() { return String.valueOf(data); }
}

public class LinkedBST {

    private BSTNode root;

    public LinkedBST() { root = null; }

    public boolean isEmpty() { return root == null; }

    public void insert(int value) {
        BSTNode node = new BSTNode(value);
        if (root == null) { root = node; return; }
        BSTNode cur = root;
        while (true) {
            if (value < cur.data) {
                if (cur.left  == null) { cur.left  = node; break; }
                cur = cur.left;
            } else {
                if (cur.right == null) { cur.right = node; break; }
                cur = cur.right;
            }
        }
    }

    public void destroyNodes() {
        if (isEmpty())
            throw new ExceptionIsEmpty("El árbol ya está vacío");

        Stack<BSTNode> s1 = new Stack<>(), s2 = new Stack<>();
        s1.push(root);
        while (!s1.isEmpty()) {
            BSTNode node = s1.pop();
            s2.push(node);
            if (node.left  != null) s1.push(node.left);
            if (node.right != null) s1.push(node.right);
        }
        while (!s2.isEmpty()) {
            BSTNode node = s2.pop();
            node.left = null;
            node.right = null;
        }
        root = null;
    }

    public int countAllNodes() {
        if (isEmpty()) return 0;
        int count = 0;
        Stack<BSTNode> stack = new Stack<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            BSTNode node = stack.pop();
            count++;
            if (node.right != null) stack.push(node.right);
            if (node.left  != null) stack.push(node.left);
        }
        return count;
    }

    public int countNodes() {
        if (isEmpty()) return 0;
        int count = 0;
        Stack<BSTNode> stack = new Stack<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            BSTNode node = stack.pop();
            if (node.left != null || node.right != null) count++;
            if (node.right != null) stack.push(node.right);
            if (node.left  != null) stack.push(node.left);
        }
        return count;
    }

    public int height(int x) {
        BSTNode cur = root, target = null;
        while (cur != null) {
            if (x == cur.data) { target = cur; break; }
            cur = (x < cur.data) ? cur.left : cur.right;
        }
        if (target == null) return -1;

        Queue<BSTNode> queue = new LinkedList<>();
        queue.add(target);
        int h = -1;
        while (!queue.isEmpty()) {
            int size = queue.size();
            h++;
            for (int i = 0; i < size; i++) {
                BSTNode node = queue.poll();
                if (node.left  != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
            }
        }
        return h;
    }

    public int amplitude(int nivel) {
        if (isEmpty()) return 0;
        Queue<BSTNode> queue = new LinkedList<>();
        queue.add(root);
        int currentLevel = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            if (currentLevel == nivel) return size;
            for (int i = 0; i < size; i++) {
                BSTNode node = queue.poll();
                if (node.left  != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
            }
            currentLevel++;
        }
        return 0;
    }

    public static void main(String[] args) {
        LinkedBST bst = new LinkedBST();
        for (int v : new int[]{15, 8, 22, 5, 12, 18, 30}) bst.insert(v);

        System.out.println("=== Ejercicio 02 ===");
        System.out.println("countAllNodes(): " + bst.countAllNodes());
        System.out.println("countNodes():    " + bst.countNodes());
        System.out.println("height(15):  " + bst.height(15));
        System.out.println("height(8):   " + bst.height(8));
        System.out.println("height(5):   " + bst.height(5));
        System.out.println("height(99):  " + bst.height(99));
        System.out.println("amplitude(0): " + bst.amplitude(0));
        System.out.println("amplitude(1): " + bst.amplitude(1));
        System.out.println("amplitude(2): " + bst.amplitude(2));

        bst.destroyNodes();
        System.out.println("Tras destroyNodes → isEmpty: " + bst.isEmpty());

        try {
            bst.destroyNodes();
        } catch (ExceptionIsEmpty e) {
            System.out.println("Capturada: " + e.getMessage());
        }
    }
}