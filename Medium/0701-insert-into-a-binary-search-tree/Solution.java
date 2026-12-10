/*
 * 701. Insert into a Binary Search Tree
 * Difficulty: Medium
 * Topics: Tree, Binary Search Tree, Binary Tree
 * Problem: https://leetcode.com/problems/insert-into-a-binary-search-tree/
 * Accepted: 2026-11-11 | Runtime: 0 ms | Memory: 46.4 MB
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
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root==null)
            return new TreeNode(val);
        if(val<root.val)
            root.left=insertIntoBST(root.left,val);
        if(val>root.val)
            root.right=insertIntoBST(root.right,val);
        return root;
    }
}
