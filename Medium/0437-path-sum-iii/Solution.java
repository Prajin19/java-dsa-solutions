/*
 * 437. Path Sum III
 * Difficulty: Medium
 * Topics: Tree, Depth-First Search, Binary Tree
 * Problem: https://leetcode.com/problems/path-sum-iii/
 * Accepted: 2026-12-01 | Runtime: 3 ms | Memory: 46 MB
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
    public int pathSum(TreeNode root, int targetSum) {
        Map<Long,Integer> prefixMap=new HashMap<>();
        prefixMap.put(0L,1);
        return dfs(root,0L,targetSum,prefixMap);
    }
    private int dfs(TreeNode root,long curr,int target,Map<Long,Integer> prefixMap){
        if(root==null)
            return 0;
        curr+=root.val;
        int count=prefixMap.getOrDefault(curr-target,0);
        prefixMap.put(curr,prefixMap.getOrDefault(curr,0)+1);
        count+=dfs(root.left,curr,target,prefixMap);
        count+=dfs(root.right,curr,target,prefixMap);
        prefixMap.put(curr,prefixMap.get(curr)-1);
        return count;
    }
}
