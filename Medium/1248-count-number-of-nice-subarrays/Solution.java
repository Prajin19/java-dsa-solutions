/*
 * 1248. Count Number of Nice Subarrays
 * Difficulty: Medium
 * Topics: Array, Hash Table, Math, Sliding Window, Prefix Sum
 * Problem: https://leetcode.com/problems/count-number-of-nice-subarrays/
 * Accepted: 2026-11-30 | Runtime: 4 ms | Memory: 54.7 MB
 */

class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int t=0,n=nums.length,ans=0;
        int count[]=new int[n+1];
        count[0]=1;
        for(int num : nums){
            t+=num&1;
            if(t-k>=0){
                ans+=count[t-k];
            }
            count[t]++;
        }
        return ans;
    }
}
