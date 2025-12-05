public class Main {
    public static void main(String[] args) {

        TreeNode root = new TreeNode(4);
        TreeNode leftChild = new TreeNode(2);
        TreeNode rightChild = new TreeNode(6);

        root.setLeft(leftChild);
        root.setRight(rightChild);

        System.out.println("Дерево создано:");
        System.out.println("      " + root.getValue());
        System.out.println("     / \\");
        System.out.println("    " + root.getLeft().getValue() + "   " + root.getRight().getValue());

        BinarySearchTree bst = new BinarySearchTree();

        bst.insert(4);
        bst.insert(2);
        bst.insert(6);

        System.out.println("contains(4): " + bst.contains(4));
        System.out.println("contains(2): " + bst.contains(2));
        System.out.println("contains(6): " + bst.contains(6));
        System.out.println("contains(1): " + bst.contains(1));


        System.out.println("Обходы дерева");
        System.out.print("inorder");
        bst.inorder();
        System.out.print("preorder");
        bst.preorder();
        System.out.print("postorder");
        bst.postorder();

        System.out.println("Удаления узлов:");

        TreeNode leaf = bst.findNode(2);
        if (leaf != null) {
            leaf.delete();
            System.out.print("После удаления");
            bst.inorder();
        }
    }
}