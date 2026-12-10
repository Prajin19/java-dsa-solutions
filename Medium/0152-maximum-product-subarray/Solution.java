/*
 * 152. Maximum Product Subarray
 * Difficulty: Medium
 * Topics: Array, Dynamic Programming
 * Problem: https://leetcode.com/problems/maximum-product-subarray/
 * Accepted: 2026-11-12 | Runtime: 2 ms | Memory: 47.2 MB
 */

class Solution {
    public int maxProduct(int[] nums) {
        int max=nums[0],min=nums[0],res=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]<0){
                int temp=max;
                max=min;
                min=temp;
            }
            max=Math.max(nums[i],max*nums[i]);
            min=Math.min(nums[i],min*nums[i]);
            res=Math.max(res,max);
        }
        return res;
    }
}
