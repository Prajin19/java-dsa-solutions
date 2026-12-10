/*
 * 295. Find Median from Data Stream
 * Difficulty: Hard
 * Topics: Two Pointers, Design, Sorting, Heap (Priority Queue), Data Stream
 * Problem: https://leetcode.com/problems/find-median-from-data-stream/
 * Accepted: 2026-11-09 | Runtime: 131 ms | Memory: 111 MB
 */

class MedianFinder {
    private PriorityQueue<Integer> lowerHalf,upperHalf;
    public MedianFinder() {
        lowerHalf=new PriorityQueue<>(Collections.reverseOrder());
        upperHalf=new PriorityQueue<>();
    }
    public void addNum(int num) {
        if(lowerHalf.isEmpty()||num<=lowerHalf.peek())
            lowerHalf.offer(num);
        else
            upperHalf.offer(num);
        if(lowerHalf.size()>upperHalf.size()+1)
            upperHalf.offer(lowerHalf.poll());
        else if(upperHalf.size()>lowerHalf.size())
            lowerHalf.offer(upperHalf.poll());
    }
    
    public double findMedian() {
        if(lowerHalf.size()>upperHalf.size())
            return lowerHalf.peek();
        else
            return (lowerHalf.peek()+upperHalf.peek())/2.0;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */
