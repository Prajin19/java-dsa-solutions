/*
 * 61. Rotate List
 * Difficulty: Medium
 * Topics: Linked List, Two Pointers
 * Problem: https://leetcode.com/problems/rotate-list/
 * Accepted: 2026-02-27 | Runtime: 0 ms | Memory: 44.5 MB
 */

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null||head.next==null||k==0)
            return head;
        ListNode tail=head;
        int length=1;
        while(tail.next!=null){
            tail=tail.next;
            length++;
        }
        k%=length;
        if(k==0)
            return head;
        tail.next=head;
        int stepsToNewTail=length-k;
        ListNode newTail=head,newHead;
        for(int i=1;i<stepsToNewTail;i++){
            newTail=newTail.next;
        }
        newHead=newTail.next;
        newTail.next=null;
        return newHead;
    }
}
