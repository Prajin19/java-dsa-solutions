/*
 * 704. Binary Search
 * Difficulty: Easy
 * Topics: Array, Binary Search
 * Problem: https://leetcode.com/problems/binary-search/
 * Accepted: 2026-12-02 | Runtime: 0 ms | Memory: 48.2 MB
 */

class Solution {
    public int search(int[] nums, int target) {
        int l=0,r=nums.length-1;
        while(l<=r){
            int mid=(l+r)/2;
            if(nums[mid]==target){
                return mid;
            }
            if(nums[mid]<target){
                l=mid+1;
            }else{
                r=mid-1;
            }
        }
        return -1;
    }
}
