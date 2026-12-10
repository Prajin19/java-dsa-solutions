/*
 * 1448. Count Good Nodes in Binary Tree
 * Difficulty: Medium
 * Topics: Tree, Depth-First Search, Breadth-First Search, Binary Tree
 * Problem: https://leetcode.com/problems/count-good-nodes-in-binary-tree/
 * Accepted: 2026-12-07 | Runtime: 2 ms | Memory: 56.4 MB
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
    public int goodNodes(TreeNode root) {
        return helper(root,root.val);
    }
    private int helper(TreeNode root,int max){
        if(root==null)
            return 0;
        int count=0;
        if(root.val>=max)
            count++;
        max=Math.max(max,root.val);
        count+=helper(root.left,max);
        count+=helper(root.right,max);
        return count;
    }
}
