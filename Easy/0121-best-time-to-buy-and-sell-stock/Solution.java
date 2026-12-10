/*
 * 121. Best Time to Buy and Sell Stock
 * Difficulty: Easy
 * Topics: Array, Dynamic Programming
 * Problem: https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 * Accepted: 2026-03-30 | Runtime: 1 ms | Memory: 94 MB
 */

class Solution {
    public int maxProfit(int[] prices) {
        int buy=prices[0];
        int profit=0;
        for(int i=1;i<prices.length;i++){
            if(prices[i]<buy)
                buy=prices[i];
            else{
                 if(prices[i]-buy>profit)
                    profit=prices[i]-buy;
            }  
        }
        return profit;
    }
}
