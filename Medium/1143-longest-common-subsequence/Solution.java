/*
 * 1143. Longest Common Subsequence
 * Difficulty: Medium
 * Topics: String, Dynamic Programming, Longest Common Subsequence
 * Problem: https://leetcode.com/problems/longest-common-subsequence/
 * Accepted: 2026-11-13 | Runtime: 11 ms | Memory: 53.5 MB
 */

class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int len1=text1.length(),len2=text2.length();
        int[][] dp=new int[len1+1][len2+1];
        char[] s1=text1.toCharArray(),s2=text2.toCharArray();
        for(int i=1;i<=len1;i++){
            for(int j=1;j<=len2;j++)
                if(s1[i-1]==s2[j-1])
                    dp[i][j]=1+dp[i-1][j-1];
                else
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
        }
        return dp[len1][len2];
    }
}
