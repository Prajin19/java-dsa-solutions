/*
 * 506. Relative Ranks
 * Difficulty: Easy
 * Topics: Array, Sorting, Heap (Priority Queue)
 * Problem: https://leetcode.com/problems/relative-ranks/
 * Accepted: 2026-12-24 | Runtime: 11 ms | Memory: 47.1 MB
 */

class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) {
            idx[i] = i;
        }
        Arrays.sort(idx, (a, b) -> score[b] - score[a]);
        String[] res = new String[n];
        for (int i = 0; i < n; i++) {
            if (i == 0) res[idx[i]] = "Gold Medal";
            else if (i == 1) res[idx[i]] = "Silver Medal";
            else if (i == 2) res[idx[i]] = "Bronze Medal";
            else res[idx[i]] = String.valueOf(i + 1);
        }
        return res;
    }
}
