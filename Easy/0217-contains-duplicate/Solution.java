/*
 * 217. Contains Duplicate
 * Difficulty: Easy
 * Topics: Array, Hash Table, Sorting
 * Problem: https://leetcode.com/problems/contains-duplicate/
 * Accepted: 2026-06-30 | Runtime: 18 ms | Memory: 108 MB
 */

class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (seen.contains(num))
                return true;
            seen.add(num);
        }
        return false;
    }
}
