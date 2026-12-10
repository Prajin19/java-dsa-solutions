/*
 * 63. Unique Paths II
 * Difficulty: Medium
 * Topics: Array, Dynamic Programming, Matrix
 * Problem: https://leetcode.com/problems/unique-paths-ii/
 * Accepted: 2026-11-28 | Runtime: 0 ms | Memory: 42.9 MB
 */

class Solution {
    public int uniquePathsWithObstacles(int[][] grid) {
        int m=grid.length,n=grid[0].length;
        int[][] dp=new int[m][n];
        if(grid[0][0]==1)
            return 0;
        for(int i=0;i<m;i++){
            if(grid[i][0]==1)
                break;
            dp[i][0]=1;
        }
        for(int i=0;i<n;i++){
            if(grid[0][i]==1)
                break;
            dp[0][i]=1;
        }
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                if(grid[i][j]==0){
                    dp[i][j]=dp[i-1][j]+dp[i][j-1];
                }
            }
        }
        return dp[m-1][n-1];
    }
}
