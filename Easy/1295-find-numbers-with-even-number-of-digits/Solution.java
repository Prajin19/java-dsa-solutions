/*
 * 1295. Find Numbers with Even Number of Digits
 * Difficulty: Easy
 * Topics: Array, Math
 * Problem: https://leetcode.com/problems/find-numbers-with-even-number-of-digits/
 * Accepted: 2026-01-29 | Runtime: 1 ms | Memory: 44.6 MB
 */

class Solution {
    public int findNumbers(int[] nums) {
        int count=0,d;
        for(int num : nums){
            d=0;
            while(num>0){
                num/=10;
                d++;
            }
            if(d%2==0)
            count++;
        }
        return count;
    }
}
