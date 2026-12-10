/*
 * 206. Reverse Linked List
 * Difficulty: Easy
 * Topics: Linked List, Recursion
 * Problem: https://leetcode.com/problems/reverse-linked-list/
 * Accepted: 2026-11-30 | Runtime: 0 ms | Memory: 43.8 MB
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
    public ListNode reverseList(ListNode head) {
        ListNode node=head,prev=null;
        while(node!=null){
            ListNode temp=node.next;
            node.next=prev;
            prev=node;
            node=temp;
        }
        return prev;
    }
}
