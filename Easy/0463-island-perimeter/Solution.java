/*
 * 463. Island Perimeter
 * Difficulty: Easy
 * Topics: Array, Depth-First Search, Breadth-First Search, Matrix
 * Problem: https://leetcode.com/problems/island-perimeter/
 * Accepted: 2026-09-19 | Runtime: 4 ms | Memory: 46.9 MB
 */

class Solution {
    public int islandPerimeter(int[][] grid) {
        int row=grid.length,col=grid[0].length,island=0,neighbor=0;
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(grid[i][j]==1){
                    island++;
                    if(i<row-1&&grid[i+1][j]==1)
                        neighbor++;
                    if(j<col-1&&grid[i][j+1]==1)
                        neighbor++;
                }
            }
        }
        return 4*island-2*neighbor;
    }
}
