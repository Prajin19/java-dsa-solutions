/*
 * 56. Merge Intervals
 * Difficulty: Medium
 * Topics: Array, Sorting, Quicksort
 * Problem: https://leetcode.com/problems/merge-intervals/
 * Accepted: 2026-11-07 | Runtime: 8 ms | Memory: 48 MB
 */

class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        List<int[]> res=new ArrayList<>();
        int prev=-1;
        for(int[] i: intervals){
            if(i[0]>prev){
                res.add(i);
                prev=i[1];
            }else{
                res.get(res.size()-1)[1]=Math.max(i[1],res.get(res.size()-1)[1]);
                prev=res.get(res.size()-1)[1];
            }
        }
        int i=0;
        int[][] result=new int[res.size()][2];
        for(int[] r : res){
            result[i++]=r;
        }
        return result;
    }
}
