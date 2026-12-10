/*
 * 28. Find the Index of the First Occurrence in a String
 * Difficulty: Easy
 * Topics: Two Pointers, String, String Matching, Z Algorithm, Knuth–Morris–Pratt Algorithm, Boyer–Moore String-Search Algorithm
 * Problem: https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/
 * Accepted: 2026-06-30 | Runtime: 1 ms | Memory: 43.1 MB
 */

class Solution {
    public int strStr(String haystack, String needle) {
        for(int i=0;i<=haystack.length()-needle.length();i++){
            if(haystack.substring(i,i+needle.length()).equals(needle)){
                return i;
            }
        }
        return -1;
    }
}
