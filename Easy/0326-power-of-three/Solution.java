/*
 * 326. Power of Three
 * Difficulty: Easy
 * Topics: Math, Recursion
 * Problem: https://leetcode.com/problems/power-of-three/
 * Accepted: 2026-11-18 | Runtime: 25 ms | Memory: 45.3 MB
 */

class Solution {
    public boolean isPowerOfThree(int n) {
        if(n<=0)
            return false;
        while(n%3==0){
            n/=3;
        }
        return n==1;
    }
}
