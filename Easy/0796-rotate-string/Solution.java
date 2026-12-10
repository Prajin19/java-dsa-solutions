/*
 * 796. Rotate String
 * Difficulty: Easy
 * Topics: String, String Matching
 * Problem: https://leetcode.com/problems/rotate-string/
 * Accepted: 2026-11-26 | Runtime: 2 ms | Memory: 42.8 MB
 */

class Solution {
    public boolean rotateString(String s, String goal) {
        if (s.length() != goal.length()) {
            return false;
        }
        return (s + s).contains(goal);
    }
}
