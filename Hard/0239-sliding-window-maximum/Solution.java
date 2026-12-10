/*
 * 239. Sliding Window Maximum
 * Difficulty: Hard
 * Topics: Array, Queue, Sliding Window, Heap (Priority Queue), Monotonic Queue, Range Minimum/Maximum Query
 * Problem: https://leetcode.com/problems/sliding-window-maximum/
 * Accepted: 2026-11-26 | Runtime: 30 ms | Memory: 146 MB
 */

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n=nums.length;
        int[] res=new int[n-k+1];
        int residx=0;
        Deque<Integer> q=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            while(!q.isEmpty()&&q.peek()<i-k+1){
                q.poll();
            }
            while(!q.isEmpty()&&nums[i]>nums[q.peekLast()]){
                q.pollLast();
            }
            q.offer(i);
            if(i>=k-1){
                res[residx++]=nums[q.peek()];
            }
        }
        return res;
        
    }
}
