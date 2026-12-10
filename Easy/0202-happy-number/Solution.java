/*
 * 202. Happy Number
 * Difficulty: Easy
 * Topics: Hash Table, Math, Two Pointers, Floyd's Cycle Finding Algorithm
 * Problem: https://leetcode.com/problems/happy-number/
 * Accepted: 2026-12-04 | Runtime: 1 ms | Memory: 41.9 MB
 */

class Solution {
    public boolean isHappy(int n) {
        while(n!=1&&n!=4){
            int sum=0;
            while(n!=0){
                int d=n%10;
                sum+=(d*d);
                n/=10;
            }
            n=sum;
        }
        return n==1;
    }
}
