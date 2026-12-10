/*
 * 1991. Find the Middle Index in Array
 * Difficulty: Easy
 * Topics: Array, Prefix Sum
 * Problem: https://leetcode.com/problems/find-the-middle-index-in-array/
 * Accepted: 2026-06-30 | Runtime: 0 ms | Memory: 43.7 MB
 */

class Solution {
    public int findMiddleIndex(int[] nums) {
        int sum=0;
        for(int num : nums){
            sum+=num;
        }
        int lsum=0;
        for(int i=0;i<nums.length;i++){
            sum-=nums[i];
            if(sum==lsum)
                return i;
            lsum+=nums[i];
        }
        return -1;
    }
}
