/*
 * 674. Longest Continuous Increasing Subsequence
 * Difficulty: Easy
 * Topics: Array
 * Problem: https://leetcode.com/problems/longest-continuous-increasing-subsequence/
 * Accepted: 2026-12-04 | Runtime: 1 ms | Memory: 46.2 MB
 */

class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int res=1,curr=1,prev=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]>prev){
                curr++;
                res=Math.max(res,curr);
                prev=nums[i];
            }else{
                curr=1;
                prev=nums[i];
            }
        }
        return res;
    }
}
