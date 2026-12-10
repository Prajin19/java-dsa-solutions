/*
 * 232. Implement Queue using Stacks
 * Difficulty: Easy
 * Topics: Stack, Design, Queue
 * Problem: https://leetcode.com/problems/implement-queue-using-stacks/
 * Accepted: 2026-11-11 | Runtime: 0 ms | Memory: 42.5 MB
 */

class MyQueue {
    private Stack<Integer> front,back;
    public MyQueue() {
        front=new Stack<>();
        back=new Stack<>();
    }
    
    public void push(int x) {
        front.push(x);
    }
    
    public int pop() {
        peek();
        return back.pop();
    }
    
    public int peek() {
        if(back.isEmpty()){
            while(!front.isEmpty())
                back.push(front.pop());
        }
        return back.peek();
    }
    
    public boolean empty() {
        return front.isEmpty()&&back.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */
