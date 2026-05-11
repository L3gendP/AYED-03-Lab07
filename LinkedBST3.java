
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class LinkedBST3 {

    private BSTNode root;

    public LinkedBST3() { root = null; }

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

    public int height() {
        if (isEmpty()) return -1;
        Queue<BSTNode> q = new LinkedList<>();
        q.add(root);
        int h = -1;
        while (!q.isEmpty()) {
            int sz = q.size(); h++;
            for (int i = 0; i < sz; i++) {
                BSTNode n = q.poll();
                if (n.left  != null) q.add(n.left);
                if (n.right != null) q.add(n.right);
            }
        }
        return h;
    }

    public int countLeaves() {
        if (isEmpty()) return 0;
        int count = 0;
        Stack<BSTNode> stack = new Stack<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            BSTNode n = stack.pop();
            if (n.left == null && n.right == null) count++;
            if (n.right != null) stack.push(n.right);
            if (n.left  != null) stack.push(n.left);
        }
        return count;
    }

    public int areaBST() {
        if (isEmpty()) return 0;
        return countLeaves() * height();
    }

    public void drawBST() {
        if (isEmpty()) { System.out.println("BST vacío"); return; }

        System.out.println("=".repeat(50));
        System.out.println("  Árbol BST (representación por niveles)");
        System.out.println("=".repeat(50));

        Queue<BSTNode> queue  = new LinkedList<>();
        Queue<Integer> levels = new LinkedList<>();
        queue.add(root);
        levels.add(0);
        int currentLevel = -1;

        while (!queue.isEmpty()) {
            BSTNode node = queue.poll();
            int     lv   = levels.poll();

            if (lv != currentLevel) {
                currentLevel = lv;
                System.out.println("\n  Nivel " + lv + ":");
            }
            String indent = "    ".repeat(lv);
            String left   = (node.left  != null) ? node.left.toString()  : "null";
            String right  = (node.right != null) ? node.right.toString() : "null";
            System.out.printf("%s  %s  (izq: %s, der: %s)%n",
                              indent, node.toString(), left, right);

            if (node.left  != null) { queue.add(node.left);  levels.add(lv + 1); }
            if (node.right != null) { queue.add(node.right); levels.add(lv + 1); }
        }
        System.out.println("=".repeat(50));
    }

    public static void main(String[] args) {
        LinkedBST3 bst1 = new LinkedBST3();
        for (int v : new int[]{15, 8, 22, 5, 12, 18, 30}) bst1.insert(v);

        System.out.println("Hojas:  " + bst1.countLeaves()); // 4
        System.out.println("Altura: " + bst1.height());       // 2
        System.out.println("Área:   " + bst1.areaBST());      // 8
        bst1.drawBST();

        LinkedBST3 bst2 = new LinkedBST3();
        for (int v : new int[]{10, 5, 20, 3, 7}) bst2.insert(v);
        LinkedBST3 bst3 = new LinkedBST3();
        for (int v : new int[]{50, 25, 75, 10, 40}) bst3.insert(v);

        System.out.println("\nÁrea bst2: " + bst2.areaBST()); // 6
        System.out.println("Área bst3: " + bst3.areaBST());   // 6
        System.out.println("sameArea(bst2, bst3): " + Prueba.sameArea(bst2, bst3)); // true
        System.out.println("sameArea(bst1, bst2): " + Prueba.sameArea(bst1, bst2)); // false
    }
}

class Prueba {
    public static boolean sameArea(LinkedBST3 a, LinkedBST3 b) {
        return a.areaBST() == b.areaBST();
    }
}