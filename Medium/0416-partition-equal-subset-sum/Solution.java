/*
 * 416. Partition Equal Subset Sum
 * Difficulty: Medium
 * Topics: Array, Dynamic Programming, Knapsack Problem, 0-1 Knapsack
 * Problem: https://leetcode.com/problems/partition-equal-subset-sum/
 * Accepted: 2026-11-12 | Runtime: 27 ms | Memory: 43.3 MB
 */

class Solution {
    public boolean canPartition(int[] nums) {
        int sum=0;
        for(int num : nums)
            sum+=num;
        if(sum%2!=0)
            return false;
        int target=sum/2;
        boolean[] dp=new boolean[target+1];
        dp[0]=true;
        for(int num : nums){
            for(int curr=target;curr>=num;curr--){
                dp[curr]=dp[curr]||dp[curr-num];
                if(dp[target])
                    return true;
            }
        }
        return dp[target];
    }
}
