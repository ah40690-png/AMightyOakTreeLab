package org.example;


public class App {
    public static void main(String[] args) {
        
        Squirrel cheeks = new Squirrel("Cheeks");
        Squirrel squeaks = new Squirrel("Squeaks");
        Squirrel fluffy = new Squirrel("Mr. Fluffy Butt");
        Squirrel nutmeg = new Squirrel("Nutmeg");


        TreeNode n1 = new TreeNode(cheeks);
        TreeNode n2 = new TreeNode(squeaks);
        TreeNode n3 = new TreeNode(fluffy);
        TreeNode n4 = new TreeNode(nutmeg);

    
        BinaryTree tree = new BinaryTree(n1);
        tree.attachLeft(n1, n2);
        tree.attachRight(n1, n3);
        tree.attachLeft(n2, n4);

        
        System.out.println("Tree traversals for demo tree:");
        tree.printTraversals();
    }
}