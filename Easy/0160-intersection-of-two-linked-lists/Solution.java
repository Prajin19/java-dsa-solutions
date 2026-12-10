/*
 * 160. Intersection of Two Linked Lists
 * Difficulty: Easy
 * Topics: Hash Table, Linked List, Two Pointers
 * Problem: https://leetcode.com/problems/intersection-of-two-linked-lists/
 * Accepted: 2026-02-27 | Runtime: 1 ms | Memory: 52.9 MB
 */

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if(headA==null || headB==null)
            return null;
        ListNode a=headA,b=headB;
        while(a!=b){
            a=(a==null)?headB:a.next;
            b=(b==null)?headA:b.next;
        }
        return a;
    }
}
