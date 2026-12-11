/*
 * 3983. Subsequence After One Replacement
 * Difficulty: Medium
 * Topics: Two Pointers, String
 * Problem: https://leetcode.com/problems/subsequence-after-one-replacement/
 * Accepted: 2026-12-11 | Runtime: 13 ms | Memory: 47.5 MB
 */

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int a = 0, b = 0, n = s.length();

        for (char c : t.toCharArray()) {
            if (c == s.charAt(a)) a++;
            a = Math.max(a, b + 1);
            if (c == s.charAt(b)) b++;
            if (a == n) return true;
        }

        return false;
    }
}
