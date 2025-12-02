package org.example.structures.nonlinear;

public class AVLTree extends BinarySearchTree {

    private int height(BinaryTreeNode node) {
        return node == null ? -1 : node.getHeight();
    }

    private int getBalance(BinaryTreeNode node) {
        if (node == null) return 0;
        return height(node.getLeft()) - height(node.getRight());
    }

    private BinaryTreeNode rightRotate(BinaryTreeNode y) {
        BinaryTreeNode x = y.getLeft();
        BinaryTreeNode T2 = x != null ? x.getRight() : null;

        // Perform rotation
        if (x != null) //noinspection SuspiciousNameCombination
            x.setRight(y);
        y.setLeft(T2);

        // New root of this subtree
        return x != null ? x : y;
    }

    private BinaryTreeNode leftRotate(BinaryTreeNode x) {
        BinaryTreeNode y = x.getRight();
        BinaryTreeNode T2 = y != null ? y.getLeft() : null;

        // Perform rotation
        if (y != null) y.setLeft(x);
        x.setRight(T2);

        // New root of this subtree
        return y != null ? y : x;
    }

    private BinaryTreeNode rebalance(BinaryTreeNode node, int insertedOrDeletedKey) {
        int balance = getBalance(node);

        // Left heavy
        if (balance > 1) {
            // Determine case using key relative to left child
            if (node.getLeft() != null && insertedOrDeletedKey > node.getLeft().getData()) {
                // Left-Right case
                node.setLeft(leftRotate(node.getLeft()));
            }
            // Left-Left case
            return rightRotate(node);
        }

        // Right heavy
        if (balance < -1) {
            if (node.getRight() != null && insertedOrDeletedKey < node.getRight().getData()) {
                // Right-Left case
                node.setRight(rightRotate(node.getRight()));
            }
            // Right-Right case
            return leftRotate(node);
        }

        return node;
    }

    private BinaryTreeNode insertFromAVL(BinaryTreeNode node, int key) {
        if (node == null) return new BinaryTreeNode(key);

        if (key < node.getData()) {
            node.setLeft(insertFromAVL(node.getLeft(), key));
        } else if (key > node.getData()) {
            node.setRight(insertFromAVL(node.getRight(), key));
        } else {
            // Duplicate keys not allowed; no change
            return node;
        }

        // Rebalance current node
        return rebalance(node, key);
    }

    @Override
    public void insert(int data) {
        root = insertFromAVL(root, data);
    }

    private BinaryTreeNode minValueNode(BinaryTreeNode node) {
        BinaryTreeNode current = node;
        while (current != null && current.getLeft() != null) {
            current = current.getLeft();
        }
        return current;
    }

    private BinaryTreeNode deleteFromAVL(BinaryTreeNode node, int key) {
        if (node == null) return null;

        if (key < node.getData()) {
            node.setLeft(deleteFromAVL(node.getLeft(), key));
        } else if (key > node.getData()) {
            node.setRight(deleteFromAVL(node.getRight(), key));
        } else {
            // Node with only one child or no child
            if (node.getLeft() == null) return node.getRight();
            if (node.getRight() == null) return node.getLeft();

            // Node with two children: Get inorder successor (smallest in the right subtree)
            BinaryTreeNode succ = minValueNode(node.getRight());
            node.setData(succ.getData());
            node.setRight(deleteFromAVL(node.getRight(), succ.getData()));
        }

        // Rebalance on the way up using current node's key as context doesn't help after delete.
        // Use child balances to choose correct rotation type.
        int balance = getBalance(node);

        // Left heavy
        if (balance > 1) {
            int leftBalance = getBalance(node.getLeft());
            if (leftBalance >= 0) {
                return rightRotate(node); // LL
            } else {
                node.setLeft(leftRotate(node.getLeft())); // LR
                return rightRotate(node);
            }
        }

        // Right heavy
        if (balance < -1) {
            int rightBalance = getBalance(node.getRight());
            if (rightBalance <= 0) {
                return leftRotate(node); // RR
            } else {
                node.setRight(rightRotate(node.getRight())); // RL
                return leftRotate(node);
            }
        }

        return node;
    }

    @Override
    public void delete(int item) {
        root = deleteFromAVL(root, item);
    }
}
