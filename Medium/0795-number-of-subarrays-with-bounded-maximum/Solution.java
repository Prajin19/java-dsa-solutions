/*
 * 795. Number of Subarrays with Bounded Maximum
 * Difficulty: Medium
 * Topics: Array, Two Pointers
 * Problem: https://leetcode.com/problems/number-of-subarrays-with-bounded-maximum/
 * Accepted: 2026-12-04 | Runtime: 4 ms | Memory: 59.1 MB
 */

class Solution {
    public int numSubarrayBoundedMax(int[] nums, int l, int r) {
        int res = 0, left = 0, prev = -1;

        for (int right = 0; right < nums.length; right++) {

            if (nums[right] > r) {
                left = right + 1;
                prev = -1;
            }
            else {
                if (nums[right] >= l) {
                    prev = right;
                }

                res += Math.max(0, prev - left + 1);
            }
        }

        return res;
    }
}
