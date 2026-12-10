/*
 * 75. Sort Colors
 * Difficulty: Medium
 * Topics: Array, Two Pointers, Sorting, Quicksort, Bubble Sort
 * Problem: https://leetcode.com/problems/sort-colors/
 * Accepted: 2026-11-19 | Runtime: 0 ms | Memory: 43 MB
 */

class Solution {
    public void sortColors(int[] nums) {
        int low=0,mid=0,high=nums.length-1;
        while(mid<=high){
            if(nums[mid]==0){
                int temp=nums[low];
                nums[low++]=0;
                nums[mid++]=temp;
            }else if(nums[mid]==1){
                mid++;
            }else{
                int temp=nums[high];
                nums[high--]=2;
                nums[mid]=temp;
            }

        }
    }
}
