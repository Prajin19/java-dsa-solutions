/*
 * 344. Reverse String
 * Difficulty: Easy
 * Topics: Two Pointers, String
 * Problem: https://leetcode.com/problems/reverse-string/
 * Accepted: 2026-06-30 | Runtime: 0 ms | Memory: 48.2 MB
 */

class Solution {
    public void reverseString(char[] s) {
        char temp;
        int n=s.length;
        for(int i=0;i<n/2;i++){
            temp=s[i];
            s[i]=s[n-i-1];
            s[n-i-1]=temp;
        }
    }
}
