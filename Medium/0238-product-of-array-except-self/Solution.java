/*
 * 238. Product of Array Except Self
 * Difficulty: Medium
 * Topics: Array, Prefix Sum
 * Problem: https://leetcode.com/problems/product-of-array-except-self/
 * Accepted: 2026-11-09 | Runtime: 2 ms | Memory: 71.5 MB
 */

class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] res=new int[nums.length];
        int pro=1;
        for(int i=0;i<nums.length;i++){
            res[i]=pro;
            pro*=nums[i];
        }
        pro=1;
        for(int i=nums.length-1;i>=0;i--){
            res[i]*=pro;
            pro*=nums[i];
        }
        return res;
    }
}
