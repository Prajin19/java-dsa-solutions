/*
 * 309. Best Time to Buy and Sell Stock with Cooldown
 * Difficulty: Medium
 * Topics: Array, Dynamic Programming
 * Problem: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/
 * Accepted: 2026-12-08 | Runtime: 1 ms | Memory: 43 MB
 */

class Solution {
    public int maxProfit(int[] prices) {
    int sell = 0, prev_sell = 0, buy = Integer.MIN_VALUE, prev_buy;
    for (int price : prices) {
        prev_buy = buy;
        buy = Math.max(prev_sell - price, prev_buy);
        prev_sell = sell;
        sell = Math.max(prev_buy + price, prev_sell);
    }
    return sell;
}
}
