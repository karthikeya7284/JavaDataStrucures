import LinkedList.Node;

class Node {

    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}

public class Main {

    // Count Total Nodes
    static int countNodes(Node root) {

        if (root == null)
            return 0;

        return 1 +
                countNodes(root.left) +
                countNodes(root.right);
    }

    // Sum of All Nodes
    static int sum(Node root) {

        if (root == null)
            return 0;

        return root.data +
                sum(root.left) +
                sum(root.right);
    }

    // Height of Tree
    static int height(Node root) {

        if (root == null)
            return 0;

        return 1 +
                Math.max(
                        height(root.left),
                        height(root.right)
                );
    }

    // Count Leaf Nodes
    static int countLeaf(Node root) {

        if (root == null)
            return 0;

        if (root.left == null &&
                root.right == null)
            return 1;

        return countLeaf(root.left) +
                countLeaf(root.right);
    }

    // Maximum Value in Tree
    static int maxValue(Node root) {

        if (root == null)
            return Integer.MIN_VALUE;

        return Math.max(
                root.data,
                Math.max(
                        maxValue(root.left),
                        maxValue(root.right)
                )
        );
    }

    // Search Element
    static boolean search(Node root, int target) {

        if (root == null)
            return false;

        if (root.data == target)
            return true;

        return search(root.left, target) ||
                search(root.right, target);
    }

    // Preorder Traversal
    static void preorder(Node root) {

        if (root == null)
            return;

        System.out.print(root.data + " ");

        preorder(root.left);
        preorder(root.right);
    }

    // Inorder Traversal
    static void inorder(Node root) {

        if (root == null)
            return;

        inorder(root.left);

        System.out.print(root.data + " ");

        inorder(root.right);
    }

    // Postorder Traversal
    static void postorder(Node root) {

        if (root == null)
            return;

        postorder(root.left);
        postorder(root.right);

        System.out.print(root.data + " ");
    }

    public static void main(String[] args) {

        /*
                    10
                  /    \
                20      30
               /  \    /  \
             40   50  60  70
        */

        Node root = new Node(10);

        root.left = new Node(20);
        root.right = new Node(30);

        root.left.left = new Node(40);
        root.left.right = new Node(50);

        root.right.left = new Node(60);
        root.right.right = new Node(70);

        System.out.println("Count Nodes = " + countNodes(root));

        System.out.println("Sum = " + sum(root));

        System.out.println("Height = " + height(root));

        System.out.println("Leaf Nodes = " + countLeaf(root));

        System.out.println("Maximum Value = " + maxValue(root));

        System.out.println("Search 50 = " + search(root, 50));

        System.out.println("Search 100 = " + search(root, 100));

        System.out.print("Preorder: ");
        preorder(root);
        System.out.println();

        System.out.print("Inorder: ");
        inorder(root);
        System.out.println();

        System.out.print("Postorder: ");
        postorder(root);
        System.out.println();
    }
}