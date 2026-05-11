import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

public class InventoryBST {

    static class ProductNode {
        int    code;
        String name;
        ProductNode left, right;

        ProductNode(int code, String name) {
            this.code = code;
            this.name = name;
        }

        @Override
        public String toString() {
            return "Producto(" + code + ", '" + name + "')";
        }
    }

    private ProductNode root;

    public InventoryBST() { root = null; }

    public boolean isEmpty() { return root == null; }

    public void insert(int code, String name) {
        ProductNode node = new ProductNode(code, name);
        if (root == null) { root = node; return; }
        ProductNode cur = root;
        while (true) {
            if (code < cur.code) {
                if (cur.left  == null) { cur.left  = node; break; }
                cur = cur.left;
            } else if (code > cur.code) {
                if (cur.right == null) { cur.right = node; break; }
                cur = cur.right;
            } else {
                cur.name = name; break; 
            }
        }
    }

    public List<ProductNode> searchRange(int minCode, int maxCode) {
        List<ProductNode> result = new ArrayList<>();
        if (isEmpty()) return result;

        Stack<ProductNode> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            ProductNode node = stack.pop();

            if (node.code >= minCode && node.code <= maxCode)
                result.add(node);

            if (node.left  != null && node.code > minCode)
                stack.push(node.left);

            if (node.right != null && node.code < maxCode)
                stack.push(node.right);
        }

        result.sort((a, b) -> Integer.compare(a.code, b.code));
        return result;
    }

    public int countLeaves() {
        if (isEmpty()) return 0;
        int count = 0;
        Stack<ProductNode> stack = new Stack<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            ProductNode node = stack.pop();
            if (node.left == null && node.right == null) count++;
            if (node.right != null) stack.push(node.right);
            if (node.left  != null) stack.push(node.left);
        }
        return count;
    }

    public void printDescending() {
        if (isEmpty()) { System.out.println("Inventario vacío"); return; }

        System.out.println("\n  Productos en orden descendente:");
        System.out.println("  " + "-".repeat(45));

        Stack<ProductNode> stack = new Stack<>();
        ProductNode cur = root;

        while (cur != null || !stack.isEmpty()) {
            while (cur != null) { stack.push(cur); cur = cur.right; }
            cur = stack.pop();
            System.out.printf("  Código: %5d  |  %s%n", cur.code, cur.name);
            cur = cur.left;
        }
        System.out.println("  " + "-".repeat(45));
    }

    public static void main(String[] args) {
        InventoryBST inv = new InventoryBST();

        // a) Insertar productos
        Object[][] productos = {
            {100, "Laptop HP"},      {50, "Mouse inalámbrico"},
            {200, "Monitor 4K"},     {25, "Teclado mecánico"},
            {75,  "Auriculares BT"}, {150, "Webcam HD"},
            {300, "Impresora láser"},{10, "Cable USB-C"},
            {40,  "Hub USB"},        {250, "SSD 1TB"}
        };
        for (Object[] p : productos)
            inv.insert((int) p[0], (String) p[1]);

        System.out.println("=== a) Inserción completada (10 productos) ===");

        // b) searchRange
        System.out.println("\n=== b) searchRange(40, 160) ===");
        for (InventoryBST.ProductNode p : inv.searchRange(40, 160))
            System.out.println("  " + p);

        System.out.println("\n=== b) searchRange(200, 300) ===");
        for (InventoryBST.ProductNode p : inv.searchRange(200, 300))
            System.out.println("  " + p);

        // c) countLeaves
        System.out.println("\n=== c) countLeaves() ===");
        System.out.println("  Nodos hoja: " + inv.countLeaves());

        // d) printDescending
        System.out.println("\n=== d) printDescending() ===");
        inv.printDescending();
    }
}