/*
 * 653. Two Sum IV - Input is a BST
 * Difficulty: Easy
 * Topics: Hash Table, Two Pointers, Tree, Depth-First Search, Breadth-First Search, Binary Search Tree, Binary Tree
 * Problem: https://leetcode.com/problems/two-sum-iv-input-is-a-bst/
 * Accepted: 2026-11-11 | Runtime: 3 ms | Memory: 46.9 MB
 */

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    Set<Integer> seen=new HashSet<>();
    public boolean findTarget(TreeNode root, int k) {
        if(root==null)
            return false;
        if(seen.contains(k-root.val))
            return true;
        seen.add(root.val);
        return findTarget(root.left,k)||findTarget(root.right,k);
    }
}
