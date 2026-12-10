/*
 * 1480. Running Sum of 1d Array
 * Difficulty: Easy
 * Topics: Array, Prefix Sum
 * Problem: https://leetcode.com/problems/running-sum-of-1d-array/
 * Accepted: 2026-01-29 | Runtime: 0 ms | Memory: 44.1 MB
 */

class Solution {
    public int[] runningSum(int[] nums) {
        int[] result=new int[nums.length];
        int sum=0,i=0;
        for(int num : nums){
            sum+=num;
            result[i]=sum;
            i++;
        }
        return result;
    }
}
