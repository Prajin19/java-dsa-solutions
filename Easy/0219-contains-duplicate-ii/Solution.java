/*
 * 219. Contains Duplicate II
 * Difficulty: Easy
 * Topics: Array, Hash Table, Sliding Window
 * Problem: https://leetcode.com/problems/contains-duplicate-ii/
 * Accepted: 2026-11-14 | Runtime: 31 ms | Memory: 124.5 MB
 */

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer,Integer> seen=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int num=nums[i];
            if(seen.containsKey(num)&&i-seen.get(num)<=k)
                return true;
            seen.put(num,i);
        }
        return false;
    }
}
