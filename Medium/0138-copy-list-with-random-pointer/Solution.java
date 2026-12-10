/*
 * 138. Copy List with Random Pointer
 * Difficulty: Medium
 * Topics: Hash Table, Linked List
 * Problem: https://leetcode.com/problems/copy-list-with-random-pointer/
 * Accepted: 2026-11-26 | Runtime: 0 ms | Memory: 45.9 MB
 */

/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Node iter=head,next;
        while(iter!=null){
            next=iter.next;
            Node copy=new Node(iter.val);
            iter.next=copy;
            copy.next=next;
            iter=next;
        }
        iter=head;
        while(iter!=null){
            if(iter.random!=null){
                iter.next.random=iter.random.next;
            }
            iter=iter.next.next;
        }
        Node dummy=new Node(0),copy,copyList=dummy;
        iter=head;
        while(iter!=null){
            next=iter.next.next;
            copy=iter.next;
            copyList.next=copy;
            copyList=copy;
            iter.next=next;
            iter=next;
        }
        return dummy.next;
    }
}
