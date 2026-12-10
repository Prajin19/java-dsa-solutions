/*
 * 322. Coin Change
 * Difficulty: Medium
 * Topics: Array, Dynamic Programming, Breadth-First Search, Knapsack Problem, Complete Knapsack
 * Problem: https://leetcode.com/problems/coin-change/
 * Accepted: 2026-11-12 | Runtime: 19 ms | Memory: 45.7 MB
 */

class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp =new int[amount+1];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[0]=0;
        for(int i=1;i<=amount;i++){
            for(int c : coins){
                if(i-c>=0&&dp[i-c]!=Integer.MAX_VALUE)
                    dp[i]=Math.min(dp[i],dp[i-c]+1);
            }
        }
        return dp[amount]==Integer.MAX_VALUE?-1:dp[amount];
    }
}
