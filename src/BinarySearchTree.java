public class BinarySearchTree {
    private TreeNode root;

    public BinarySearchTree() {
        this.root = null;
    }

    public BinarySearchTree(int rootValue) {
        this.root = new TreeNode(rootValue);
    }

    public TreeNode getRoot() {
        return root;
    }

    public void insert(int value) {
        if (root == null) {
            root = new TreeNode(value);
        } else {
            root.insert(value);
        }
    }

    public boolean contains(int value) {
        if (root == null) {
            return false;
        }
        return root.contains(value);
    }

    public void inorder() {
        System.out.print("Inorder обход: ");
        inorderRecursive(root);
        System.out.println();
    }

    private void inorderRecursive(TreeNode node) {
        if (node != null) {
            inorderRecursive(node.getLeft());
            System.out.print(node.getValue() + " ");
            inorderRecursive(node.getRight());
        }
    }

    public void preorder() {
        System.out.print("Preorder обход: ");
        preorderRecursive(root);
        System.out.println();
    }

    private void preorderRecursive(TreeNode node) {
        if (node != null) {
            System.out.print(node.getValue() + " ");
            preorderRecursive(node.getLeft());
            preorderRecursive(node.getRight());
        }
    }

    public void postorder() {
        System.out.print("Postorder обход: ");
        postorderRecursive(root);
        System.out.println();
    }

    private void postorderRecursive(TreeNode node) {
        if (node != null) {
            postorderRecursive(node.getLeft());
            postorderRecursive(node.getRight());
            System.out.print(node.getValue() + " ");
        }
    }

    public TreeNode findNode(int value) {
        return findNodeRecursive(root, value);
    }

    private TreeNode findNodeRecursive(TreeNode node, int value) {
        if (node == null || node.getValue() == value) {
            return node;
        }

        if (value < node.getValue()) {
            return findNodeRecursive(node.getLeft(), value);
        } else {
            return findNodeRecursive(node.getRight(), value);
        }
    }
}