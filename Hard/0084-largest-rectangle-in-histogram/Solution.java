/*
 * 84. Largest Rectangle in Histogram
 * Difficulty: Hard
 * Topics: Array, Stack, Monotonic Stack, Range Minimum/Maximum Query
 * Problem: https://leetcode.com/problems/largest-rectangle-in-histogram/
 * Accepted: 2026-12-07 | Runtime: 9 ms | Memory: 74.1 MB
 */

class Solution {
    public int largestRectangleArea(int[] heights) {
        if(heights==null||heights.length==0)
            return 0;
        int[] lessLeft=new int[heights.length],lessRight=new int[heights.length];
        lessLeft[0]=-1;
        lessRight[lessRight.length-1]=lessRight.length;
        for(int i=1;i<heights.length;i++){
            int p=i-1;
            while(p>=0&&heights[p]>=heights[i]){
                p=lessLeft[p];
            }
            lessLeft[i]=p;
        }
        for(int i=heights.length-2;i>=0;i--){
            int p=i+1;
            while(p<heights.length&&heights[p]>=heights[i]){
                p=lessRight[p];
            }
            lessRight[i]=p;
        }
        int res=0;
        for(int i=0;i<heights.length;i++){
            res=Math.max(res,heights[i]*(lessRight[i]-lessLeft[i]-1));
        }
        return res;
    }
}
