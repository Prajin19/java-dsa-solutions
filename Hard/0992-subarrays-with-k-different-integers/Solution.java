/*
 * 992. Subarrays with K Different Integers
 * Difficulty: Hard
 * Topics: Array, Hash Table, Sliding Window, Counting
 * Problem: https://leetcode.com/problems/subarrays-with-k-different-integers/
 * Accepted: 2026-12-07 | Runtime: 6 ms | Memory: 48.3 MB
 */

class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums,k)-atMost(nums,k-1);
    }
    private int atMost(int[] nums,int k){
        int left=0,count=0;
        int[] freq=new int[nums.length+1];
        for(int right=0;right<nums.length;right++){
            if(freq[nums[right]]==0)
                k--;
            freq[nums[right]]++;
            while(k<0){
                freq[nums[left]]--;
                if(freq[nums[left]]==0)
                    k++;
                left++;
            }
            count+=right-left+1;
        }
        return count;
    }
}
