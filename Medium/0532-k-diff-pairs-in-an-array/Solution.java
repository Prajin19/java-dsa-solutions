/*
 * 532. K-diff Pairs in an Array
 * Difficulty: Medium
 * Topics: Array, Hash Table, Two Pointers, Binary Search, Sorting
 * Problem: https://leetcode.com/problems/k-diff-pairs-in-an-array/
 * Accepted: 2026-07-21 | Runtime: 69 ms | Memory: 46.8 MB
 */

class Solution {
    public int findPairs(int[] nums, int k) {
        Arrays.sort(nums);
        int res=0;
        for(int i=0;i<nums.length;i++){
            if(i>0&&nums[i]==nums[i-1])
            continue;
            for(int j=i+1;j<nums.length;j++){
                if(j>i+1&&nums[j]==nums[j-1])
                continue;
                if(Math.abs(nums[i]-nums[j])==k&&i!=j){
                    res++;
                    break;
                }
            }
        }
        return res;
    }
}
