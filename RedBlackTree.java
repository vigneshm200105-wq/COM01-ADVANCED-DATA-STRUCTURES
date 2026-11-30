public class RedBlackTree {

    // Node colors
    static final boolean RED = true;
    static final boolean BLACK = false;

    // Node structure
    class Node {
        int key;
        boolean color;
        Node left, right, parent;

        Node(int key) {
            this.key = key;
            this.color = RED;
            this.left = NIL;
            this.right = NIL;
            this.parent = NIL;
        }
    }

    // Special NIL node (always BLACK)
    final Node NIL = new Node(0);
    Node root;

    // Constructor
    RedBlackTree() {
        NIL.color = BLACK;
        NIL.left = NIL;
        NIL.right = NIL;
        NIL.parent = NIL;
        root = NIL;
    }

    // LEFT ROTATION
    void leftRotate(Node x) {
        Node y = x.right;

        x.right = y.left;

        if (y.left != NIL) {
            y.left.parent = x;
        }

        y.parent = x.parent;

        if (x.parent == NIL) {
            root = y;
        } 
        else if (x == x.parent.left) {
            x.parent.left = y;
        } 
        else {
            x.parent.right = y;
        }

        y.left = x;
        x.parent = y;
    }

    // RIGHT ROTATION
    void rightRotate(Node y) {
        Node x = y.left;

        y.left = x.right;

        if (x.right != NIL) {
            x.right.parent = y;
        }

        x.parent = y.parent;

        if (y.parent == NIL) {
            root = x;
        } 
        else if (y == y.parent.right) {
            y.parent.right = x;
        } 
        else {
            y.parent.left = x;
        }

        x.right = y;
        y.parent = x;
    }

    // INSERTION
    void insert(int key) {

        Node z = new Node(key);
        Node y = NIL;
        Node x = root;

        // BST insertion
        while (x != NIL) {
            y = x;

            if (z.key < x.key) {
                x = x.left;
            } 
            else if (z.key > x.key) {
                x = x.right;
            } 
            else {
                System.out.println("Duplicate key ignored: " + key);
                return;
            }
        }

        z.parent = y;

        if (y == NIL) {
            root = z;
        } 
        else if (z.key < y.key) {
            y.left = z;
        } 
        else {
            y.right = z;
        }

        z.left = NIL;
        z.right = NIL;
        z.color = RED;

        insertFix(z);
    }

    // FIX INSERTION VIOLATIONS
    void insertFix(Node z) {

        while (z.parent.color == RED) {

            if (z.parent == z.parent.parent.left) {

                Node uncle = z.parent.parent.right;

                // Case 1: Uncle is RED
                if (uncle.color == RED) {
                    z.parent.color = BLACK;
                    uncle.color = BLACK;
                    z.parent.parent.color = RED;
                    z = z.parent.parent;
                } 
                else {

                    // Case 2: Triangle
                    if (z == z.parent.right) {
                        z = z.parent;
                        leftRotate(z);
                    }

                    // Case 3: Line
                    z.parent.color = BLACK;
                    z.parent.parent.color = RED;
                    rightRotate(z.parent.parent);
                }

            } 
            else {

                Node uncle = z.parent.parent.left;

                // Case 1: Uncle is RED
                if (uncle.color == RED) {
                    z.parent.color = BLACK;
                    uncle.color = BLACK;
                    z.parent.parent.color = RED;
                    z = z.parent.parent;
                } 
                else {

                    // Case 2: Triangle
                    if (z == z.parent.left) {
                        z = z.parent;
                        rightRotate(z);
                    }

                    // Case 3: Line
                    z.parent.color = BLACK;
                    z.parent.parent.color = RED;
                    leftRotate(z.parent.parent);
                }
            }
        }

        root.color = BLACK;
    }

    // SEARCHING
    boolean search(int key) {

        Node current = root;

        while (current != NIL) {

            if (key == current.key) {
                return true;
            } 
            else if (key < current.key) {
                current = current.left;
            } 
            else {
                current = current.right;
            }
        }

        return false;
    }

    // FIND MINIMUM NODE
    Node minimum(Node node) {

        while (node.left != NIL) {
            node = node.left;
        }

        return node;
    }

    // TRANSPLANT NODE
    void transplant(Node u, Node v) {

        if (u.parent == NIL) {
            root = v;
        } 
        else if (u == u.parent.left) {
            u.parent.left = v;
        } 
        else {
            u.parent.right = v;
        }

        v.parent = u.parent;
    }

    // DELETION
    void delete(int key) {

        Node z = root;

        // Find node
        while (z != NIL && z.key != key) {

            if (key < z.key) {
                z = z.left;
            } 
            else {
                z = z.right;
            }
        }

        if (z == NIL) {
            System.out.println(key + " not found in tree.");
            return;
        }

        Node y = z;
        Node x;
        boolean originalColor = y.color;

        // Case 1: No left child
        if (z.left == NIL) {
            x = z.right;
            transplant(z, z.right);
        }

        // Case 2: No right child
        else if (z.right == NIL) {
            x = z.left;
            transplant(z, z.left);
        }

        // Case 3: Two children
        else {

            y = minimum(z.right);
            originalColor = y.color;
            x = y.right;

            if (y.parent == z) {
                x.parent = y;
            } 
            else {
                transplant(y, y.right);
                y.right = z.right;
                y.right.parent = y;
            }

            transplant(z, y);

            y.left = z.left;
            y.left.parent = y;

            y.color = z.color;
        }

        // Restore Red-Black properties
        if (originalColor == BLACK) {
            deleteFix(x);
        }
    }

    // FIX DELETION VIOLATIONS
    void deleteFix(Node x) {

        while (x != root && x.color == BLACK) {

            if (x == x.parent.left) {

                Node w = x.parent.right;

                // Case 1: Sibling is RED
                if (w.color == RED) {
                    w.color = BLACK;
                    x.parent.color = RED;
                    leftRotate(x.parent);
                    w = x.parent.right;
                }

                // Case 2: Both sibling children are BLACK
                if (w.left.color == BLACK &&
                    w.right.color == BLACK) {

                    w.color = RED;
                    x = x.parent;
                } 
                else {

                    // Case 3: Far child is BLACK
                    if (w.right.color == BLACK) {
                        w.left.color = BLACK;
                        w.color = RED;
                        rightRotate(w);
                        w = x.parent.right;
                    }

                    // Case 4: Far child is RED
                    w.color = x.parent.color;
                    x.parent.color = BLACK;
                    w.right.color = BLACK;
                    leftRotate(x.parent);
                    x = root;
                }

            } 
            else {

                Node w = x.parent.left;

                // Case 1: Sibling is RED
                if (w.color == RED) {
                    w.color = BLACK;
                    x.parent.color = RED;
                    rightRotate(x.parent);
                    w = x.parent.left;
                }

                // Case 2: Both sibling children are BLACK
                if (w.right.color == BLACK &&
                    w.left.color == BLACK) {

                    w.color = RED;
                    x = x.parent;
                } 
                else {

                    // Case 3: Far child is BLACK
                    if (w.left.color == BLACK) {
                        w.right.color = BLACK;
                        w.color = RED;
                        leftRotate(w);
                        w = x.parent.left;
                    }

                    // Case 4: Far child is RED
                    w.color = x.parent.color;
                    x.parent.color = BLACK;
                    w.left.color = BLACK;
                    rightRotate(x.parent);
                    x = root;
                }
            }
        }

        x.color = BLACK;
    }

    // INORDER TRAVERSAL
    void inorder(Node node) {

        if (node != NIL) {

            inorder(node.left);

            System.out.print(
                node.key + "(" +
                (node.color == RED ? "RED" : "BLACK") +
                ") "
            );

            inorder(node.right);
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        RedBlackTree tree = new RedBlackTree();

        // Insert elements
        int[] values = {50, 30, 70, 20, 40, 60, 80};

        System.out.println("Red-Black Tree Operations");

        System.out.println("\nInserting elements:");

        for (int value : values) {
            tree.insert(value);
            System.out.print(value + " ");
        }

        // Display tree
        System.out.println("\n\nInorder Traversal with Colors:");
        tree.inorder(tree.root);

        // Searching
        int key = 40;

        System.out.println("\n\nSearching for " + key + ":");

        if (tree.search(key)) {
            System.out.println(key + " is found.");
        } 
        else {
            System.out.println(key + " is not found.");
        }

        // Deletion
        int deleteKey = 30;

        System.out.println("\nDeleting element: " + deleteKey);

        tree.delete(deleteKey);

        // Display after deletion
        System.out.println("\nInorder Traversal After Deletion:");
        tree.inorder(tree.root);

        System.out.println("\n");
    }
}