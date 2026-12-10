/*
 * 150. Evaluate Reverse Polish Notation
 * Difficulty: Medium
 * Topics: Array, Math, Stack
 * Problem: https://leetcode.com/problems/evaluate-reverse-polish-notation/
 * Accepted: 2026-11-10 | Runtime: 6 ms | Memory: 44.1 MB
 */

class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Long> st=new Stack<>();
        for(int i=0;i<tokens.length;i++){
            if(tokens[i].length()==1&&tokens[i].charAt(0)<48){
                long b=st.pop(),a=st.pop();
                long ans=eval(a,b,tokens[i].charAt(0));
                st.push(ans);
            }else{
                st.push(Long.parseLong(tokens[i]));
            }
        }
        return st.pop().intValue();
    }
    long eval(long a,long b,char op){
        if(op=='+')
            return a+b;
        else if(op=='-')
            return a-b;
        else if(op=='*')
            return a*b;
        return a/b;
    }
}
