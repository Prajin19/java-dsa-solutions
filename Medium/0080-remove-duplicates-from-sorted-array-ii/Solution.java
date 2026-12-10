/*
 * 80. Remove Duplicates from Sorted Array II
 * Difficulty: Medium
 * Topics: Array, Two Pointers
 * Problem: https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/
 * Accepted: 2026-12-03 | Runtime: 0 ms | Memory: 48.7 MB
 */

class Solution {
    public int removeDuplicates(int[] nums) {
        int k=2;
        for(int i=2;i<nums.length;i++){
            if(nums[i]!=nums[k-2]){
                nums[k++]=nums[i];
            }
        }
        return k;
    }
}
