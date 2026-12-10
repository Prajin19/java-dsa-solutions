/*
 * 798. Smallest Rotation with Highest Score
 * Difficulty: Hard
 * Topics: Array, Prefix Sum
 * Problem: https://leetcode.com/problems/smallest-rotation-with-highest-score/
 * Accepted: 2026-06-30 | Runtime: 7 ms | Memory: 77.3 MB
 */

class Solution {
    public int bestRotation(int[] nums) {
        int n=nums.length;
        int[] diff=new int[n];
        for(int i=0;i<n;i++){
            int lin=(i-nums[i]+1+n)%n;
            int rin=(i+1)%n;
            diff[lin]--;
            diff[rin]++;
            if (lin > rin) {
                diff[0]--;
            }
        }
        int score = 0;
        int maxScore = diff[0];
        int bestK = 0;
        for (int k = 0; k < n; k++) {
            score += diff[k];
            if (score > maxScore) {
                maxScore = score;
                bestK = k;
            }
        }
        return bestK;
    }
}
