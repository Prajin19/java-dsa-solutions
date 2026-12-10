/*
 * 91. Decode Ways
 * Difficulty: Medium
 * Topics: String, Dynamic Programming
 * Problem: https://leetcode.com/problems/decode-ways/
 * Accepted: 2026-11-12 | Runtime: 1 ms | Memory: 42.8 MB
 */

class Solution {
    public int numDecodings(String s) {
        if(s==null||s.length()==0||s.charAt(0)=='0')
            return 0;
        int n=s.length();
        int[] dp=new int[n+1];
        dp[0]=1;
        dp[1]=1;
        for(int i=2;i<=n;i++){
            int one=s.charAt(i-1)-'0',two=Integer.parseInt(s.substring(i-2,i));
            if(one!=0)
                dp[i]+=dp[i-1];
            if(two>9&&two<27)
                dp[i]+=dp[i-2];
        }
        return dp[n];
    }
}
