/*
 * 700. Search in a Binary Search Tree
 * Difficulty: Easy
 * Topics: Tree, Binary Search Tree, Binary Tree
 * Problem: https://leetcode.com/problems/search-in-a-binary-search-tree/
 * Accepted: 2026-11-11 | Runtime: 0 ms | Memory: 46.7 MB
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
    public TreeNode searchBST(TreeNode root, int val) {
        if(root==null)
            return null;
        if(root.val==val)
            return root;
        TreeNode l=searchBST(root.left,val),r=searchBST(root.right,val);
        if(l==null&&r==null)
            return null;
        return l!=null?l:r;
    }
}
