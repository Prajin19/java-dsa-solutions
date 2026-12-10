/*
 * 572. Subtree of Another Tree
 * Difficulty: Easy
 * Topics: Tree, Depth-First Search, String Matching, Binary Tree, Hash Function
 * Problem: https://leetcode.com/problems/subtree-of-another-tree/
 * Accepted: 2026-10-31 | Runtime: 2 ms | Memory: 46.4 MB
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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if(root == null)
            return false;
        if(root.val==subRoot.val){
            if(isSameTree(root,subRoot))
                return true;
        }
        return isSubtree(root.left,subRoot)||isSubtree(root.right,subRoot);
    }
    private boolean isSameTree(TreeNode root,TreeNode subRoot){
        if(root==null&&subRoot==null){
            return true;
        }else if(root==null||subRoot==null||root.val!=subRoot.val){
            return false;
        }
        if(!isSameTree(root.left,subRoot.left))
            return false;
        if(!isSameTree(root.right,subRoot.right))
            return false;
        return true;
    }
}
