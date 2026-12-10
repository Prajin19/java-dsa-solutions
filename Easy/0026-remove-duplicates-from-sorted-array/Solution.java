/*
 * 26. Remove Duplicates from Sorted Array
 * Difficulty: Easy
 * Topics: Array, Two Pointers
 * Problem: https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 * Accepted: 2026-09-10 | Runtime: 1 ms | Memory: 46.7 MB
 */

class Solution {
    public int removeDuplicates(int[] nums) {
        int index=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]!=nums[i-1]){
                nums[index]=nums[i];
                index++;
            }
        }
        return index;
    }
}
