class BinarySearchTree {

    // Node structure
    class Node {
        int key;
        Node left, right;

        Node(int value) {
            key = value;
            left = right = null;
        }
    }

    Node root;

    // Insertion operation
    Node insert(Node root, int key) {

        if (root == null) {
            return new Node(key);
        }

        if (key < root.key) {
            root.left = insert(root.left, key);
        } 
        else if (key > root.key) {
            root.right = insert(root.right, key);
        }

        return root;
    }

    // Searching operation
    boolean search(Node root, int key) {

        if (root == null) {
            return false;
        }

        if (root.key == key) {
            return true;
        }

        if (key < root.key) {
            return search(root.left, key);
        }

        return search(root.right, key);
    }

    // Find minimum value node
    Node findMin(Node root) {

        while (root.left != null) {
            root = root.left;
        }

        return root;
    }

    // Deletion operation
    Node delete(Node root, int key) {

        if (root == null) {
            return null;
        }

        if (key < root.key) {
            root.left = delete(root.left, key);
        } 
        else if (key > root.key) {
            root.right = delete(root.right, key);
        } 
        else {

            // Case 1: Leaf node
            if (root.left == null && root.right == null) {
                return null;
            }

            // Case 2: Node with one child
            if (root.left == null) {
                return root.right;
            }

            if (root.right == null) {
                return root.left;
            }

            // Case 3: Node with two children
            Node successor = findMin(root.right);

            root.key = successor.key;

            root.right = delete(root.right, successor.key);
        }

        return root;
    }

    // Inorder traversal
    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.key + " ");
            inorder(root.right);
        }
    }

    // Preorder traversal
    void preorder(Node root) {
        if (root != null) {
            System.out.print(root.key + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    // Postorder traversal
    void postorder(Node root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.key + " ");
        }
    }

    // Main method
    public static void main(String[] args) {

        BinarySearchTree bst = new BinarySearchTree();

        // Insert elements
        int[] values = {50, 30, 70, 20, 40, 60, 80};

        for (int value : values) {
            bst.root = bst.insert(bst.root, value);
        }

        System.out.println("Binary Search Tree Operations");

        // Display traversals
        System.out.print("\nInorder Traversal: ");
        bst.inorder(bst.root);

        System.out.print("\nPreorder Traversal: ");
        bst.preorder(bst.root);

        System.out.print("\nPostorder Traversal: ");
        bst.postorder(bst.root);

        // Search operation
        int searchKey = 40;

        System.out.println("\n\nSearching for " + searchKey + ":");

        if (bst.search(bst.root, searchKey)) {
            System.out.println(searchKey + " is found.");
        } else {
            System.out.println(searchKey + " is not found.");
        }

        // Delete operation
        int deleteKey = 30;

        System.out.println("\nDeleting element: " + deleteKey);

        bst.root = bst.delete(bst.root, deleteKey);

        // Display tree after deletion
        System.out.print("Inorder after deletion: ");
        bst.inorder(bst.root);

        System.out.println();
    }
}