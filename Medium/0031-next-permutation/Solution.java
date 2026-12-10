/*
 * 31. Next Permutation
 * Difficulty: Medium
 * Topics: Array, Two Pointers
 * Problem: https://leetcode.com/problems/next-permutation/
 * Accepted: 2026-11-20 | Runtime: 0 ms | Memory: 44 MB
 */

class Solution {
    public void nextPermutation(int[] nums) {
        int pivot=-1,n=nums.length;
        for(int i=n-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                pivot=i;
                break;
            }
        }
        if(pivot==-1){
            reverse(nums,0,n-1);
            return;
        }
        for(int i=n-1;i>=0;i--){
            if(nums[i]>nums[pivot]){
                int temp=nums[i];
                nums[i]=nums[pivot];
                nums[pivot]=temp;
                break;
            }
        }
        reverse(nums,pivot+1,n-1);
    }
    private void reverse(int[] nums,int start,int end){
        while(start<end){
            int temp=nums[start];
            nums[start++]=nums[end];
            nums[end--]=temp;
        }
    }
}
