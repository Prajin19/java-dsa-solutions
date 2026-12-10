/*
 * 1768. Merge Strings Alternately
 * Difficulty: Easy
 * Topics: Two Pointers, String
 * Problem: https://leetcode.com/problems/merge-strings-alternately/
 * Accepted: 2026-10-24 | Runtime: 1 ms | Memory: 42.6 MB
 */

class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder sb=new StringBuilder();
        int w1=0,w2=0;
        while(w1!=word1.length()&&w2!=word2.length()){
            sb.append(word1.charAt(w1++));
            sb.append(word2.charAt(w2++));
        }
        while(w1!=word1.length()){
            sb.append(word1.charAt(w1++));
        }
        while(w2!=word2.length()){
            sb.append(word2.charAt(w2++));
        }
        return sb.toString();
    }
}
