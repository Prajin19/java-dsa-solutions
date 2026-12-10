/*
 * 3190. Find Minimum Operations to Make All Elements Divisible by Three
 * Difficulty: Easy
 * Topics: Array, Math
 * Problem: https://leetcode.com/problems/find-minimum-operations-to-make-all-elements-divisible-by-three/
 * Accepted: 2026-12-02 | Runtime: 1 ms | Memory: 43.3 MB
 */

class Solution {
    public int minimumOperations(int[] nums) {
        int res=0;
        for(int num : nums){
            if(num%3!=0){
                res++;
            }
        }
        return res;
    }
}
