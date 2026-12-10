/*
 * 136. Single Number
 * Difficulty: Easy
 * Topics: Array, Bit Manipulation
 * Problem: https://leetcode.com/problems/single-number/
 * Accepted: 2026-11-09 | Runtime: 14 ms | Memory: 46.5 MB
 */

class Solution {
    public int singleNumber(int[] nums) {
        Set<Integer> dup=new HashSet<>();
        for(int num : nums){
            if(!dup.contains(num))
                dup.add(num);
            else
                dup.remove(num);
        }
        for(int num : dup)
            return num;
        return -1;
    }
}
