/*
 * 191. Number of 1 Bits
 * Difficulty: Easy
 * Topics: Divide and Conquer, Bit Manipulation
 * Problem: https://leetcode.com/problems/number-of-1-bits/
 * Accepted: 2026-11-09 | Runtime: 1 ms | Memory: 41.7 MB
 */

class Solution {
    public int hammingWeight(int n) {
        int count=0;
        while(n!=0){
            n=n&(n-1);
            count++;
        }
        return count;
    }
}
