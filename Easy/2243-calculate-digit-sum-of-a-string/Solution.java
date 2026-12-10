/*
 * 2243. Calculate Digit Sum of a String
 * Difficulty: Easy
 * Topics: String, Simulation
 * Problem: https://leetcode.com/problems/calculate-digit-sum-of-a-string/
 * Accepted: 2026-11-17 | Runtime: 4 ms | Memory: 42.6 MB
 */

class Solution {
    public String digitSum(String s, int k) {
        while (s.length() > k) {
            StringBuilder next = new StringBuilder();
            for (int i = 0; i < s.length(); i += k)
                next.append(s.substring(i, Math.min(i + k, s.length())).chars().map(d -> d - '0').sum());  // the digit sum of one group
            s = next.toString();
        }
        return s;
    }
}
