/*
 * 45. Jump Game II
 * Difficulty: Medium
 * Topics: Array, Dynamic Programming, Greedy
 * Problem: https://leetcode.com/problems/jump-game-ii/
 * Accepted: 2026-11-05 | Runtime: 2 ms | Memory: 46.4 MB
 */

class Solution {
    public int jump(int[] nums) {
        int n=nums.length;
        if(n<=1)
            return 0;
        int res=0,end=0,far=0;
        for(int i=0;i<n-1;i++){
            far=Math.max(far,i+nums[i]);
            if(i==end){
                res++;
                end=far;
                if(end>=n-1)
                    break;
            }
        }
        return res;
    }
}
