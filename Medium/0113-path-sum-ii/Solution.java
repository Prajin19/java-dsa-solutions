/*
 * 113. Path Sum II
 * Difficulty: Medium
 * Topics: Backtracking, Tree, Depth-First Search, Binary Tree
 * Problem: https://leetcode.com/problems/path-sum-ii/
 * Accepted: 2026-12-07 | Runtime: 1 ms | Memory: 44.7 MB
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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans=new ArrayList<>();
        dfs(root,targetSum,ans,new ArrayList<>());
        return ans;
    }
    private void dfs(TreeNode root,int targetSum,List<List<Integer>> ans,List<Integer> li){
        if(root==null)
            return;
        targetSum-=root.val;
        li.add(root.val);
        if(root.left==null&&root.right==null&&targetSum==0){
            ans.add(new ArrayList<>(li));
        }
        dfs(root.left,targetSum,ans,li);
        dfs(root.right,targetSum,ans,li);
        li.remove(li.size()-1);
    }
}
