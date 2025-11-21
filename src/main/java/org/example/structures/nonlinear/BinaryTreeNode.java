package org.example.structures.nonlinear;

public class BinaryTreeNode {
    private int data;
    private BinaryTreeNode left;
    private BinaryTreeNode right;

    public BinaryTreeNode() {}

    public BinaryTreeNode(int item) {
        this.data = item;
    }

    public int getData() {
        return data;
    }

    public BinaryTreeNode getLeft() {
        return left;
    }

    public BinaryTreeNode getRight() {
        return right;
    }

    public void setData(int data) {
        this.data = data;
    }

    public void setLeft(BinaryTreeNode left) {
        this.left = left;
    }

    public void setRight(BinaryTreeNode right) {
        this.right = right;
    }

    private int getHeight(BinaryTreeNode node) {
        if (node == null) return -1;
        return 1 + Math.max(getHeight(node.getLeft()), getHeight(node.getRight()));
    }

    public int getHeight() {
        return getHeight(this);
    }

    private int getBalanceFactor(BinaryTreeNode node) {
        if (node == null) return 0;
        return getHeight(node.getLeft()) - getHeight(node.getRight());
    }

    public int getBalanceFactor() {
        return getBalanceFactor(this);
    }

    // https://stackoverflow.com/a/27153988
    private StringBuilder toString(StringBuilder prefix, boolean isTail, StringBuilder sb) {
        if (right != null)
            right.toString(new StringBuilder().append(prefix).append(isTail ? "│   " : "    "), false, sb);
        sb.append(prefix)
                .append(isTail ? "└── " : "┌── ")
                .append(data).append(":").append(getBalanceFactor())
                .append("\n");
        if (left != null)
            left.toString(new StringBuilder().append(prefix).append(isTail ? "    " : "│   "), true, sb);
        return sb;
    }

    @Override
    public String toString() {
        return this.toString(new StringBuilder(), true, new StringBuilder()).toString();
    }
}
