/*
 * 1046. Last Stone Weight
 * Difficulty: Easy
 * Topics: Array, Heap (Priority Queue)
 * Problem: https://leetcode.com/problems/last-stone-weight/
 * Accepted: 2026-11-25 | Runtime: 1 ms | Memory: 41.8 MB
 */

class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int s : stones)
            pq.offer(s);
        while(pq.size()>1){
            int a=pq.poll(),b=pq.poll();
            if(a!=b)
                pq.offer(Math.abs(a-b));
        }
        return pq.size()==0?0:pq.poll();
    }
}
