/*
 * 453. Minimum Moves to Equal Array Elements
 * Difficulty: Medium
 * Topics: Array, Math
 * Problem: https://leetcode.com/problems/minimum-moves-to-equal-array-elements/
 * Accepted: 2026-12-02 | Runtime: 2 ms | Memory: 46.9 MB
 */

class Solution {
    public int minMoves(int[] nums) {
        int min=nums[0],count=0;
        for(int i=1;i<nums.length;i++){
            min=Math.min(min,nums[i]);
        }
        for(int num : nums){
            count+=num-min;
        }
        return count;
    }
}
