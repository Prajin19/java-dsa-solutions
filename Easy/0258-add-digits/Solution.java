/*
 * 258. Add Digits
 * Difficulty: Easy
 * Topics: Math, Simulation, Number Theory
 * Problem: https://leetcode.com/problems/add-digits/
 * Accepted: 2026-01-27 | Runtime: 1 ms | Memory: 42.6 MB
 */

class Solution {
    public int addDigits(int num) {
        return 1+(num-1)%9;
    }
}
