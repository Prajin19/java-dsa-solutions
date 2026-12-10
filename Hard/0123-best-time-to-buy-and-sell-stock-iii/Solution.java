/*
 * 123. Best Time to Buy and Sell Stock III
 * Difficulty: Hard
 * Topics: Array, Dynamic Programming
 * Problem: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/
 * Accepted: 2026-11-30 | Runtime: 1 ms | Memory: 75.3 MB
 */

class Solution {
    public int maxProfit(int[] prices) {
        int s1=0,s2=0,b1=Integer.MIN_VALUE,b2=Integer.MIN_VALUE;
        for(int p : prices){
            b1=Math.max(b1,-p);
            s1=Math.max(s1,b1+p);
            b2=Math.max(b2,s1-p);
            s2=Math.max(s2,b2+p);
        }
        return s2;
    }
}
