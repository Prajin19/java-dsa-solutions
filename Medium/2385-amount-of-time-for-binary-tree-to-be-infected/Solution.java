/*
 * 2385. Amount of Time for Binary Tree to Be Infected
 * Difficulty: Medium
 * Topics: Hash Table, Tree, Depth-First Search, Breadth-First Search, Binary Tree
 * Problem: https://leetcode.com/problems/amount-of-time-for-binary-tree-to-be-infected/
 * Accepted: 2026-12-01 | Runtime: 11 ms | Memory: 90.3 MB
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
    int res=0;
    public int amountOfTime(TreeNode root, int start) {
        dfs(root,start);
        return res;
    }
    private int dfs(TreeNode root,int start){
        if(root==null)
            return 0;
        int left=dfs(root.left,start),right=dfs(root.right,start);
        if(left>0||right>0){
            res=Math.max(res,Math.abs(left)+Math.abs(right));
            return Math.max(left,right)+1;
        }else if(root.val==start){
            res=Math.max(Math.abs(left),Math.abs(right));
            return 1;
        }
        else{
            return Math.min(left,right)-1;
        }
    }
}
