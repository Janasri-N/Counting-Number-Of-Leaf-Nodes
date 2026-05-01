import java.util.*;

class Node {
    int data;
    Node left, right;

    Node(int value) {
        data = value;
        left = right = null;
    }
}

public class CountLeaves {

    // Function to count leaves (Divide and Conquer)
    public static int countLeaves(Node root) {
        if (root == null) {
            return 0;
        }

        if (root.left == null && root.right == null) {
            return 1;
        }

        return countLeaves(root.left) + countLeaves(root.right);
    }

    // Function to build tree from user input (level order)
    public static Node buildTree(Scanner sc) {
        System.out.println("Enter root value (-1 for no node): ");
        int val = sc.nextInt();

        if (val == -1) return null;

        Node root = new Node(val);
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) { 
            Node current = queue.poll();

            System.out.println("Enter left child of " + current.data + " (-1 for no node): ");
            int leftVal = sc.nextInt();
            if (leftVal != -1) {
                current.left = new Node(leftVal);
                queue.add(current.left);
            }

            System.out.println("Enter right child of " + current.data + " (-1 for no node): ");
            int rightVal = sc.nextInt();
            if (rightVal != -1) {
                current.right = new Node(rightVal);
                queue.add(current.right);
            }
        }

        return root;
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Binary Tree Leaf Counter ===");

        Node root = buildTree(sc);

        int leafCount = countLeaves(root);

        System.out.println("Number of leaf nodes: " + leafCount);

        sc.close();
    }
}