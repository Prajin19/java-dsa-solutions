/*
 * 876. Middle of the Linked List
 * Difficulty: Easy
 * Topics: Linked List, Two Pointers
 * Problem: https://leetcode.com/problems/middle-of-the-linked-list/
 * Accepted: 2026-02-19 | Runtime: 0 ms | Memory: 43.1 MB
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
    public ListNode middleNode(ListNode head) {
        ListNode slow=head,fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
}
