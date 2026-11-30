class BSTTraversal {

    // Node structure
    class Node {
        int data;
        Node left, right;

        Node(int value) {
            data = value;
            left = right = null;
        }
    }

    Node root;

    // Insert elements into BST
    Node insert(Node root, int value) {

        if (root == null) {
            return new Node(value);
        }

        if (value < root.data) {
            root.left = insert(root.left, value);
        }
        else if (value > root.data) {
            root.right = insert(root.right, value);
        }

        return root;
    }

    // Display BST structure
    void display(Node root, String space) {

        if (root == null) {
            return;
        }

        System.out.println(space + root.data);

        display(root.left, space + "   L-- ");
        display(root.right, space + "   R-- ");
    }

    // Inorder: Left, Root, Right
    void inorder(Node root) {

        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    // Preorder: Root, Left, Right
    void preorder(Node root) {

        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    // Postorder: Left, Right, Root
    void postorder(Node root) {

        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }

    // Main method
    public static void main(String[] args) {

        BSTTraversal bst = new BSTTraversal();

        // Given input elements
        int[] values = {50, 30, 70, 20, 40, 60, 80, 35, 45};

        // Construct BST
        for (int value : values) {
            bst.root = bst.insert(bst.root, value);
        }

        // Display BST structure
        System.out.println("Binary Search Tree Structure:");
        bst.display(bst.root, "");

        // Inorder traversal
        System.out.print("\nInorder Traversal: ");
        bst.inorder(bst.root);

        // Preorder traversal
        System.out.print("\nPreorder Traversal: ");
        bst.preorder(bst.root);

        // Postorder traversal
        System.out.print("\nPostorder Traversal: ");
        bst.postorder(bst.root);

        System.out.println();
    }
}