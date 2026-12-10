/*
 * 1315. Sum of Nodes with Even-Valued Grandparent
 * Difficulty: Medium
 * Topics: Tree, Depth-First Search, Breadth-First Search, Binary Tree
 * Problem: https://leetcode.com/problems/sum-of-nodes-with-even-valued-grandparent/
 * Accepted: 2026-11-27 | Runtime: 1 ms | Memory: 47.3 MB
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
    int sum=0;
    public int sumEvenGrandparent(TreeNode root) {
        helper(root,1,1);
        return sum;
    }
    private void helper(TreeNode root,int parent,int grandparent){
        if(root==null)
            return;
        if(grandparent%2==0)
            sum+=root.val;
        helper(root.left,root.val,parent);
        helper(root.right,root.val,parent);
    }
}
