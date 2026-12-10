/*
 * 695. Max Area of Island
 * Difficulty: Medium
 * Topics: Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix
 * Problem: https://leetcode.com/problems/max-area-of-island/
 * Accepted: 2026-11-02 | Runtime: 2 ms | Memory: 46 MB
 */

class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int maxArea=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    maxArea=Math.max(maxArea,area(grid,i,j));
                }
            }
        }
        return maxArea;
    }
    private int area(int[][] grid,int r,int c){
        if(r<0||c<0||r>=grid.length||c>=grid[0].length||grid[r][c]!=1)
            return 0;
        grid[r][c]=0;
        return 1+area(grid,r+1,c)+area(grid,r,c+1)+area(grid,r-1,c)+area(grid,r,c-1);
    }
}
