/*
 * 33. Search in Rotated Sorted Array
 * Difficulty: Medium
 * Topics: Array, Binary Search
 * Problem: https://leetcode.com/problems/search-in-rotated-sorted-array/
 * Accepted: 2026-11-07 | Runtime: 0 ms | Memory: 42.8 MB
 */

class Solution {
    public int search(int[] nums, int target) {
        int l=0,r=nums.length-1;
        while(l<=r){
            int mid=(l+r)/2;
            if(nums[mid]==target)
                return mid;
            if(nums[l]<=nums[mid]){
                if(nums[l]<=target&&nums[mid]>target){
                    r=mid-1;
                }else
                    l=mid+1;
            }
            else{
                if(nums[r]>=target&&nums[mid]<target){
                    l=mid+1;
                }else
                    r=mid-1;
            }
        }
        return -1;
    }
}
