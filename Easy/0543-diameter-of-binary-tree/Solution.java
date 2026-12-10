/*
 * 543. Diameter of Binary Tree
 * Difficulty: Easy
 * Topics: Tree, Depth-First Search, Binary Tree, DP on Trees
 * Problem: https://leetcode.com/problems/diameter-of-binary-tree/
 * Accepted: 2026-09-18 | Runtime: 1 ms | Memory: 47 MB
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
    int diameter=0;
    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return diameter;
    }
    int height(TreeNode root){
        if(root == null)
        return 0;
        int left=height(root.left),right=height(root.right);
        diameter=Math.max(diameter,left+right);
        return 1+Math.max(left,right);
    }
}
