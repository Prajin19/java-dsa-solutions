/*
 * 1. Two Sum
 * Difficulty: Easy
 * Topics: Array, Hash Table
 * Problem: https://leetcode.com/problems/two-sum/
 * Accepted: 2026-06-30 | Runtime: 2 ms | Memory: 47.3 MB
 */

class Solution {
    public int[] twoSum(int[] nums, int target) {
        int ans[]=new int[2];
        Map<Integer,Integer> seen=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int other=target-nums[i];
            if(seen.containsKey(other)){
                ans[0]=seen.get(other);
                ans[1]=i;
                break;
            }
            seen.put(nums[i],i);
        }
        return ans;
    }
}
