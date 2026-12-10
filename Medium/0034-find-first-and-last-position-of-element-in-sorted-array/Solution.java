/*
 * 34. Find First and Last Position of Element in Sorted Array
 * Difficulty: Medium
 * Topics: Array, Binary Search
 * Problem: https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
 * Accepted: 2026-12-04 | Runtime: 0 ms | Memory: 47.8 MB
 */

class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first=-1;
        int last=-1;
        int left=0;
        int right=nums.length-1;

        while(left <= right){
            int mid=(left+right)/2;
            if(nums[mid]==target){
                first=mid;
                right=mid-1;
            }
            else if(nums[mid]<target) {
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
    if(first==-1){
        return new int[]{-1,-1};
    }
    left=first;
    right=nums.length-1;

        while(left <= right){
            int mid=(left+right)/2;
            if(nums[mid]==target){
                last=mid;
                left=mid+1;
            }
            else if(nums[mid]<target) {
                left=mid+1;
            }
            else{
                right=mid-1;
            }
       }
    return new int[]{first,last};
    }

}
