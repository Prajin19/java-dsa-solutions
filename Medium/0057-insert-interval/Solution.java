/*
 * 57. Insert Interval
 * Difficulty: Medium
 * Topics: Array
 * Problem: https://leetcode.com/problems/insert-interval/
 * Accepted: 2026-11-04 | Runtime: 1 ms | Memory: 46.8 MB
 */

class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> res=new ArrayList<>();
        int s=newInterval[0],e=newInterval[1],i=0,n=intervals.length;
        while(i<n && intervals[i][1]<s)
            res.add(intervals[i++]);
        while(i<n && intervals[i][0]<=e){
            s=Math.min(s,intervals[i][0]);
            e=Math.max(e,intervals[i][1]);
            i++;
        }
        res.add(new int[]{s,e});
        while(i<n){
            res.add(intervals[i++]);
        }
        return res.toArray(new int[res.size()][]);
    }
}
