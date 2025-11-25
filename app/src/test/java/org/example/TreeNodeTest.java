package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TreeNodeTest {

    @Test
    public void testAttachAndAccessChildren() {
        Squirrel a = new Squirrel("A");
        Squirrel b = new Squirrel("B");
        TreeNode nA = new TreeNode(a);
        TreeNode nB = new TreeNode(b);

        nA.setLeft(nB);
        assertSame(nB, nA.left());
        assertEquals("B", nA.left().getValue().getName());
    }

    @Test
    public void testNullChildrenInitially() {
        Squirrel a = new Squirrel("A");
        TreeNode nA = new TreeNode(a);
        assertNull(nA.left());
        assertNull(nA.right());
    }
}