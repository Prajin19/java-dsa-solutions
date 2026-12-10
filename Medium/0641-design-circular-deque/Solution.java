/*
 * 641. Design Circular Deque
 * Difficulty: Medium
 * Topics: Array, Linked List, Design, Queue
 * Problem: https://leetcode.com/problems/design-circular-deque/
 * Accepted: 2026-03-10 | Runtime: 5 ms | Memory: 46.6 MB
 */

class MyCircularDeque {
    int[] d;
    int front,back,size,capacity;
    public MyCircularDeque(int k) {
        d=new int[k];
        front=0;back=-1;size=0;capacity=k;
    }
    
    public boolean insertFront(int value) {
        if(isFull())
            return false;
        if(isEmpty())
            front=back=0;
        else
            front=(front-1+capacity)%capacity;
        d[front]=value;
        size++;
        return true;
    }
    
    public boolean insertLast(int value) {
        if(isFull())
            return false;
        if(isEmpty())
            front=back=0;
        else
            back=(back+1)%capacity;
        d[back]=value;
        size++;
        return true;
    }
    
    public boolean deleteFront() {
        if(isEmpty())
            return false;
        front=(front+1)%capacity;
        size--;
        return true;
    }
    
    public boolean deleteLast() {
        if(isEmpty())
            return false;
        back=(back-1+capacity)%capacity;
        size--;
        return true;
    }
    
    public int getFront() {
        if(isEmpty())
            return -1;
        return d[front];
    }
    
    public int getRear() {
        if(isEmpty())
            return -1;
        return d[back];
    }
    
    public boolean isEmpty() {
        return size==0;
        
    }
    
    public boolean isFull() {
        return size==capacity;
    }
}

/**
 * Your MyCircularDeque object will be instantiated and called as such:
 * MyCircularDeque obj = new MyCircularDeque(k);
 * boolean param_1 = obj.insertFront(value);
 * boolean param_2 = obj.insertLast(value);
 * boolean param_3 = obj.deleteFront();
 * boolean param_4 = obj.deleteLast();
 * int param_5 = obj.getFront();
 * int param_6 = obj.getRear();
 * boolean param_7 = obj.isEmpty();
 * boolean param_8 = obj.isFull();
 */
