/*
 * 2256. Minimum Average Difference
 * Difficulty: Medium
 * Topics: Array, Prefix Sum
 * Problem: https://leetcode.com/problems/minimum-average-difference/
 * Accepted: 2026-12-10 | Runtime: 4 ms | Memory: 92.3 MB
 */

class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0, sum = 0, min = Long.MAX_VALUE;
        int residx = -1, n = nums.length;
        for (int num : nums)
            total += num;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            total -= nums[i];
            long l = sum / (i + 1);
            long r = total / Math.max(n - 1 - i, 1);
            long curr = Math.abs(l - r);
            if (curr < min) {
                min = curr;
                residx = i;
            }
        }
        return residx;
    }
}
