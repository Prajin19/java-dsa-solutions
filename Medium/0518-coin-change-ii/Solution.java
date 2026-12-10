/*
 * 518. Coin Change II
 * Difficulty: Medium
 * Topics: Array, Dynamic Programming, Knapsack Problem, Complete Knapsack
 * Problem: https://leetcode.com/problems/coin-change-ii/
 * Accepted: 2026-11-12 | Runtime: 7 ms | Memory: 42.4 MB
 */

class Solution {
    public int change(int amount, int[] coins) {
        int[] dp=new int[amount+1];
        dp[0]=1;
        for(int c : coins){
            for(int i=1;i<=amount;i++){
                if(i-c>=0)
                    dp[i]+=dp[i-c];
            }
        }
        return dp[amount];
    }
}
