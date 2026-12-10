/*
 * 235. Lowest Common Ancestor of a Binary Search Tree
 * Difficulty: Medium
 * Topics: Tree, Depth-First Search, Binary Search Tree, Binary Tree, Binary Lifting, Lowest Common Ancestor
 * Problem: https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/
 * Accepted: 2026-11-11 | Runtime: 6 ms | Memory: 47.2 MB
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
        while(root!=null){
            if(p.val<root.val&&q.val<root.val)
                root=root.left;
            else if(p.val>root.val&&q.val>root.val)
                root=root.right;
            else
                return root;
        }
        return null;
    }
}
