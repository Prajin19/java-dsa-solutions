/*
 * 1984. Minimum Difference Between Highest and Lowest of K Scores
 * Difficulty: Easy
 * Topics: Array, Sliding Window, Sorting
 * Problem: https://leetcode.com/problems/minimum-difference-between-highest-and-lowest-of-k-scores/
 * Accepted: 2026-12-04 | Runtime: 8 ms | Memory: 46 MB
 */

class Solution {
    public int minimumDifference(int[] nums, int k) {
        int n=nums.length;
        Arrays.sort(nums);
        int ans=nums[k-1]-nums[0];
        for(int i=0;i+k<=n;i++){
            ans=Math.min(ans,nums[i+k-1]-nums[i]);
        }
        return ans;
    }
}
