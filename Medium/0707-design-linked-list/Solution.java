/*
 * 707. Design Linked List
 * Difficulty: Medium
 * Topics: Linked List, Design
 * Problem: https://leetcode.com/problems/design-linked-list/
 * Accepted: 2026-12-15 | Runtime: 7 ms | Memory: 46.6 MB
 */

class MyLinkedList {
    private static class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val=val;
        }
    }
    ListNode head,tail;
    int size=0;
    public MyLinkedList() {
        head=null;
        tail=null;
    }
    
    public int get(int index) {
        if(index<0||index>=size)
            return -1;
        ListNode temp=head;
        for(int i=0;i<index;i++){
            temp=temp.next;
        }
        return temp.val;
    }

    public ListNode getAt(int index) {
        if(index<0||index>=size)
            return null;
        ListNode temp=head;
        for(int i=0;i<index;i++){
            temp=temp.next;
        }
        return temp;
    }
    
    public void addAtHead(int val) {
        ListNode temp=new ListNode(val);
        temp.next=head;
        head=temp;
        if(size==0)
            tail=head;
        size++;
    }
    
    public void addAtTail(int val) {
        if(size==0)
            addAtHead(val);
        else{
            tail.next=new ListNode(val);
            tail=tail.next;
            size++;
        }
    }
    
    public void addAtIndex(int index, int val) {
        if(index<0||index>size)
            return;
        else if(index==0)
            addAtHead(val);
        else if(index==size)
            addAtTail(val);
        else{
            ListNode temp=new ListNode(val);
            ListNode prev=getAt(index-1);
            temp.next=prev.next;
            prev.next=temp;
            size++;
        }
    }
    
    public void deleteAtIndex(int index) {
    if(index < 0 || index >= size)
        return;

    if(index == 0) {
        head = head.next;
        size--;

        if(size == 0)
            tail = null;

        return;
    }

    ListNode prev = getAt(index - 1);
    prev.next = prev.next.next;

    if(index == size - 1)
        tail = prev;

    size--;
}
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */
