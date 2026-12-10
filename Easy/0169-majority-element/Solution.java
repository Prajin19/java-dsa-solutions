/*
 * 169. Majority Element
 * Difficulty: Easy
 * Topics: Array, Hash Table, Divide and Conquer, Sorting, Counting, Boyer–Moore Majority Vote Algorithm
 * Problem: https://leetcode.com/problems/majority-element/
 * Accepted: 2026-11-09 | Runtime: 2 ms | Memory: 62.6 MB
 */

class Solution {
    public int majorityElement(int[] nums) {
        int res=nums[0],freq=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]==res){
                freq++;
            }else{
                freq--;
                if(freq==0){
                    res=nums[i];
                    freq=1;
                }
            }
        }
        return res;
    }
}
