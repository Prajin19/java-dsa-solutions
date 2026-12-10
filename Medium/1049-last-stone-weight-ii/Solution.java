/*
 * 1049. Last Stone Weight II
 * Difficulty: Medium
 * Topics: Array, Dynamic Programming, Knapsack Problem, 0-1 Knapsack
 * Problem: https://leetcode.com/problems/last-stone-weight-ii/
 * Accepted: 2026-11-25 | Runtime: 2 ms | Memory: 42 MB
 */

class Solution {
    public int lastStoneWeightII(int[] stones) {
        if(stones==null||stones.length==0)
            return 0;
        int sum=0;
        for(int s : stones)
            sum+=s;
        int target=sum/2;
        boolean[] dp=new boolean[target+1];
        dp[0]=true;
        for(int s : stones)
            for(int i=target;i>=s;i--)
                dp[i]|=dp[i-s];
        for(int i=target;i>=0;i--)
            if(dp[i])
                return sum-2*i;
        return 0;
    }
}
