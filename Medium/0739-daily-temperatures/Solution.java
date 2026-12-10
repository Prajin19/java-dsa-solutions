/*
 * 739. Daily Temperatures
 * Difficulty: Medium
 * Topics: Array, Stack, Monotonic Stack
 * Problem: https://leetcode.com/problems/daily-temperatures/
 * Accepted: 2026-11-30 | Runtime: 24 ms | Memory: 103.6 MB
 */

class Solution {
    public int[] dailyTemperatures(int[] tem) {
        int n=tem.length;
        int[] res=new int[n];
        Deque<Integer> st=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty()&&tem[i]>tem[st.peek()]){
                int j=st.pop();
                res[j]=i-j;
            }
            st.push(i);
        }
        return res;
    }
}
