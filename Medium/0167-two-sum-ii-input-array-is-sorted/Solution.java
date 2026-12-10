/*
 * 167. Two Sum II - Input Array Is Sorted
 * Difficulty: Medium
 * Topics: Array, Two Pointers, Binary Search
 * Problem: https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
 * Accepted: 2026-09-09 | Runtime: 2 ms | Memory: 48.3 MB
 */

class Solution {
    public int[] twoSum(int[] nums, int target) {
        int l = 0, r = nums.length - 1;
	
	    while (nums[l] + nums[r] != target) {
		    if (nums[l] + nums[r] < target) 
                l++;
		    else 
                r--;
	}

	return new int[] {l+1, r+1};
    }
}
