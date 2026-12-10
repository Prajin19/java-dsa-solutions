/*
 * 1672. Richest Customer Wealth
 * Difficulty: Easy
 * Topics: Array, Matrix
 * Problem: https://leetcode.com/problems/richest-customer-wealth/
 * Accepted: 2026-02-03 | Runtime: 0 ms | Memory: 44.5 MB
 */

class Solution {
    public int maximumWealth(int[][] accounts) {
        int m=accounts.length,n=accounts[0].length,sum,res=0;
        for(int i=0;i<m;i++){
            sum=0;
            for(int j=0;j<n;j++){
                sum+=accounts[i][j];
            }
            res=Math.max(res,sum);
        }
        return res;
    }
}
