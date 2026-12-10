/*
 * 236. Lowest Common Ancestor of a Binary Tree
 * Difficulty: Medium
 * Topics: Tree, Depth-First Search, Binary Tree, Binary Lifting, Lowest Common Ancestor
 * Problem: https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/
 * Accepted: 2026-12-01 | Runtime: 18 ms | Memory: 69.8 MB
 */

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root==null||p.val==root.val||q.val==root.val)
            return root;
        TreeNode left=lowestCommonAncestor(root.left,p,q),right=lowestCommonAncestor(root.right,p,q);
        if(left!=null&&right!=null)
            return root;
        return left!=null?left:right;
    }
}
