/*
 * 153. Find Minimum in Rotated Sorted Array
 * Difficulty: Medium
 * Topics: Array, Binary Search
 * Problem: https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/
 * Accepted: 2026-03-30 | Runtime: 0 ms | Memory: 43.5 MB
 */

class Solution {
    public int findMin(int[] nums) {
        for(int i=0;i<nums.length-1;i++){
            if(nums[i+1]<nums[i])
                return nums[i+1];
        }
        return nums[0];
    }
}
