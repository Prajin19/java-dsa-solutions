/*
 * 1944. Number of Visible People in a Queue
 * Difficulty: Hard
 * Topics: Array, Stack, Monotonic Stack
 * Problem: https://leetcode.com/problems/number-of-visible-people-in-a-queue/
 * Accepted: 2026-02-28 | Runtime: 6 ms | Memory: 112.4 MB
 */

class Solution {
    public int[] canSeePersonsCount(int[] heights) {
        int n=heights.length;
        int[] result=new int[n];
        int[] stack=new int[n];
        int top=-1;
        for(int i=n-1;i>-1;i--){
            int curr=heights[i];
            int count=0;
            while(top>-1&&stack[top]<curr){
                count++;
                top--;
            }
            if(top>-1){
                count++;
            }
            result[i]=count;
            stack[++top]=curr;
        }
        return result;
    }
}
