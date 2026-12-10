/*
 * 378. Kth Smallest Element in a Sorted Matrix
 * Difficulty: Medium
 * Topics: Array, Binary Search, Sorting, Heap (Priority Queue), Matrix
 * Problem: https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/
 * Accepted: 2026-11-28 | Runtime: 0 ms | Memory: 51.5 MB
 */

class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int m=matrix.length,n=matrix[0].length;
        int left=matrix[0][0],right=matrix[m-1][n-1],ans=0;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(getLess(matrix,mid)>=k){
                ans=mid;
                right=mid-1;
            }else{
                left=mid+1;
            }
        }
        return ans;
    }
    private int getLess(int[][] matrix,int target){
        int count=0,col=matrix[0].length-1;
        for(int r=0;r<matrix.length;r++){
            while(col>=0&&matrix[r][col]>target){
                col--;
            }
            count+=col+1;
        }
        return count;
    }
}
