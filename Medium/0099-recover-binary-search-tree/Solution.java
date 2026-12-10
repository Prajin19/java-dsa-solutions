/*
 * 99. Recover Binary Search Tree
 * Difficulty: Medium
 * Topics: Tree, Depth-First Search, Binary Search Tree, Binary Tree
 * Problem: https://leetcode.com/problems/recover-binary-search-tree/
 * Accepted: 2026-11-12 | Runtime: 3 ms | Memory: 46 MB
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
    TreeNode f,s,prev;
    public void recoverTree(TreeNode root) {
        f=null;
        s=null;
        prev=new TreeNode(Integer.MIN_VALUE);
        find(root);
        int temp=f.val;
        f.val=s.val;
        s.val=temp;
    }
    private void find(TreeNode root){
        if(root==null)
            return;
        find(root.left);
        if(f==null&&prev.val>root.val)
            f=prev;
        if(f!=null&&prev.val>root.val)
            s=root;
        prev=root;
        find(root.right);
    }
}
