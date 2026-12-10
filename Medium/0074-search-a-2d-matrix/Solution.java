/*
 * 74. Search a 2D Matrix
 * Difficulty: Medium
 * Topics: Array, Binary Search, Matrix
 * Problem: https://leetcode.com/problems/search-a-2d-matrix/
 * Accepted: 2026-03-28 | Runtime: 0 ms | Memory: 44.2 MB
 */

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row=matrix.length,col=matrix[0].length,low=0,high=row*col-1;
        while(low<=high){
            int mid=(high+low)/2;
            int rowIndex=mid/col,colIndex=mid%col;
            if(matrix[rowIndex][colIndex]==target)
                return true;
            else if(matrix[rowIndex][colIndex]>target)
                high=mid-1;
            else
                low=mid+1;
        }
        return false;
    }
}
