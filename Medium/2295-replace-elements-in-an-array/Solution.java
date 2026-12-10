/*
 * 2295. Replace Elements in an Array
 * Difficulty: Medium
 * Topics: Array, Hash Table, Simulation
 * Problem: https://leetcode.com/problems/replace-elements-in-an-array/
 * Accepted: 2026-12-10 | Runtime: 36 ms | Memory: 138.1 MB
 */

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> ends = new HashMap<>();
        for (int i = operations.length - 1; i >= 0; i--)
            ends.put(operations[i][0], ends.getOrDefault(operations[i][1], operations[i][1]));
        for (int i = 0; i < nums.length; i++)
            nums[i] = ends.getOrDefault(nums[i], nums[i]);
        return nums;
    }
}
