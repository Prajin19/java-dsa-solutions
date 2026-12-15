/*
 * 647. Palindromic Substrings
 * Difficulty: Medium
 * Topics: Two Pointers, String, Dynamic Programming
 * Problem: https://leetcode.com/problems/palindromic-substrings/
 * Accepted: 2026-12-15 | Runtime: 5 ms | Memory: 42.5 MB
 */

class Solution {
    int count=0;
    public int countSubstrings(String s) {
        for(int i=0;i<s.length();i++){
            extendPalindrome(s,i,i);
            extendPalindrome(s,i,i+1);
        }
        return count;
    }
    private void extendPalindrome(String s,int start,int end){
        while(start>=0&&end<s.length()&&s.charAt(start)==s.charAt(end)){
            count++;
            start--;
            end++;
        }
    }
}
