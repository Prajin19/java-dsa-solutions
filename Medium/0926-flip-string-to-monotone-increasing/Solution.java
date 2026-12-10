/*
 * 926. Flip String to Monotone Increasing
 * Difficulty: Medium
 * Topics: String, Dynamic Programming
 * Problem: https://leetcode.com/problems/flip-string-to-monotone-increasing/
 * Accepted: 2026-12-06 | Runtime: 11 ms | Memory: 46.7 MB
 */

class Solution {
    public int minFlipsMonoIncr(String s) {
        char[] sa=s.toCharArray();
        int ones=0,zeros=0;
        for(char ch : sa)
            if(ch=='0')
                zeros++;
        int op=zeros;
        for(char ch : sa){
            if(ch=='0')
                zeros--;
            else
                ones++;
            op=Math.min(op,zeros+ones);
        }
        return op;
    }
}
