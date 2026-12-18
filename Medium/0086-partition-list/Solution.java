/*
 * 86. Partition List
 * Difficulty: Medium
 * Topics: Linked List, Two Pointers
 * Problem: https://leetcode.com/problems/partition-list/
 * Accepted: 2026-12-18 | Runtime: 1 ms | Memory: 43.4 MB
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
    public ListNode partition(ListNode head, int x) {
        ListNode dummy=new ListNode(0),dummyHead=dummy;
        ListNode second=new ListNode(0),temp=head,secondHead=second;
        while(temp!=null){
            if(temp.val<x){
                dummy.next=new ListNode(temp.val);
                dummy=dummy.next;
            }else{
                second.next=new ListNode(temp.val);
                second=second.next;
            }
            temp=temp.next;
        }
        dummy.next=secondHead.next;
        return dummyHead.next;
    }
}
