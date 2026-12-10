/*
 * 124. Binary Tree Maximum Path Sum
 * Difficulty: Hard
 * Topics: Dynamic Programming, Tree, Depth-First Search, Binary Tree, DP on Trees
 * Problem: https://leetcode.com/problems/binary-tree-maximum-path-sum/
 * Accepted: 2026-11-30 | Runtime: 1 ms | Memory: 46 MB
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
    int res=Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        dfs(root);
        return res;
    }
    private int dfs(TreeNode root){
        if(root==null)
            return Integer.MIN_VALUE;
        int left=Math.max(0,dfs(root.left)),right=Math.max(0,dfs(root.right));
        res=Math.max(res,root.val+left+right);
        return Math.max(left,right)+root.val;
    }
}
