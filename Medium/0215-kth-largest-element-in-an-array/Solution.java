/*
 * 215. Kth Largest Element in an Array
 * Difficulty: Medium
 * Topics: Array, Divide and Conquer, Sorting, Heap (Priority Queue), Quickselect
 * Problem: https://leetcode.com/problems/kth-largest-element-in-an-array/
 * Accepted: 2026-11-03 | Runtime: 80 ms | Memory: 73.9 MB
 */

class Solution {
    public int findKthLargest(int[] nums, int k) {
       PriorityQueue<Integer> pq=new PriorityQueue<>();
       for(int i : nums){
        pq.offer(i);
        if(pq.size()>k)
            pq.poll();
       } 
       return pq.peek();
    }
}
