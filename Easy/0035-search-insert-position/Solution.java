/*
 * 35. Search Insert Position
 * Difficulty: Easy
 * Topics: Array, Binary Search
 * Problem: https://leetcode.com/problems/search-insert-position/
 * Accepted: 2026-02-03 | Runtime: 0 ms | Memory: 45.1 MB
 */

class Solution {
    public int searchInsert(int[] nums, int target) {
        int left=0,mid,right=nums.length-1;
        while(left<=right){
            mid=left+(right-left)/2;
            if(nums[mid]==target)
                return mid;
            else if(target<nums[mid])
                right=mid-1;
            else
                left=mid+1;
        }
        return left;
    }
}
