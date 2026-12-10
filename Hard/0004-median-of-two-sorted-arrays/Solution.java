/*
 * 4. Median of Two Sorted Arrays
 * Difficulty: Hard
 * Topics: Array, Binary Search, Divide and Conquer
 * Problem: https://leetcode.com/problems/median-of-two-sorted-arrays/
 * Accepted: 2026-11-09 | Runtime: 3 ms | Memory: 48.4 MB
 */

class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] merged=new int[nums1.length+nums2.length];
        int x=0,y=0;
        for(int i=0;i<merged.length;i++){
            if(x < nums1.length && (y >= nums2.length || nums1[x] <= nums2[y]))
                merged[i]=nums1[x++];
            else
                merged[i]=nums2[y++];
        }
        if(merged.length%2==0){
            return (merged[merged.length/2]+merged[merged.length/2-1])/2.00000;
        }else{
            return merged[merged.length/2];
        }
    }
}
