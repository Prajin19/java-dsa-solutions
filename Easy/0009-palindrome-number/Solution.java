/*
 * 9. Palindrome Number
 * Difficulty: Easy
 * Topics: Math
 * Problem: https://leetcode.com/problems/palindrome-number/
 * Accepted: 2026-01-31 | Runtime: 5 ms | Memory: 45.9 MB
 */

class Solution {
    public boolean isPalindrome(int x) {
        int dup=x,rev=0;
        while(dup>0){
            rev=(rev*10)+(dup%10);
            dup/=10;
        }
        return rev==x;
    }
}
