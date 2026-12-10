/*
 * 896. Monotonic Array
 * Difficulty: Easy
 * Topics: Array
 * Problem: https://leetcode.com/problems/monotonic-array/
 * Accepted: 2026-12-06 | Runtime: 1 ms | Memory: 84.2 MB
 */

class Solution {
    public boolean isMonotonic(int[] nums) {
        int i=0;
        boolean inc=false;
        while(i<nums.length-1){
            if(nums[i]==nums[i+1]){
                i++;
                continue;
            }else if(nums[i]<nums[i+1]){
                inc=true;
                break;
            }else{
                break;
            }
        }
        if(inc){
            int prev=Integer.MIN_VALUE;
            for(int num : nums){
                if(num<prev){
                    return false;
                }
                prev=num;
            }
            return true;
        }else{
            int prev=Integer.MAX_VALUE;
            for(int num : nums){
                if(num>prev){
                    return false;
                }
                prev=num;
            }
            return true;
        }
    }
}
