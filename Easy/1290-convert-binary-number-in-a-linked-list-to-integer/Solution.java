/*
 * 1290. Convert Binary Number in a Linked List to Integer
 * Difficulty: Easy
 * Topics: Linked List, Math
 * Problem: https://leetcode.com/problems/convert-binary-number-in-a-linked-list-to-integer/
 * Accepted: 2026-12-15 | Runtime: 0 ms | Memory: 42.4 MB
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
    int res=0;
    public int getDecimalValue(ListNode head) {
        getVal(head);
        return res;
    }
    private int getVal(ListNode head){
        if(head==null)
            return 0;
        int p=getVal(head.next);
        res+=head.val*Math.pow(2,p);
        return p+1;
    }
}
