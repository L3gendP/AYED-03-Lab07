import java.util.Stack;

public class LinkedBST4 {

    private BSTNode root;

    public LinkedBST4() { root = null; }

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

    public void parenthesize() {
        if (isEmpty()) { System.out.println("BST vacío"); return; }

        Stack<Object[]> stack = new Stack<>();
        stack.push(new Object[]{"N", root, 0});
        StringBuilder sb = new StringBuilder();

        while (!stack.isEmpty()) {
            Object[] item = stack.pop();
            String   type   = (String)  item[0];
            int      indent = (Integer) item[2];
            String   pad    = "  ".repeat(indent);

            if ("C".equals(type)) {
                sb.append(pad).append(")").append("\n");
            } else {
                BSTNode node = (BSTNode) item[1];
                boolean hasChildren = node.left != null || node.right != null;

                if (hasChildren) {
                    sb.append(pad).append(node).append(" (").append("\n");
                    stack.push(new Object[]{"C", null, indent});
                    if (node.right != null)
                        stack.push(new Object[]{"N", node.right, indent + 1});
                    if (node.left != null)
                        stack.push(new Object[]{"N", node.left,  indent + 1});
                } else {
                    sb.append(pad).append(node).append("\n");
                }
            }
        }
        System.out.print(sb);
    }

    public boolean isValidBST() {
        if (isEmpty()) return true;

        Stack<Object[]> stack = new Stack<>();
        stack.push(new Object[]{root, Integer.MIN_VALUE, Integer.MAX_VALUE});

        while (!stack.isEmpty()) {
            Object[] item = stack.pop();
            BSTNode  node = (BSTNode) item[0];
            int      min  = (Integer) item[1];
            int      max  = (Integer) item[2];

            if (node.data <= min || node.data >= max)
                return false;

            if (node.left  != null)
                stack.push(new Object[]{node.left,  min, node.data});

            if (node.right != null)
                stack.push(new Object[]{node.right, node.data, max});
        }
        return true;
    }

    public static void main(String[] args) {
        LinkedBST4 bst = new LinkedBST4();
        for (int v : new int[]{15, 8, 22, 5, 12, 18, 30}) bst.insert(v);

        System.out.println("=== parenthesize() ===");
        bst.parenthesize();

        System.out.println("=== isValidBST() ===");
        System.out.println("BST válido: " + bst.isValidBST()); // true

        LinkedBST4 inv = new LinkedBST4();
        for (int v : new int[]{15, 8, 22, 5, 12, 18, 30}) inv.insert(v);
        inv.root.left.right.data = 99; 
        System.out.println("BST inválido: " + inv.isValidBST()); // false
    }
}