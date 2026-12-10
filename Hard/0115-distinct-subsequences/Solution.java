/*
 * 115. Distinct Subsequences
 * Difficulty: Hard
 * Topics: String, Dynamic Programming
 * Problem: https://leetcode.com/problems/distinct-subsequences/
 * Accepted: 2026-11-13 | Runtime: 11 ms | Memory: 53.7 MB
 */

class Solution {
    public int numDistinct(String s, String t) {
        int len1=s.length(),len2=t.length();
        int[][] dp=new int[len1+1][len2+1];
        for(int i=0;i<=len1;i++)
            dp[i][0]=1;
        char[] sa=s.toCharArray(),ta=t.toCharArray();
        for(int i=1;i<=len1;i++)
            for(int j=1;j<=len2;j++)
                if(sa[i-1]==ta[j-1])
                    dp[i][j]=dp[i-1][j-1]+dp[i-1][j];
                else
                dp[i][j]=dp[i-1][j];
        return dp[len1][len2];
    }
}
