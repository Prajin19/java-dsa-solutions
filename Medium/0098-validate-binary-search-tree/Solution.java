/*
 * 98. Validate Binary Search Tree
 * Difficulty: Medium
 * Topics: Tree, Depth-First Search, Binary Search Tree, Binary Tree
 * Problem: https://leetcode.com/problems/validate-binary-search-tree/
 * Accepted: 2026-11-11 | Runtime: 0 ms | Memory: 44.4 MB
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
    public boolean isValidBST(TreeNode root) {
        return helper(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }
    private boolean helper(TreeNode root,long min,long max){
        if(root==null)
            return true;
        if(root.val<=min||root.val>=max)
            return false;
        return helper(root.left,min,root.val)&&helper(root.right,root.val,max);
    }
}
