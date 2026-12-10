/*
 * 27. Remove Element
 * Difficulty: Easy
 * Topics: Array, Two Pointers
 * Problem: https://leetcode.com/problems/remove-element/
 * Accepted: 2026-01-27 | Runtime: 0 ms | Memory: 43.6 MB
 */

class Solution {
    public int removeElement(int[] nums, int val) {
        int k=0;
        for(int num : nums){
            if(num!=val){
                nums[k]=num;
                k++;
            }
        }
        return k;
    }
}
