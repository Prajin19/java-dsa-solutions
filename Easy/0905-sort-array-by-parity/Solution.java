/*
 * 905. Sort Array By Parity
 * Difficulty: Easy
 * Topics: Array, Two Pointers, Sorting
 * Problem: https://leetcode.com/problems/sort-array-by-parity/
 * Accepted: 2026-12-04 | Runtime: 1 ms | Memory: 46.5 MB
 */

class Solution {
    public int[] sortArrayByParity(int[] nums) {
       int i = 0;
       int j = nums.length - 1;

       while(i<j){
        if(nums[i] % 2 == 0){
            i++;
        }
        else if(nums[j] % 2 != 0){
            j--;
        }
        else{
            int t = nums[i];
            nums[i] = nums[j];
            nums[j] = t;
        }
       } 
       return nums;
    }
}
