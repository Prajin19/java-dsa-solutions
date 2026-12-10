/*
 * 283. Move Zeroes
 * Difficulty: Easy
 * Topics: Array, Two Pointers
 * Problem: https://leetcode.com/problems/move-zeroes/
 * Accepted: 2026-06-30 | Runtime: 2 ms | Memory: 47.6 MB
 */

class Solution {
    public void moveZeroes(int[] nums) {
        int idx=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                nums[idx]=nums[i];
                idx++;
            }
        }
        for(int i=idx;i<nums.length;i++){
            nums[i]=0;
        }
    }
}
