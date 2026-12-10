/*
 * 213. House Robber II
 * Difficulty: Medium
 * Topics: Array, Dynamic Programming
 * Problem: https://leetcode.com/problems/house-robber-ii/
 * Accepted: 2026-11-06 | Runtime: 0 ms | Memory: 42.3 MB
 */

class Solution {
    public int rob(int[] nums) {
        if(nums.length==1)
            return nums[0];
        return Math.max(findMax(nums,0,nums.length-2),findMax(nums,1,nums.length-1));
    }
    private int findMax(int[] nums,int start,int end){
        int take=0,skip=0;
        for(int i=start;i<=end;i++){
            int curr=Math.max(skip,take+nums[i]);
            take=skip;
            skip=curr;
        }
        return skip;
    }
}
