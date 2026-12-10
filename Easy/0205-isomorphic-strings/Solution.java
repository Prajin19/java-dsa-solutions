/*
 * 205. Isomorphic Strings
 * Difficulty: Easy
 * Topics: Hash Table, String
 * Problem: https://leetcode.com/problems/isomorphic-strings/
 * Accepted: 2026-12-04 | Runtime: 6 ms | Memory: 43.5 MB
 */

class Solution {
    public boolean isIsomorphic(String s, String t) {
        int[] st=new int[256],ts=new int[256];
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i),d=t.charAt(i);
            if(st[c]!=ts[d])
                return false;
            st[c]=i+1;
            ts[d]=i+1;
        }
        return true;
    }
}
