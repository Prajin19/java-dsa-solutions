/*
 * 128. Longest Consecutive Sequence
 * Difficulty: Medium
 * Topics: Array, Hash Table, Union-Find
 * Problem: https://leetcode.com/problems/longest-consecutive-sequence/
 * Accepted: 2026-11-09 | Runtime: 37 ms | Memory: 95.1 MB
 */

class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> seen=new HashSet<>();
        for(int num : nums){
            seen.add(num);
        }
        int res=0;
        for(int num : seen){
            if(!seen.contains(num-1)){
                int i=1;
                while(seen.contains(num+i)){
                    i++;
                }
                res=Math.max(res,i);
            }
        }
        return res;
    }
}
