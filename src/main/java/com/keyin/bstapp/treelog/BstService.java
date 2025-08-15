package com.keyin.bstapp.treelog;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class BstService {

    private final ObjectMapper mapper = new ObjectMapper();

    /** Accept commas, spaces, semicolons, pipes. Strict: throws if any token isn't an int. */
    public List<Integer> parseNumbers(String raw) {
        if (raw == null || raw.isBlank()) return List.of();
        String[] parts = raw.trim().split("[,;\\s|]+");
        List<Integer> nums = new ArrayList<>(parts.length);
        for (String p : parts) {
            if (!p.isBlank()) nums.add(Integer.parseInt(p));
        }
        return nums;
    }

    /** Insert (duplicates go right). */
    public BstNode buildBst(List<Integer> nums) {
        BstNode root = null;
        for (int n : nums) root = insert(root, n);
        return root;
    }
    private BstNode insert(BstNode node, int v) {
        if (node == null) return new BstNode(v);
        if (v < node.value) node.left = insert(node.left, v);
        else node.right = insert(node.right, v); // duplicates consistently right
        return node;
    }

    /** Iterative inorder traversal (sorted list). */
    public List<Integer> inorder(BstNode root) {
        List<Integer> out = new ArrayList<>();
        Deque<BstNode> stack = new ArrayDeque<>();
        BstNode cur = root;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) { stack.push(cur); cur = cur.left; }
            cur = stack.pop();
            out.add(cur.value);
            cur = cur.right;
        }
        return out;
    }

    /** Build a balanced BST from a sorted list (bonus). */
    public BstNode buildBalancedFromSorted(List<Integer> sorted) {
        return buildBalanced(sorted, 0, sorted.size() - 1);
    }
    private BstNode buildBalanced(List<Integer> a, int lo, int hi) {
        if (lo > hi) return null;
        int mid = (lo + hi) >>> 1;
        BstNode n = new BstNode(a.get(mid));
        n.left = buildBalanced(a, lo, mid - 1);
        n.right = buildBalanced(a, mid + 1, hi);
        return n;
    }

    /** Serialize tree as nested map compatible with JSON: {value,left,right}. */
    public Map<String, Object> serialize(BstNode n) {
        if (n == null) return null;
        Map<String, Object> o = new LinkedHashMap<>();
        o.put("value", n.value);
        o.put("left", serialize(n.left));
        o.put("right", serialize(n.right));
        return o;
    }

    public String toJson(BstNode root) {
        try {
            return mapper.writeValueAsString(serialize(root));
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public String toCsv(List<Integer> nums) {
        return nums.stream().map(String::valueOf).collect(Collectors.joining(","));
    }
}
