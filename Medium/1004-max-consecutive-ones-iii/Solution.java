/*
 * 1004. Max Consecutive Ones III
 * Difficulty: Medium
 * Topics: Array, Binary Search, Sliding Window, Prefix Sum
 * Problem: https://leetcode.com/problems/max-consecutive-ones-iii/
 * Accepted: 2026-11-28 | Runtime: 4 ms | Memory: 54.6 MB
 */

class Solution {
    public int longestOnes(int[] nums, int k) {
        int left=0,res=0,zeros=0;
        for(int right=0;right<nums.length;right++){
            if(nums[right]==0){
                zeros++;
            }
            while(zeros>k&&left<nums.length){
                if(nums[left]==0){
                    zeros--;
                }
                left++;
            }
            res=Math.max(res,right-left+1);
        }
        return res;
    }
}
