/*
 * 54. Spiral Matrix
 * Difficulty: Medium
 * Topics: Array, Matrix, Simulation
 * Problem: https://leetcode.com/problems/spiral-matrix/
 * Accepted: 2026-10-28 | Runtime: 0 ms | Memory: 42.1 MB
 */

import java.util.*;

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        int left = 0, right = m - 1;
        int top = 0, bottom = n - 1;

        int direction = 1;
        List<Integer> v = new ArrayList<>();

        while (left <= right && top <= bottom) {

            if (direction == 1) {
                // Left to right
                for (int i = left; i <= right; i++) {
                    v.add(matrix[top][i]);
                }
                top++;
                direction = 2;
            }

            else if (direction == 2) {
                // Top to bottom
                for (int i = top; i <= bottom; i++) {
                    v.add(matrix[i][right]);
                }
                right--;
                direction = 3;
            }

            else if (direction == 3) {
                // Right to left
                for (int i = right; i >= left; i--) {
                    v.add(matrix[bottom][i]);
                }
                bottom--;
                direction = 4;
            }

            else if (direction == 4) {
                // Bottom to top
                for (int i = bottom; i >= top; i--) {
                    v.add(matrix[i][left]);
                }
                left++;
                direction = 1;
            }
        }

        return v;
    }
}
