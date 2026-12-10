/*
 * 11. Container With Most Water
 * Difficulty: Medium
 * Topics: Array, Two Pointers, Greedy
 * Problem: https://leetcode.com/problems/container-with-most-water/
 * Accepted: 2026-11-09 | Runtime: 4 ms | Memory: 76.8 MB
 */

class Solution {
    public int maxArea(int[] height) {
        int left=0,right=height.length-1,res=0;
        while(left<right){
            if(height[left]<=height[right]){
                res=Math.max(res,height[left]*(right-left));
                left++;
            }else{
                res=Math.max(res,height[right]*(right-left));
                right--;
            }
        }
        return res;
    }
}
