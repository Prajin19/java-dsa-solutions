/*
 * 2498. Frog Jump II
 * Difficulty: Medium
 * Topics: Array, Binary Search, Greedy
 * Problem: https://leetcode.com/problems/frog-jump-ii/
 * Accepted: 2026-11-06 | Runtime: 3 ms | Memory: 82.9 MB
 */

class Solution {
    public int maxJump(int[] stones) {
        int res=stones[1]-stones[0],n=stones.length;
        for(int i=2;i<n;i++)
            res=Math.max(res,stones[i]-stones[i-2]);
        return res;
    }
}
