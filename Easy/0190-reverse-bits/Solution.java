/*
 * 190. Reverse Bits
 * Difficulty: Easy
 * Topics: Divide and Conquer, Bit Manipulation
 * Problem: https://leetcode.com/problems/reverse-bits/
 * Accepted: 2026-11-17 | Runtime: 1 ms | Memory: 42.1 MB
 */

class Solution {
    public int reverseBits(int n) {
        int res=0;
        for(int i=0;i<32;i++){
            res=(res<<1)|(n&1);
            n>>>=1;
        }
        return res;
    }
}
