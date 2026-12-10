/*
 * 21. Merge Two Sorted Lists
 * Difficulty: Easy
 * Topics: Linked List, Recursion
 * Problem: https://leetcode.com/problems/merge-two-sorted-lists/
 * Accepted: 2026-02-19 | Runtime: 0 ms | Memory: 44.3 MB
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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode temp=new ListNode(0);
        ListNode curr=temp;
        while(list1!=null && list2!=null){
            if(list1.val<=list2.val){
                curr.next=list1;
                list1=list1.next;
            }else{
                curr.next=list2;
                list2=list2.next;
            }
            curr=curr.next;
        }
        if(list1!=null){
            curr.next=list1;
        }else{
            curr.next=list2;
        }
        return temp.next;
    }
}
