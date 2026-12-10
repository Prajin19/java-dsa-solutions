/*
 * 509. Fibonacci Number
 * Difficulty: Easy
 * Topics: Math, Dynamic Programming, Recursion, Memoization
 * Problem: https://leetcode.com/problems/fibonacci-number/
 * Accepted: 2026-01-29 | Runtime: 0 ms | Memory: 42.4 MB
 */

class Solution {
    public int fib(int n) {
        if(n<=0)
        return 0;
        if(n==1)
        return 1;
        int prev=0;
        int curr=1;
        int next=0;
        for(int i=2;i<=n;i++){
            next=prev+curr;
            prev=curr;
            curr=next;
        }
        return curr;
    }
}
