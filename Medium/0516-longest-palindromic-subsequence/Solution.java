/*
 * 516. Longest Palindromic Subsequence
 * Difficulty: Medium
 * Topics: String, Dynamic Programming
 * Problem: https://leetcode.com/problems/longest-palindromic-subsequence/
 * Accepted: 2026-11-13 | Runtime: 18 ms | Memory: 63.5 MB
 */

class Solution {
    public int longestPalindromeSubseq(String s) {
        int n=s.length();
        int[][] dp=new int[n][n];
        char[] c=s.toCharArray();
        for(int i=n-1;i>=0;i--){
            dp[i][i]=1;
            for(int j=i+1;j<n;j++){
                if(c[i]==c[j])
                    dp[i][j]=2+dp[i+1][j-1];
                else
                    dp[i][j]=Math.max(dp[i+1][j],dp[i][j-1]);
            }
        }
        return dp[0][n-1];
    }
}
