/*
 * 746. Min Cost Climbing Stairs
 * Difficulty: Easy
 * Topics: Array, Dynamic Programming
 * Problem: https://leetcode.com/problems/min-cost-climbing-stairs/
 * Accepted: 2026-11-05 | Runtime: 1 ms | Memory: 44 MB
 */

class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n=cost.length;
        int prev1=cost[1],prev2=cost[0];
        for(int i=2;i<n;i++){
            int curr=cost[i]+Math.min(prev1,prev2);
            prev2=prev1;
            prev1=curr;
        }
        return Math.min(prev1,prev2);
    }
}
