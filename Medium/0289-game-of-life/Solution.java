/*
 * 289. Game of Life
 * Difficulty: Medium
 * Topics: Array, Matrix, Simulation
 * Problem: https://leetcode.com/problems/game-of-life/
 * Accepted: 2026-11-10 | Runtime: 0 ms | Memory: 42.6 MB
 */

class Solution {
    public void gameOfLife(int[][] board) {
        int m=board.length,n=board[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                int neighbor=findLives(board,i,j,m,n);
                if(board[i][j]==0&&neighbor==3)
                    board[i][j]=2;
                if(board[i][j]==1&&neighbor>=2&&neighbor<=3)
                    board[i][j]=3;
            }
        }
        for(int i=0;i<m;i++)
        for(int j=0;j<n;j++)
        board[i][j]>>=1;
    }
    private int findLives(int[][] board,int i,int j,int m,int n){
        int res=0;
        for(int x=Math.max(0,i-1);x<=Math.min(i+1,m-1);x++){
            for(int y=Math.max(0,j-1);y<=Math.min(j+1,n-1);y++){
                res+=board[x][y]&1;
            }
        }
        res-=board[i][j]&1;
        return res;
    }
}
