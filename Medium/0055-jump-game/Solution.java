/*
 * 55. Jump Game
 * Difficulty: Medium
 * Topics: Array, Dynamic Programming, Greedy
 * Problem: https://leetcode.com/problems/jump-game/
 * Accepted: 2026-11-05 | Runtime: 2 ms | Memory: 47.4 MB
 */

class Solution {
    public boolean canJump(int[] nums) {
        int goal=nums.length-1;
        for(int i=goal-1;i>=0;i--){
            if(i+nums[i]>=goal)
                goal=i;
        }
        return goal==0;
    }
}
