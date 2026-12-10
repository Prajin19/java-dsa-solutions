/*
 * 19. Remove Nth Node From End of List
 * Difficulty: Medium
 * Topics: Linked List, Two Pointers
 * Problem: https://leetcode.com/problems/remove-nth-node-from-end-of-list/
 * Accepted: 2026-10-29 | Runtime: 0 ms | Memory: 42.8 MB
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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int l=0;
        ListNode dummy=head;
        while(dummy!=null){
            l++;
            dummy=dummy.next;
        }
        if(l==n)
        return head.next;
        dummy=head;
        for(int i=0;i<l-n-1;i++){
            dummy=dummy.next;
        }
        dummy.next=dummy.next.next;
        return head;
    }
}
