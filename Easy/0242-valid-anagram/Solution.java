/*
 * 242. Valid Anagram
 * Difficulty: Easy
 * Topics: Hash Table, String, Sorting
 * Problem: https://leetcode.com/problems/valid-anagram/
 * Accepted: 2026-11-09 | Runtime: 2 ms | Memory: 44.3 MB
 */

class Solution {
    public boolean isAnagram(String s, String t) {
        int[] alpha=new int[26];
        if(s.length()<t.length()){
            String temp=t;
            t=s;
            s=temp;
        }
        for(char c : s.toCharArray())
            alpha[c-'a']++;
        for(char c : t.toCharArray())
            alpha[c-'a']--;
        for(int i=0;i<26;i++)
            if(alpha[i]>0)
                return false;
        return true;
    }
}
