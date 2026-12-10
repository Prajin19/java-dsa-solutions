/*
 * 70. Climbing Stairs
 * Difficulty: Easy
 * Topics: Math, Dynamic Programming, Memoization
 * Problem: https://leetcode.com/problems/climbing-stairs/
 * Accepted: 2026-08-21 | Runtime: 0 ms | Memory: 41.8 MB
 */

class Solution {
    public int climbStairs(int n) {
        int[] dp=new int[n+1];
        dp[0]=1;
        dp[1]=1;
        for(int i=2;i<=n;i++)
            dp[i]=dp[i-1]+dp[i-2];
        return dp[n];
    }
}
