/*
 * 225. Implement Stack using Queues
 * Difficulty: Easy
 * Topics: Stack, Design, Queue
 * Problem: https://leetcode.com/problems/implement-stack-using-queues/
 * Accepted: 2026-11-11 | Runtime: 1 ms | Memory: 42.5 MB
 */

class MyStack {
    Queue<Integer> q;
    public MyStack() {
        q=new LinkedList<>();
    }
    
    public void push(int x) {
        q.add(x);
        for(int i=1;i<q.size();i++){
            q.add(q.remove());
        }
    }
    
    public int pop() {
        return q.remove();
    }
    
    public int top() {
        return q.peek();
    }
    
    public boolean empty() {
        return q.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */
