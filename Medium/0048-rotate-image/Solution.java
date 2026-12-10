/*
 * 48. Rotate Image
 * Difficulty: Medium
 * Topics: Array, Math, Matrix
 * Problem: https://leetcode.com/problems/rotate-image/
 * Accepted: 2026-11-10 | Runtime: 0 ms | Memory: 43.4 MB
 */

class Solution {
    public void rotate(int[][] matrix) {
        for(int i=0;i<matrix.length;i++){
            for(int j=i+1;j<matrix[0].length;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
        for(int i=0;i<matrix.length;i++){
            int l=0,r=matrix[0].length-1;
            while(l<r){
                int temp=matrix[i][l];
                matrix[i][l++]=matrix[i][r];
                matrix[i][r--]=temp;
            }
        }
    }
}
