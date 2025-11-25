package org.example;
import java.util.ArrayList;
import java.util.List;
public class BinaryTree {
    private TreeNode root;

    public BinaryTree() {
        this.root = null;
    }

    public BinaryTree(TreeNode root) {
        this.root = root;
    }

    public void setRoot(TreeNode root) {
        this.root = root;
    }

    public TreeNode getRoot() {
        return root;
    }

    public void attachLeft(TreeNode parent, TreeNode child) {
        if (parent == null) {
            throw new IllegalArgumentException("Parent node cannot be null");
        }
        parent.setLeft(child);
    }

    public void attachRight(TreeNode parent, TreeNode child) {
        if (parent == null) {
            throw new IllegalArgumentException("Parent node cannot be null");
        }
        parent.setRight(child);
    }

    public List<String> preOrder() {
        List<String> names = new ArrayList<>();
        preOrderRec(root, names);
        return names;
    }

    private void preOrderRec(TreeNode node, List<String> out) {
        if (node == null) return;
        out.add(node.getValue().getName());
        preOrderRec(node.left(), out);
        preOrderRec(node.right(), out);
    }

    public List<String> inOrder() {
        List<String> names = new ArrayList<>();
        inOrderRec(root, names);
        return names;
    }

    private void inOrderRec(TreeNode node, List<String> out) {
        if (node == null) return;
        inOrderRec(node.left(), out);
        out.add(node.getValue().getName());
        inOrderRec(node.right(), out);
    }

    public List<String> postOrder() {
        List<String> names = new ArrayList<>();
        postOrderRec(root, names);
        return names;
    }
    private void postOrderRec(TreeNode node, List<String> out) {
        if (node == null) return;
        postOrderRec(node.left(), out);
        postOrderRec(node.right(), out);
        out.add(node.getValue().getName());
    }
    public void printTraversals() {
        System.out.println("Pre-order : " + preOrder());
        System.out.println("In-order  : " + inOrder());
        System.out.println("Post-order: " + postOrder());
    }
}