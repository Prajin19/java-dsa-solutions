/*
 * 230. Kth Smallest Element in a BST
 * Difficulty: Medium
 * Topics: Tree, Depth-First Search, Binary Search Tree, Binary Tree
 * Problem: https://leetcode.com/problems/kth-smallest-element-in-a-bst/
 * Accepted: 2026-11-11 | Runtime: 0 ms | Memory: 46.2 MB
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
    private int count = 0;
    private int result = -1;

    public int kthSmallest(TreeNode root, int k) {
        inorder(root, k);
        return result;
    }

    private void inorder(TreeNode root, int k) {
        if (root == null || count >= k) {
            return;
        }
        inorder(root.left, k);
        count++;

        if (count == k) {
            result = root.val;
            return;
        }
        inorder(root.right, k);
    }
}
