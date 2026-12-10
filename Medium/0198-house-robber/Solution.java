/*
 * 198. House Robber
 * Difficulty: Medium
 * Topics: Array, Dynamic Programming
 * Problem: https://leetcode.com/problems/house-robber/
 * Accepted: 2026-11-06 | Runtime: 0 ms | Memory: 42.5 MB
 */

class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==0)
            return 0;
        if(n==1)
            return nums[0];
        int take=nums[0];
        int skip=Math.max(nums[0],nums[1]);
        for(int i=2;i<n;i++){
            int curr=Math.max(skip,take+nums[i]);
            take=skip;
            skip=curr;
        }
        return skip;
    }
}
