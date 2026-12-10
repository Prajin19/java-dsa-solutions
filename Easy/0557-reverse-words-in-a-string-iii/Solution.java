/*
 * 557. Reverse Words in a String III
 * Difficulty: Easy
 * Topics: Two Pointers, String
 * Problem: https://leetcode.com/problems/reverse-words-in-a-string-iii/
 * Accepted: 2026-02-02 | Runtime: 6 ms | Memory: 46.9 MB
 */

class Solution {
    public String reverseWords(String s) {
        String[] words=s.split(" ");
        int i=0;
        for(String word : words){
            words[i]=new StringBuilder(word).reverse().toString();
            i++;
        }
        return String.join(" ",words);
    }
}
