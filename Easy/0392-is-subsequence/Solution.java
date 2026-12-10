/*
 * 392. Is Subsequence
 * Difficulty: Easy
 * Topics: Two Pointers, String, Dynamic Programming
 * Problem: https://leetcode.com/problems/is-subsequence/
 * Accepted: 2026-09-19 | Runtime: 1 ms | Memory: 42.6 MB
 */

class Solution {
    public boolean isSubsequence(String s, String t) {
        int s1=0,t1=0;
        if(s.length()==0)
            return true;
        if(t.length()==0)
            return false;
        while(t1<t.length()){
            if(s.charAt(s1)==t.charAt(t1)){
                s1++;
                t1++;
                if(s1==s.length())
                    return true;
            }
            else
                t1++;
        }
        return false;
    }
}
