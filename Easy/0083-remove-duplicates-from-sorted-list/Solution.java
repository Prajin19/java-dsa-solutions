/*
 * 83. Remove Duplicates from Sorted List
 * Difficulty: Easy
 * Topics: Linked List
 * Problem: https://leetcode.com/problems/remove-duplicates-from-sorted-list/
 * Accepted: 2026-11-30 | Runtime: 0 ms | Memory: 44.6 MB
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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode temp=head;
        if(head==null)
            return head;
        while(temp.next!=null){
            if(temp.next.val==temp.val){
                temp.next=temp.next.next;
            }else{
            temp=temp.next;
            }
        }
        return head;
    }
}
