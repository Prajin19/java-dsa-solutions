/*
 * 209. Minimum Size Subarray Sum
 * Difficulty: Medium
 * Topics: Array, Binary Search, Sliding Window, Prefix Sum
 * Problem: https://leetcode.com/problems/minimum-size-subarray-sum/
 * Accepted: 2026-12-04 | Runtime: 1 ms | Memory: 68.7 MB
 */

class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int res=Integer.MAX_VALUE,sum=0,left=0;
        for(int right=0;right<nums.length;right++){
            sum+=nums[right];
            while(sum>=target&&left<nums.length){
                res=Math.min(res,right-left+1);
                sum-=nums[left];
                left++;
            }
        }
        return res==Integer.MAX_VALUE?0:res;
    }
}
