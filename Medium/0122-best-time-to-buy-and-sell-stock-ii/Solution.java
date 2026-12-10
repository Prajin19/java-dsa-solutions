/*
 * 122. Best Time to Buy and Sell Stock II
 * Difficulty: Medium
 * Topics: Array, Dynamic Programming, Greedy
 * Problem: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/
 * Accepted: 2026-11-26 | Runtime: 0 ms | Memory: 46 MB
 */

class Solution {
    public int maxProfit(int[] prices) {
        int res=0;
        int buy=prices[0];
        for(int i=1;i<prices.length;i++){
            if(prices[i]>buy)
                res+=prices[i]-buy;
            buy=prices[i];
        }
        return res;
    }
}
