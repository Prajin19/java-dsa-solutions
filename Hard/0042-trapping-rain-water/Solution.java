/*
 * 42. Trapping Rain Water
 * Difficulty: Hard
 * Topics: Array, Two Pointers, Dynamic Programming, Stack, Monotonic Stack
 * Problem: https://leetcode.com/problems/trapping-rain-water/
 * Accepted: 2026-01-30 | Runtime: 0 ms | Memory: 48 MB
 */

class Solution {
    public int trap(int[] height) {
        int left=0,right=height.length-1,maxLeft=0,maxRight=0,totalWater=0;
        while(left<right){
            if(height[left]<height[right]){
                if(height[left]>maxLeft){
                    maxLeft=height[left];
                }
                else{
                    totalWater+=maxLeft-height[left];
                }
                left++;
            }
            else{
                if(height[right]>maxRight){
                    maxRight=height[right];
                }
                else{
                    totalWater+=maxRight-height[right];
                }
                right--;
            }
        }
        return totalWater;
    }
}
