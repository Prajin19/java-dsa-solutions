/*
 * 1008. Construct Binary Search Tree from Preorder Traversal
 * Difficulty: Medium
 * Topics: Array, Stack, Tree, Binary Search Tree, Monotonic Stack, Binary Tree
 * Problem: https://leetcode.com/problems/construct-binary-search-tree-from-preorder-traversal/
 * Accepted: 2026-11-11 | Runtime: 0 ms | Memory: 42.7 MB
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
    int index=0;
    public TreeNode bstFromPreorder(int[] preorder) {
        if(preorder==null||preorder.length==0)
            return null;
        return helper(preorder,Integer.MAX_VALUE);
    }
    private TreeNode helper(int[] preorder,int limit){
        if(index>=preorder.length||preorder[index]>limit)
            return null;
        TreeNode root=new TreeNode(preorder[index]);
        index++;
        root.left=helper(preorder,root.val);
        root.right=helper(preorder,limit);
        return root;
    }
}
