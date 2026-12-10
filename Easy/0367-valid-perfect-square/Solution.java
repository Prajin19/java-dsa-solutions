/*
 * 367. Valid Perfect Square
 * Difficulty: Easy
 * Topics: Math, Binary Search
 * Problem: https://leetcode.com/problems/valid-perfect-square/
 * Accepted: 2025-03-14 | Runtime: 0 ms | Memory: 40.4 MB
 */

class Solution {
    public boolean isPerfectSquare(int num) {
        int l = 1, r = num;
        while (l < r) {
            int mid = (l + r) >>> 1;
            if (1L * mid * mid >= num) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l * l == num;
    }
}
