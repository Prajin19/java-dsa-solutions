/*
 * 268. Missing Number
 * Difficulty: Easy
 * Topics: Array, Hash Table, Math, Binary Search, Bit Manipulation, Sorting
 * Problem: https://leetcode.com/problems/missing-number/
 * Accepted: 2026-11-09 | Runtime: 0 ms | Memory: 46.5 MB
 */

class Solution {
    public int missingNumber(int[] nums) {
        int ans=0;
        for(int i=1;i<=nums.length;i++)
            ans^=i;
        for(int num: nums)
            ans^=num;
        return ans;
    }
}
