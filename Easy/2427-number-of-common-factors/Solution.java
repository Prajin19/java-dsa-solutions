/*
 * 2427. Number of Common Factors
 * Difficulty: Easy
 * Topics: Math, Enumeration, Number Theory, Euclidean Algorithm, Greatest Common Divisor
 * Problem: https://leetcode.com/problems/number-of-common-factors/
 * Accepted: 2026-11-16 | Runtime: 1 ms | Memory: 41.6 MB
 */

class Solution {
    public int commonFactors(int a, int b) {
        int f=1,res=0;
        for(int i=1;i<=Math.min(a,b);i++){
            if(a%i==0&&b%i==0)
                res++;
        }
        return res;
    }
}
