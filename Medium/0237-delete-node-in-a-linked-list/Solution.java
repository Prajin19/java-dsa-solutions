/*
 * 237. Delete Node in a Linked List
 * Difficulty: Medium
 * Topics: Linked List
 * Problem: https://leetcode.com/problems/delete-node-in-a-linked-list/
 * Accepted: 2026-11-30 | Runtime: 0 ms | Memory: 44.4 MB
 */

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) { val = x; }
 * }
 */
class Solution {
    public void deleteNode(ListNode node) {
        node.val=node.next.val;
        node.next=node.next.next;
    }
}
