/*
 * 162. Find Peak Element
 * Difficulty: Medium
 * Topics: Array, Binary Search
 * Problem: https://leetcode.com/problems/find-peak-element/
 * Accepted: 2026-11-09 | Runtime: 0 ms | Memory: 43.3 MB
 */

class Solution {
    public int findPeakElement(int[] nums) {
        int l=0,r=nums.length-1;
        while(l<r){
            int mid=(l+r)/2;
            if(nums[mid]<nums[mid+1]){
                l=mid+1;
            }else{
                r=mid;
            }
        }
        return l;
    }
}
