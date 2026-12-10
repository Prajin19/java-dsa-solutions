/*
 * 53. Maximum Subarray
 * Difficulty: Medium
 * Topics: Array, Divide and Conquer, Dynamic Programming
 * Problem: https://leetcode.com/problems/maximum-subarray/
 * Accepted: 2026-10-29 | Runtime: 1 ms | Memory: 76.6 MB
 */

class Solution {
    public int maxSubArray(int[] nums) {
        int res=nums[0];
        int curr=nums[0];
        for(int i=1;i<nums.length;i++){
            curr=Math.max(curr+nums[i],nums[i]);
            res=Math.max(res,curr);
        }
        return res;
    }
}
