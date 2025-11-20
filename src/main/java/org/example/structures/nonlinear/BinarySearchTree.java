package org.example.structures.nonlinear;

public class BinarySearchTree extends BinaryTree {
    private void insertFrom(BinaryTreeNode node, int data) {
        int curr = node.getData();
        if (data == curr) return;
        BinaryTreeNode newNode = new BinaryTreeNode(data);
        if (data < curr) {
            if (node.getLeft() == null) {
                node.setLeft(newNode);
                return;
            }
            insertFrom(node.getLeft(), data);
        } else {
            if (node.getRight() == null) {
                node.setRight(newNode);
                return;
            }
            insertFrom(node.getRight(), data);
        }
    }

    public void insert(int data) {
        if (root == null) {
            root = new BinaryTreeNode(data);
            return;
        }
        insertFrom(root, data);
    }

    private BinaryTreeNode deleteFrom(BinaryTreeNode node, int data) {
        if (node == null) return null;
        if (data < node.getData()) {
            node.setLeft(deleteFrom(node.getLeft(), data));
        } else if (data > node.getData()) {
            node.setRight(deleteFrom(node.getRight(), data));
        } else {
            // For one child
            if (node.getLeft() == null) return node.getRight();
            if (node.getRight() == null) return node.getLeft();

            // Pick the inorder Successor for two children
            BinaryTreeNode successor = node.getRight();
            while (successor.getLeft() != null)
                successor = successor.getLeft();
            node.setData(successor.getData());
            node.setRight(deleteFrom(node.getRight(), successor.getData()));
        }
        return node;
    }

    public void delete(int item) {
        if (root == null) return;
        deleteFrom(root, item);
    }

    public boolean search(int item) {
        if (root == null) return false;
        BinaryTreeNode current = root;
        while (current != null) {
            int n = current.getData();
            if (n == item) return true;
            else if (item < n) current = current.getLeft();
            else  current = current.getRight();
        }
        return false;
    }
}
