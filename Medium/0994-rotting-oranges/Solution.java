/*
 * 994. Rotting Oranges
 * Difficulty: Medium
 * Topics: Array, Breadth-First Search, Matrix
 * Problem: https://leetcode.com/problems/rotting-oranges/
 * Accepted: 2026-11-02 | Runtime: 2 ms | Memory: 43.7 MB
 */

class Solution {
    public int orangesRotting(int[][] grid) {
        int m=grid.length,n=grid[0].length,minutes=-1;
        int freshOranges=0;
        Queue<int[]> q=new LinkedList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2)
                    q.offer(new int[]{i,j});
                if(grid[i][j]==1)
                    freshOranges++;
            }
        }
        if(freshOranges==0)
            return 0;
        if(q.isEmpty())
            return -1;
        int[][] dirs={{1,0},{0,1},{-1,0},{0,-1}};
        while(!q.isEmpty()){
            int size=q.size();
            while(size-->0){
                int[] cell=q.poll();
                int x=cell[0],y=cell[1];
                for(int[] d : dirs){
                    int newX=x+d[0],newY=y+d[1];
                    if(newX>=0&&newX<m&&newY>=0&&newY<n&&grid[newX][newY]==1){
                        grid[newX][newY]=2;
                        freshOranges--;
                        q.offer(new int[]{newX,newY});
                    }
                }
            }
            minutes++;
        }
        if(freshOranges==0)
            return minutes;
        return -1;
    }
}
