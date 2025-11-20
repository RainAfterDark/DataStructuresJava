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
        System.out.println("In Order:");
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
        System.out.println("Pre Order:");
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
        System.out.println("Post Order:");
        traversePostOrder(root);
        System.out.println();
    }

    @Override
    public String toString() {
        return root.toString();
    }
}
