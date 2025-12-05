public class TreeNode {
    private int value;
    private TreeNode left;
    private TreeNode right;

    public TreeNode(int value) {
        this.value = value;
        this.left = null;
        this.right = null;
    }

    public int getValue() {
        return value;
    }

    public TreeNode getLeft() {
        return left;
    }

    public TreeNode getRight() {
        return right;
    }

    public void setLeft(TreeNode left) {
        this.left = left;
    }

    public void setRight(TreeNode right) {
        this.right = right;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public void delete() {
        if (left == null && right == null) {
            this.value = Integer.MIN_VALUE;
        } else if (left == null) {
            this.value = right.value;
            this.left = right.left;
            this.right = right.right;
        } else if (right == null) {
            this.value = left.value;
            this.right = left.right;
            this.left = left.left;
        } else {
            TreeNode minNode = findMin(right);
            this.value = minNode.value;
            right = deleteMin(right);
        }
    }

    private TreeNode findMin(TreeNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    private TreeNode deleteMin(TreeNode node) {
        if (node.left == null) {
            return node.right;
        }
        node.left = deleteMin(node.left);
        return node;
    }

    public void insert(int value) {
        if (value < this.value) {
            if (left == null) {
                left = new TreeNode(value);
            } else {
                left.insert(value);
            }
        } else {
            if (right == null) {
                right = new TreeNode(value);
            } else {
                right.insert(value);
            }
        }
    }

    public boolean contains(int value) {
        if (value == this.value) {
            return true;
        } else if (value < this.value) {
            return left != null && left.contains(value);
        } else {
            return right != null && right.contains(value);
        }
    }
}