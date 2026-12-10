/*
 * 1732. Find the Highest Altitude
 * Difficulty: Easy
 * Topics: Array, Prefix Sum
 * Problem: https://leetcode.com/problems/find-the-highest-altitude/
 * Accepted: 2026-10-24 | Runtime: 0 ms | Memory: 42.5 MB
 */

class Solution {
    public int largestAltitude(int[] gain) {
        int[] alt=new int[gain.length+1];
        int i=1;
        for(int g : gain){
            alt[i++]=alt[i-2]+g;
        }
        int max=Integer.MIN_VALUE;
        for(int a : alt)
            max=Math.max(a,max);
        return max;
    }
}
