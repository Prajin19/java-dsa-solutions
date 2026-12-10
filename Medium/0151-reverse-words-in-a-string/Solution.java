/*
 * 151. Reverse Words in a String
 * Difficulty: Medium
 * Topics: Two Pointers, String
 * Problem: https://leetcode.com/problems/reverse-words-in-a-string/
 * Accepted: 2026-12-04 | Runtime: 8 ms | Memory: 43.7 MB
 */

class Solution {
    public String reverseWords(String s) {
        s=s.trim();
        String res[]=s.split("\\s+");
        int left=0,right=res.length-1;
        while(left<right){
            String temp=res[right];
            res[right--]=res[left];
            res[left++]=temp;
        }
        return String.join(" ",res);
    }
}
