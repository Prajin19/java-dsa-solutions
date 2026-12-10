/*
 * 643. Maximum Average Subarray I
 * Difficulty: Easy
 * Topics: Array, Sliding Window
 * Problem: https://leetcode.com/problems/maximum-average-subarray-i/
 * Accepted: 2026-03-31 | Runtime: 3 ms | Memory: 69.8 MB
 */

class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum=0,maxSum;
        for(int i=0;i<k;i++)
            sum+=nums[i];
        maxSum=sum;
        for(int i=k;i<nums.length;i++){
            sum+=nums[i];
            sum-=nums[i-k];
            maxSum=Math.max(maxSum,sum);
        }
        return (double)maxSum/k;
    }
}
