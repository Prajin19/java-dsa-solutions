/*
 * 287. Find the Duplicate Number
 * Difficulty: Medium
 * Topics: Array, Two Pointers, Binary Search, Bit Manipulation, Pigeonhole Principle, Floyd's Cycle Finding Algorithm
 * Problem: https://leetcode.com/problems/find-the-duplicate-number/
 * Accepted: 2026-12-05 | Runtime: 2 ms | Memory: 81.1 MB
 */

class Solution {
    public int findDuplicate(int[] nums) {
        int[] res=new int[nums.length];
        for(int num : nums){
            res[num-1]++;
            if(res[num-1]>1)
                return num;
        }
        return -1;
    }
}
