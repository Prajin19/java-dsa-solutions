/*
 * 1662. Check If Two String Arrays are Equivalent
 * Difficulty: Easy
 * Topics: Array, String
 * Problem: https://leetcode.com/problems/check-if-two-string-arrays-are-equivalent/
 * Accepted: 2026-06-30 | Runtime: 1 ms | Memory: 43.5 MB
 */

class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        StringBuilder b1=new StringBuilder();
        StringBuilder b2=new StringBuilder();
        for(String s : word1){
           b1.append(s);
        }
        for(String s : word2){
           b2.append(s);
        }
        return b1.toString().equals(b2.toString());
    }
}
