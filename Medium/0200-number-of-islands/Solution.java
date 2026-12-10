/*
 * 200. Number of Islands
 * Difficulty: Medium
 * Topics: Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix
 * Problem: https://leetcode.com/problems/number-of-islands/
 * Accepted: 2026-11-26 | Runtime: 3 ms | Memory: 51.9 MB
 */

class Solution {
    public int numIslands(char[][] grid) {
        int count=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]=='1'){
                    count++;
                    dfs(grid,i,j);
                }
            }
        }
        return count;
    }
    int[][] dirs={{-1,0},{1,0},{0,1},{0,-1}};
    private void dfs(char[][] grid,int r,int c){
        int m=grid.length,n=grid[0].length;
        for(int[] d : dirs){
            int x=r+d[0],y=c+d[1];
            if(x>=0&&y>=0&&x<m&&y<n&&grid[x][y]=='1'){
                grid[x][y]=0;
                dfs(grid,x,y);
            }
        }
    }
}
