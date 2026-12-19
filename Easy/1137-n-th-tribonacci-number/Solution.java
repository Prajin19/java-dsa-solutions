/*
 * 1137. N-th Tribonacci Number
 * Difficulty: Easy
 * Topics: Math, Dynamic Programming, Memoization
 * Problem: https://leetcode.com/problems/n-th-tribonacci-number/
 * Accepted: 2026-12-19 | Runtime: 0 ms | Memory: 41.5 MB
 */

class Solution {
    public int tribonacci(int n) {
        if(n==0||n==1)
            return n;
        if(n==2)
            return 1;
        int a=0,b=1,c=1,res=0,i=2;
        while(i<n){
            res=a+b+c;
            a=b;
            b=c;
            c=res;
            i++;
        }
        return res;
    }
}
