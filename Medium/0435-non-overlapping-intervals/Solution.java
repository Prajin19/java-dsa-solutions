/*
 * 435. Non-overlapping Intervals
 * Difficulty: Medium
 * Topics: Array, Dynamic Programming, Greedy, Sorting
 * Problem: https://leetcode.com/problems/non-overlapping-intervals/
 * Accepted: 2026-11-04 | Runtime: 48 ms | Memory: 115.1 MB
 */

class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[1],b[1]));
        int res=0;
        long end=Integer.MIN_VALUE;
        for(int[] i : intervals){
            if(end<=i[0])
                end=i[1];
            else
                res++;
        }
        return res;
    }
}
