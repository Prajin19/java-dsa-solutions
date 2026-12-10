/*
 * 1679. Max Number of K-Sum Pairs
 * Difficulty: Medium
 * Topics: Array, Hash Table, Two Pointers, Sorting
 * Problem: https://leetcode.com/problems/max-number-of-k-sum-pairs/
 * Accepted: 2026-12-02 | Runtime: 23 ms | Memory: 68.8 MB
 */

class Solution {
    public int maxOperations(int[] nums, int k) {
        Arrays.sort(nums);
        int left=0,right=nums.length-1,count=0;
        while(left<right){
            int sum=nums[left]+nums[right];
            if(sum==k){
                count++;
                left++;
                right--;
            }else if(sum>k){
                right--;
            }else{
                left++;
            }
        }
        return count;
    }
}
