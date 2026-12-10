/*
 * 5. Longest Palindromic Substring
 * Difficulty: Medium
 * Topics: Two Pointers, String, Dynamic Programming, Manacher
 * Problem: https://leetcode.com/problems/longest-palindromic-substring/
 * Accepted: 2026-11-20 | Runtime: 14 ms | Memory: 43 MB
 */

class Solution {
    public String longestPalindrome(String s) {
        if (s == null || s.length() < 1) return "";
        
        int start = 0, maxLen = 1;
        
        for (int i = 0; i < s.length(); i++) {
            int len1 = expandAroundCenter(s, i, i);
            int len2 = expandAroundCenter(s, i, i + 1);
            
            int currMax = Math.max(len1, len2);
            if (currMax > maxLen) {
                maxLen = currMax;
                start = i - (maxLen - 1) / 2;
            }
        }
        
        return s.substring(start, start + maxLen);
    }
    
    private int expandAroundCenter(String s, int l, int r) {
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            l--; 
            r++;
        }
        return r - l - 1;
    }
}
