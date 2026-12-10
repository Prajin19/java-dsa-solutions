/*
 * 867. Transpose Matrix
 * Difficulty: Easy
 * Topics: Array, Matrix, Simulation
 * Problem: https://leetcode.com/problems/transpose-matrix/
 * Accepted: 2026-02-03 | Runtime: 0 ms | Memory: 47 MB
 */

class Solution {
    public int[][] transpose(int[][] matrix) {
        int[][] transposedMatrix=new int[matrix[0].length][matrix.length];
        for(int i=0;i<matrix[0].length;i++){
            for(int j=0;j<matrix.length;j++){
                transposedMatrix[i][j]=matrix[j][i];
            }
        }
        return transposedMatrix;
    }
}
