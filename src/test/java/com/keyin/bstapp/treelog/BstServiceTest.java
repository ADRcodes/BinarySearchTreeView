package com.keyin.bstapp.treelog;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class BstServiceTest {

    private final BstService svc = new BstService();

    @Test
    void inorderIsSorted() {
        var nums = List.of(8,3,10,1,6,14,4,7,13);
        var root = svc.buildBst(nums);
        assertEquals(List.of(1,3,4,6,7,8,10,13,14), svc.inorder(root));
    }

    @Test
    void balancedTreeIsNearEven() {
        var root = svc.buildBst(List.of(10,9,8,7,6,5,4));
        var balanced = svc.buildBalancedFromSorted(svc.inorder(root));
        assertTrue(Math.abs(h(balanced.left) - h(balanced.right)) <= 1);
    }
    private int h(BstNode n) { return n == null ? 0 : 1 + Math.max(h(n.left), h(n.right)); }

    @Test
    void parseAllowsCommonSeparators() {
        assertEquals(List.of(1,2,3,4,5), svc.parseNumbers("1, 2;3  4|5"));
    }
}