/*
 * 1572. Matrix Diagonal Sum
 * Difficulty: Easy
 * Topics: Array, Matrix
 * Problem: https://leetcode.com/problems/matrix-diagonal-sum/
 * Accepted: 2026-02-03 | Runtime: 0 ms | Memory: 46.2 MB
 */

class Solution {
    public int diagonalSum(int[][] mat) {
        int m=mat.length,sum=0;
        for(int i=0;i<m;i++){
            if(i!=m-1-i){
                sum+=mat[i][m-1-i];
            }
            sum+=mat[i][i];
        }
        return sum;
    }
}
