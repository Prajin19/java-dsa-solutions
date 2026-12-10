/*
 * 371. Sum of Two Integers
 * Difficulty: Medium
 * Topics: Math, Bit Manipulation
 * Problem: https://leetcode.com/problems/sum-of-two-integers/
 * Accepted: 2026-11-17 | Runtime: 0 ms | Memory: 41.8 MB
 */

class Solution {
    public int getSum(int a, int b) {
        while(b!=0){
            int sum=a^b;
            int carry=(a&b)<<1;
            a=sum;
            b=carry;
        }
        return a;
    }
}
