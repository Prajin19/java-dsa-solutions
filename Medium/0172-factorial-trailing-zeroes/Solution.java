/*
 * 172. Factorial Trailing Zeroes
 * Difficulty: Medium
 * Topics: Math
 * Problem: https://leetcode.com/problems/factorial-trailing-zeroes/
 * Accepted: 2026-11-09 | Runtime: 1 ms | Memory: 41.8 MB
 */

class Solution {
    public int trailingZeroes(int n) {
        int res=0,div=5;
        while(div<=n){
            res+=(n/div);
            div*=5;
        }
        return res;
    }
}
