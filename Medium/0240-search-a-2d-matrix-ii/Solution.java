/*
 * 240. Search a 2D Matrix II
 * Difficulty: Medium
 * Topics: Array, Binary Search, Divide and Conquer, Matrix
 * Problem: https://leetcode.com/problems/search-a-2d-matrix-ii/
 * Accepted: 2026-10-28 | Runtime: 3 ms | Memory: 47.8 MB
 */

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int left=0,right=matrix[0].length-1;
        while(left<matrix.length&&right>=0){
            if(matrix[left][right]==target)
                return true;
            else if(matrix[left][right]>target)
                right--;
            else
                left++;
        }
        return false;
    }
}
