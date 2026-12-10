/*
 * 421. Maximum XOR of Two Numbers in an Array
 * Difficulty: Medium
 * Topics: Array, Hash Table, Bit Manipulation, Trie
 * Problem: https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/
 * Accepted: 2026-11-11 | Runtime: 19 ms | Memory: 85.8 MB
 */

class Solution {
    public int findMaximumXOR(int[] nums) {
        if (nums == null || nums.length < 2) return 0;

        int max = 0; 
        for (int num : nums) max = Math.max(max, num);
        int mask = Integer.highestOneBit(max); 

        int prefixMask = 0; 
        int answer = 0; 

        while (mask != 0) {
            prefixMask |= mask; 
            int candidate = answer | mask;  
            if (canXor(nums, prefixMask, candidate)) {
                answer = candidate; 
            } 

            mask >>= 1; 
        } 

        return answer; 
    }

    private boolean canXor(int[] nums, int prefixMask, int candidate) {
        HashSet<Integer> seen = new HashSet<>(nums.length); 
        for (int num : nums) {
            int prefix = num & prefixMask; 
            if (seen.contains(prefix ^ candidate)) {
                return true;
            }

            seen.add(prefix); 
        }

        return false; 
    }
}
