package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class BinaryTreeTest {

    @Test
    public void testSimpleTreeTraversals() {
        Squirrel s1 = new Squirrel("Cheeks");
        Squirrel s2 = new Squirrel("Squeaks");
        Squirrel s3 = new Squirrel("MrFluffy");
        Squirrel s4 = new Squirrel("Nutmeg");

        TreeNode n1 = new TreeNode(s1);
        TreeNode n2 = new TreeNode(s2);
        TreeNode n3 = new TreeNode(s3);
        TreeNode n4 = new TreeNode(s4);

        BinaryTree tree = new BinaryTree(n1);
        tree.attachLeft(n1, n2);
        tree.attachRight(n1, n3);
        tree.attachLeft(n2, n4);

        List<String> pre = tree.preOrder();
        List<String> in = tree.inOrder();
        List<String> post = tree.postOrder();
    }

    @Test
    public void testAttachLeftRightNullParent() {
        BinaryTree tree = new BinaryTree();
        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            tree.attachLeft(null, new TreeNode(new Squirrel("X")));
        });
        assertTrue(ex.getMessage().contains("Parent node cannot be null"));
    }
}