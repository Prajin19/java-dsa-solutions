/*
 * 25. Reverse Nodes in k-Group
 * Difficulty: Hard
 * Topics: Linked List, Recursion
 * Problem: https://leetcode.com/problems/reverse-nodes-in-k-group/
 * Accepted: 2026-02-25 | Runtime: 0 ms | Memory: 46.6 MB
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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp=head;
        int count=0;
        while(count!=k && temp!=null){
            temp=temp.next;
            count++;
        }
        if(count==k){
            temp=reverseKGroup(temp,k);
            while(count-- > 0){
                ListNode swap=head.next;
                head.next=temp;
                temp=head;
                head=swap;
            }
            head=temp;
        }
        return head;
    }
}
