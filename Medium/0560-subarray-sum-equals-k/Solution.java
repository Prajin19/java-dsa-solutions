/*
 * 560. Subarray Sum Equals K
 * Difficulty: Medium
 * Topics: Array, Hash Table, Prefix Sum
 * Problem: https://leetcode.com/problems/subarray-sum-equals-k/
 * Accepted: 2026-09-09 | Runtime: 24 ms | Memory: 48.8 MB
 */

class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        int prefix=0,res=0;
        for(int i=0;i<nums.length;i++){
            prefix+=nums[i];
            int del=prefix-k;
            if(map.containsKey(del))
                res+=map.get(del);
            map.put(prefix,map.getOrDefault(prefix,0)+1);
        }
        return res;
    }
}
