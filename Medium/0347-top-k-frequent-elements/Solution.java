/*
 * 347. Top K Frequent Elements
 * Difficulty: Medium
 * Topics: Array, Hash Table, Divide and Conquer, Sorting, Heap (Priority Queue), Bucket Sort, Counting, Quickselect
 * Problem: https://leetcode.com/problems/top-k-frequent-elements/
 * Accepted: 2026-09-09 | Runtime: 10 ms | Memory: 47.5 MB
 */

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int num : nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        List<Integer>[] bucket=new ArrayList[nums.length+1];
        for(int key : map.keySet()){
            int freq=map.get(key);
            if(bucket[freq]==null)
                bucket[freq]=new ArrayList<>();
            bucket[freq].add(key);
        }
        int[] ans=new int[k];
        int index=0;
        for(int i=bucket.length-1;i>=0&&index<k;i--){
            if(bucket[i]!=null){
                for(int num : bucket[i]){
                    ans[index++]=num;
                }
            }
        }
        return ans;
    }
}
