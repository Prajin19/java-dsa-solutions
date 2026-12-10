/*
 * 231. Power of Two
 * Difficulty: Easy
 * Topics: Math, Bit Manipulation, Recursion
 * Problem: https://leetcode.com/problems/power-of-two/
 * Accepted: 2026-01-27 | Runtime: 1 ms | Memory: 42.4 MB
 */

class Solution {
    public boolean isPowerOfTwo(int n) {
        boolean result=(n>0)&&Integer.bitCount(n)==1;
        return result;
    }
}
