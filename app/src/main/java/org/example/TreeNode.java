package org.example;


public class TreeNode {
    private Squirrel value;
    private TreeNode left;
    private TreeNode right;

    public TreeNode(Squirrel value) {
        this.value = value;
        this.left = null;
        this.right = null;
    }

    public Squirrel getValue() {
        return value;
    }

    public void setLeft(TreeNode node) {
        this.left = node;
    }

    public void setRight(TreeNode node) {
        this.right = node;
    }

    public TreeNode left() {
        return left;
    }

    public TreeNode right() {
        return right;
    }
}