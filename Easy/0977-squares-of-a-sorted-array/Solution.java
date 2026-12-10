/*
 * 977. Squares of a Sorted Array
 * Difficulty: Easy
 * Topics: Array, Two Pointers, Sorting
 * Problem: https://leetcode.com/problems/squares-of-a-sorted-array/
 * Accepted: 2026-07-01 | Runtime: 1 ms | Memory: 47.2 MB
 */

class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] res=new int[nums.length];
        int l=0,r=nums.length-1;
        for(int i=nums.length-1;i>-1;i--){
            if(Math.abs(nums[l])>Math.abs(nums[r])){
                res[i]=nums[l]*nums[l];
                l++;
            }else{
                res[i]=nums[r]*nums[r];
                r--;
            }
        }
        return res;
    }
}
