/*
 * 875. Koko Eating Bananas
 * Difficulty: Medium
 * Topics: Array, Binary Search
 * Problem: https://leetcode.com/problems/koko-eating-bananas/
 * Accepted: 2026-11-26 | Runtime: 8 ms | Memory: 46.4 MB
 */

class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = getMax(piles);          // largest pile
        int answer = right;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            long hours = 0;      // long: the sum can get large
            for (int pile : piles) {
                hours += (pile+mid-1) / mid;     // ceiling division
            }

            if (hours <= h) {
                answer = mid;
                right = mid-1;
            } else {
                left = mid+1;
            }
        }
        return answer;
    }

    public static int getMax(int[] piles) {
        int max=0;
        for(int i = 0; i<piles.length; i++) {
            max = Math.max(max, piles[i]);
        }
        return max;
    }
}
