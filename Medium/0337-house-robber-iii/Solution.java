/*
 * 337. House Robber III
 * Difficulty: Medium
 * Topics: Dynamic Programming, Tree, Depth-First Search, Binary Tree, DP on Trees
 * Problem: https://leetcode.com/problems/house-robber-iii/
 * Accepted: 2026-11-12 | Runtime: 0 ms | Memory: 44.4 MB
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
    int take,skip;
    public int rob(TreeNode root) {
        helper(root);
        return Math.max(take,skip);
    }
    private void helper(TreeNode root){
        if(root==null){
            take=0;
            skip=0;
        }else{
            int y=root.val,n=0;
            helper(root.left);
            y+=skip;
            n+=Math.max(take,skip);
            helper(root.right);
            y+=skip;
            n+=Math.max(take,skip);
            take=y;
            skip=n;
        }
    }
}
