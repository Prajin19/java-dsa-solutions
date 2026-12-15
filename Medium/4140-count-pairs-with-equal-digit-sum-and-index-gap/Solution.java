/*
 * 4140. Count Pairs With Equal Digit Sum and Index Gap
 * Difficulty: Medium
 * Topics: -
 * Problem: https://leetcode.com/problems/count-pairs-with-equal-digit-sum-and-index-gap/
 * Accepted: 2026-12-15 | Runtime: 302 ms | Memory: 137 MB
 */

class Solution {

    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        HashMap<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int val = sumDigits(nums[i]);
            map.putIfAbsent(val, new ArrayList<>());
            map.get(val).add(i);
        }

        long res = 0;

        for (int i = 0; i < n; i++) {
            int val = sumDigits(nums[i]);

            int idx = Collections.binarySearch(map.get(val), i + d);

            if (idx < 0) idx = -idx - 1;

            res += 1L * map.get(val).size() - idx;
        }

        return res;
    }

    private int sumDigits(int n) {
        int res = 0;

        while (n > 0) {
            res += n % 10;
            n /= 10;
        }

        return res;
    }
}
