/*
 * 88. Merge Sorted Array
 * Difficulty: Easy
 * Topics: Array, Two Pointers, Sorting
 * Problem: https://leetcode.com/problems/merge-sorted-array/
 * Accepted: 2026-04-01 | Runtime: 0 ms | Memory: 43.9 MB
 */

class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // 1. Copy the actual elements of nums1 to a temporary array
        int[] arr1 = new int[m];
        for (int i = 0; i < m; i++) {
            arr1[i] = nums1[i];
        }

        int i = 0; // Pointer for arr1
        int j = 0; // Pointer for nums2
        
        // 2. Loop through the entire length of nums1 to fill it
        for (int idx = 0; idx < m + n; idx++) {
            
            // If arr1 is exhausted, just take from nums2
            if (i >= m) {
                nums1[idx] = nums2[j++];
            } 
            // If nums2 is exhausted, just take from arr1
            else if (j >= n) {
                nums1[idx] = arr1[i++];
            } 
            // If both have elements, compare them
            else if (arr1[i] < nums2[j]) {
                nums1[idx] = arr1[i++];
            } else {
                nums1[idx] = nums2[j++];
            }
        }
    }
}
