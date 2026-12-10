/*
 * 189. Rotate Array
 * Difficulty: Medium
 * Topics: Array, Math, Two Pointers
 * Problem: https://leetcode.com/problems/rotate-array/
 * Accepted: 2026-08-10 | Runtime: 0 ms | Memory: 61.4 MB
 */

class Solution {
    public void rotate(int[] nums, int k) {
        k=k%nums.length;
        reverse(nums,0,nums.length-1);
        reverse(nums,0,k-1);
        reverse(nums,k,nums.length-1);
    }
    private void reverse(int[] arr,int start,int end){
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
}
