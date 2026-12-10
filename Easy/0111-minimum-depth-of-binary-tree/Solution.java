/*
 * 111. Minimum Depth of Binary Tree
 * Difficulty: Easy
 * Topics: Tree, Depth-First Search, Breadth-First Search, Binary Tree
 * Problem: https://leetcode.com/problems/minimum-depth-of-binary-tree/
 * Accepted: 2026-10-30 | Runtime: 5 ms | Memory: 82.1 MB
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
    public int minDepth(TreeNode root) {
        if(root==null)
            return 0;
            int l=minDepth(root.left),r=minDepth(root.right);
        return (l==0||r==0)?(l+r+1):Math.min(l,r)+1;
    }
}
