/*
 * 139. Word Break
 * Difficulty: Medium
 * Topics: Array, Hash Table, String, Dynamic Programming, Trie, Memoization, Brute-Force Search
 * Problem: https://leetcode.com/problems/word-break/
 * Accepted: 2026-11-07 | Runtime: 1 ms | Memory: 42.4 MB
 */

class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        int n=s.length(),maxLength=0;
        boolean[] dp=new boolean[n+1];
        for(String w : wordDict){
            maxLength=Math.max(w.length(),maxLength);
        }
        dp[0]=true;
        for(int i=1;i<=n;i++){
            for(int j=i-1;j>=Math.max(0,i-maxLength-1);j--){
                if(dp[j]&&wordDict.contains(s.substring(j,i))){
                    dp[i]=true;
                    break;
                }
            }
        }
        return dp[n];
    }
}
