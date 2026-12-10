/*
 * 2413. Smallest Even Multiple
 * Difficulty: Easy
 * Topics: Math, Number Theory
 * Problem: https://leetcode.com/problems/smallest-even-multiple/
 * Accepted: 2026-11-16 | Runtime: 0 ms | Memory: 41.8 MB
 */

class Solution {
    public int smallestEvenMultiple(int n) {
        return n%2==0?n:n*2;
    }
}
