class BSTSearch {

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

    // Insert operation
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

    // Search operation
    boolean search(Node root, int key) {

        if (root == null) {
            return false;
        }

        if (root.data == key) {
            return true;
        }

        if (key < root.data) {
            return search(root.left, key);
        } 
        else {
            return search(root.right, key);
        }
    }

    public static void main(String[] args) {

        BSTSearch bst = new BSTSearch();

        // Insert elements
        int[] values = {50, 30, 70, 20, 40, 60, 80};

        for (int value : values) {
            bst.root = bst.insert(bst.root, value);
        }

        // Search element
        int key = 40;

        if (bst.search(bst.root, key)) {
            System.out.println(key + " is found in BST.");
        } 
        else {
            System.out.println(key + " is not found in BST.");
        }

        // Search another element
        key = 90;

        if (bst.search(bst.root, key)) {
            System.out.println(key + " is found in BST.");
        } 
        else {
            System.out.println(key + " is not found in BST.");
        }
    }
}