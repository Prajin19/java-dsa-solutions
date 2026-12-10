/*
 * 108. Convert Sorted Array to Binary Search Tree
 * Difficulty: Easy
 * Topics: Array, Divide and Conquer, Tree, Binary Search Tree, Binary Tree
 * Problem: https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/
 * Accepted: 2026-12-07 | Runtime: 0 ms | Memory: 43.9 MB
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
    public TreeNode sortedArrayToBST(int[] nums) {
        return find(nums,0,nums.length-1);
    }
    private TreeNode find(int[] nums,int left,int right){
        if(left>right)
            return null;
        int mid=(left+right)/2;
        TreeNode root=new TreeNode(nums[mid]);
        root.left=find(nums,left,mid-1);
        root.right=find(nums,mid+1,right);
        return root;
    }
}
