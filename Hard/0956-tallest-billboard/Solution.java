/*
 * 956. Tallest Billboard
 * Difficulty: Hard
 * Topics: Array, Dynamic Programming, Meet in the Middle, Knapsack Problem, 0-1 Knapsack
 * Problem: https://leetcode.com/problems/tallest-billboard/
 * Accepted: 2026-12-02 | Runtime: 25 ms | Memory: 46.2 MB
 */

class Solution {
        public int tallestBillboard(int[] rods) {
        int[] dp = new int[5001];
        for (int d = 1; d < 5001; d++) dp[d] = -10000;
        for (int x : rods) {
            int[] cur = dp.clone();
            for (int d = 0; d + x < 5001; d++) {
                dp[d + x] = Math.max(dp[d + x], cur[d]);
                dp[Math.abs(d - x)] = Math.max(dp[Math.abs(d - x)], cur[d] + Math.min(d, x));
            }
        }
        return dp[0];
    }
    
}
