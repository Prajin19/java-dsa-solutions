/*
 * 69. Sqrt(x)
 * Difficulty: Easy
 * Topics: Math, Binary Search, Newton's Method
 * Problem: https://leetcode.com/problems/sqrtx/
 * Accepted: 2026-11-30 | Runtime: 2 ms | Memory: 41.7 MB
 */

class Solution {
    public int mySqrt(int x) {
        if(x==0)
        return 0;
        long res=x;
        while(res*res>x){
            res=(res+x/res)/2;
        }
        return (int)res;
    }
}
