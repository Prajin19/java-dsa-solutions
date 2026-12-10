/*
 * 931. Minimum Falling Path Sum
 * Difficulty: Medium
 * Topics: Array, Dynamic Programming, Matrix
 * Problem: https://leetcode.com/problems/minimum-falling-path-sum/
 * Accepted: 2026-12-08 | Runtime: 5 ms | Memory: 46.5 MB
 */

class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int m=matrix.length,n=matrix[0].length;
        int[][] dp=new int[m][n];
        for(int i=0;i<m;i++)
            Arrays.fill(dp[i],Integer.MAX_VALUE);
        for(int i=0;i<n;i++)
            dp[0][i]=matrix[0][i];
        int[] dirs={-1,0,1};
        for(int i=1;i<m;i++){
            for(int j=0;j<n;j++){
                for(int d : dirs){
                    int newj=d+j;
                    if(newj>=0&&newj<n)
                        dp[i][j] = Math.min(dp[i][j],matrix[i][j] + dp[i-1][newj]);
                }
            }
        }
        int res=Integer.MAX_VALUE;
        for(int i=0;i<n;i++)
            res=Math.min(res,dp[m-1][i]);
        return res;
    }
}
