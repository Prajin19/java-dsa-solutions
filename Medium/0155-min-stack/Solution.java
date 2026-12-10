/*
 * 155. Min Stack
 * Difficulty: Medium
 * Topics: Stack, Design
 * Problem: https://leetcode.com/problems/min-stack/
 * Accepted: 2026-11-10 | Runtime: 31 ms | Memory: 99.6 MB
 */

class MinStack {
    int min=Integer.MAX_VALUE;
    Stack<Integer> st;
    public MinStack() {
        st=new Stack<>();
    }
    
    public void push(int value) {
        if(value<=min){
            st.push(min);
            min=value;
        }
        st.push(value);

    }
    
    public void pop() {
        if(st.pop()==min)
            min=st.pop();
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return min;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */
