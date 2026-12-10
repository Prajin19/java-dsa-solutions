/*
 * 942. DI String Match
 * Difficulty: Easy
 * Topics: Array, Two Pointers, String, Greedy
 * Problem: https://leetcode.com/problems/di-string-match/
 * Accepted: 2026-11-26 | Runtime: 2 ms | Memory: 46.3 MB
 */

class Solution {
    public int[] diStringMatch(String s) {
        int n=s.length();
        int[] perm=new int[n+1];
        int l=0,r=n;
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='I')
                perm[i]=l++;
            else
                perm[i]=r--;
        }
        perm[n]=l;
        return perm;
    }
}
