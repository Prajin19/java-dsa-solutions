/*
 * 1961. Check If String Is a Prefix of Array
 * Difficulty: Easy
 * Topics: Array, Two Pointers, String
 * Problem: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
 * Accepted: 2026-12-19 | Runtime: 1 ms | Memory: 42.6 MB
 */

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i=0;
        for(String word : words){
            if(!s.startsWith(word,i))
                return false;
            i+=word.length();
            if(i==s.length())
                return true;
        }
        return false;
    }
}
