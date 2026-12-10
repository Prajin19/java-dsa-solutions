/*
 * 740. Delete and Earn
 * Difficulty: Medium
 * Topics: Array, Hash Table, Dynamic Programming
 * Problem: https://leetcode.com/problems/delete-and-earn/
 * Accepted: 2026-11-12 | Runtime: 2 ms | Memory: 46.6 MB
 */

class Solution {
    public int deleteAndEarn(int[] nums) {
        if(nums.length<2)
            return nums[0];
        int max=Integer.MIN_VALUE;
        for(int num : nums)
            if(num>max)
                max=num;
        int[] arr=new int[max+1];
        for(int num : nums)
            arr[num]+=num;
        int[] dp=new int[max+1];
        dp[1]=arr[1];
        for(int i=2;i<dp.length;i++){
            dp[i]=Math.max(dp[i-2]+arr[i],dp[i-1]);
        }
        return dp[max];
    }
}
