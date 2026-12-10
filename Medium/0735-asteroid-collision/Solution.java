/*
 * 735. Asteroid Collision
 * Difficulty: Medium
 * Topics: Array, Stack, Simulation
 * Problem: https://leetcode.com/problems/asteroid-collision/
 * Accepted: 2026-11-30 | Runtime: 5 ms | Memory: 46.6 MB
 */

class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st=new Stack<>();
        for(int a : asteroids){
            if(a>=0){
                st.push(a);
            }
            else{
                while(!st.isEmpty()&&st.peek()>0&&st.peek()<Math.abs(a)){
                    st.pop();
                }
                if(!st.isEmpty()&&st.peek()>Math.abs(a))
                    continue;
                else if(!st.isEmpty()&&st.peek()>0&&st.peek()==Math.abs(a)){
                    st.pop();
                    continue;
                }
                
                if(st.isEmpty()||st.peek()<0)
                    st.push(a);
            }
        }
        int[] res=new int[st.size()];
        for(int i=res.length-1;i>=0;i--)
            res[i]=st.pop();
        return res;
    }
}
