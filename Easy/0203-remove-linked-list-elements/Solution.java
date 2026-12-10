/*
 * 203. Remove Linked List Elements
 * Difficulty: Easy
 * Topics: Linked List, Recursion
 * Problem: https://leetcode.com/problems/remove-linked-list-elements/
 * Accepted: 2026-02-19 | Runtime: 1 ms | Memory: 47.5 MB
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
    public ListNode removeElements(ListNode head, int val) {
        ListNode dummy=new ListNode(0);
        dummy.next=head;
        ListNode temp=dummy;
        while(temp.next!=null){
            if(temp.next.val==val){
                temp.next=temp.next.next;
            }else{
                temp=temp.next;
            }
        }
        return dummy.next;
    }
}
