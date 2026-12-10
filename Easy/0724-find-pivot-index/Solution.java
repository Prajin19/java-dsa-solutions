/*
 * 724. Find Pivot Index
 * Difficulty: Easy
 * Topics: Array, Prefix Sum
 * Problem: https://leetcode.com/problems/find-pivot-index/
 * Accepted: 2026-06-30 | Runtime: 1 ms | Memory: 47.4 MB
 */

class Solution {
    public int pivotIndex(int[] nums) {
        int rsum=0;
        for(int num : nums){
            rsum+=num;
        }
        int lsum=0;
        for(int i=0;i<nums.length;i++){
            rsum-=nums[i];
            if(rsum==lsum)
                return i; 
            lsum+=nums[i];   
        }
        return -1;
    }
}
