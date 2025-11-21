package org.example.structures.nonlinear;

public class BinaryTree {
    protected BinaryTreeNode root;

    private void traverseInOrder(BinaryTreeNode node) {
        if (node != null) {
            traverseInOrder(node.getLeft());
            System.out.print(node.getData() + " ");
            traverseInOrder(node.getRight());
        }
    }

    public void traverseInOrder() {
        System.out.println("Inorder Traversal:");
        traverseInOrder(root);
        System.out.println();
    }

    private void traversePreOrder(BinaryTreeNode node) {
        if (node != null) {
            System.out.print(node.getData() + " ");
            traversePreOrder(node.getLeft());
            traversePreOrder(node.getRight());
        }
    }

    public void traversePreOrder() {
        System.out.println("Preorder Traversal:");
        traversePreOrder(root);
        System.out.println();
    }

    private void traversePostOrder(BinaryTreeNode node) {
        if (node != null) {
            traversePostOrder(node.getLeft());
            traversePostOrder(node.getRight());
            System.out.print(node.getData() + " ");
        }
    }

    public void traversePostOrder() {
        System.out.println("Postorder Traversal:");
        traversePostOrder(root);
        System.out.println();
    }

    public int getHeight() {
        return root.getHeight();
    }

    public int getMinValue() {
        int min = 0;
        BinaryTreeNode pointer = root;
        while (pointer != null) {
            min = pointer.getData();
            pointer = pointer.getLeft();
        }
        return min;
    }

    public int getMaxValue() {
        int min = 0;
        BinaryTreeNode pointer = root;
        while (pointer != null) {
            min = pointer.getData();
            pointer = pointer.getRight();
        }
        return min;
    }

    @Override
    public String toString() {
        return root.toString();
    }
}
