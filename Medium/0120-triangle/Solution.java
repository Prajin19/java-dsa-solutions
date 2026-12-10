/*
 * 120. Triangle
 * Difficulty: Medium
 * Topics: Array, Dynamic Programming
 * Problem: https://leetcode.com/problems/triangle/
 * Accepted: 2026-12-08 | Runtime: 3 ms | Memory: 44.9 MB
 */

class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int row = triangle.size();
        int[] memo = new int[row];

        for (int i = 0; i < row; i++) {
            memo[i] = triangle.get(row - 1).get(i);
        }

        for (int r = row-2; r >= 0; r--) {
            for (int c = 0; c <= r; c++) {
                memo[c] = Math.min(memo[c], memo[c+1]) + triangle.get(r).get(c);
            }
        }

        return memo[0];        
    }
}
