/*
 * 141. Linked List Cycle
 * Difficulty: Easy
 * Topics: Hash Table, Linked List, Two Pointers, Floyd's Cycle Finding Algorithm
 * Problem: https://leetcode.com/problems/linked-list-cycle/
 * Accepted: 2026-02-25 | Runtime: 0 ms | Memory: 46.8 MB
 */

/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode slow=head,fast=head;
        while(fast!=null&&fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast)
                return true;
        }
        return false;
    }
}
