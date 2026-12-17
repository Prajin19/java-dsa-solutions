/*
 * 3872. Longest Arithmetic Sequence After Changing At Most One Element
 * Difficulty: Medium
 * Topics: Array, Enumeration
 * Problem: https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/
 * Accepted: 2026-12-17 | Runtime: 26 ms | Memory: 165.9 MB
 */

class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] L = new int[n];
        int[] R = new int[n];

        L[0] = 1;
        L[1] = 2;

        for(int i = 2; i < n; i++) {
            if(nums[i] - nums[i-1] ==
               nums[i-1] - nums[i-2])
                L[i] = L[i-1] + 1;
            else
                L[i] = 2;
        }

        R[n-1] = 1;
        R[n-2] = 2;

        for(int i = n-3; i >= 0; i--) {
            if(nums[i+1] - nums[i] ==
               nums[i+2] - nums[i+1])
                R[i] = R[i+1] + 1;
            else
                R[i] = 2;
        }

        int ans = 1;

        for(int i = 0; i < n; i++) {
            ans = Math.max(ans, Math.max(L[i], R[i]));
        }

        for(int i = 0; i < n; i++) {

            int left = (i > 0) ? L[i-1] : 0;
            int right = (i < n-1) ? R[i+1] : 0;

            ans = Math.max(ans, left + 1);
            ans = Math.max(ans, right + 1);

            if(i > 0 && i < n-1 &&
               (nums[i+1] - nums[i-1]) % 2 == 0) {

                int d = (nums[i+1] - nums[i-1]) / 2;

                boolean validLeft = (i < 2) ||
                    (nums[i-1] - nums[i-2] == d);

                boolean validRight = (i+2 >= n) ||
                    (nums[i+2] - nums[i+1] == d);

                int leftPart = validLeft ? left : 1;
                int rightPart = validRight ? right : 1;

                ans = Math.max(ans, leftPart + 1 + rightPart);
            }
        }

        return ans;
    }
}
