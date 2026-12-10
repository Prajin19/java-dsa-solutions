/*
 * 452. Minimum Number of Arrows to Burst Balloons
 * Difficulty: Medium
 * Topics: Array, Greedy, Sorting
 * Problem: https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/
 * Accepted: 2026-11-04 | Runtime: 52 ms | Memory: 95.1 MB
 */

class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points,(a,b)->Integer.compare(a[1],b[1]));
        long prev=Long.MIN_VALUE;
        int res=0;
        for(int[] p : points){
            if(prev<p[0]){
                prev=p[1];
                res++;
            }
        }
        return res;
    }
}
