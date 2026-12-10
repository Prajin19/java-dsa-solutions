/*
 * 417. Pacific Atlantic Water Flow
 * Difficulty: Medium
 * Topics: Array, Depth-First Search, Breadth-First Search, Matrix
 * Problem: https://leetcode.com/problems/pacific-atlantic-water-flow/
 * Accepted: 2026-11-07 | Runtime: 4 ms | Memory: 47.3 MB
 */

class Solution {
    int m,n;
    int[][] dirs={{0,1},{0,-1},{1,0},{-1,0}};
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        m=heights.length;
        n=heights[0].length;
        boolean[][] pacific=new boolean[m][n],atlantic=new boolean[m][n];
        for(int i=0;i<n;i++)
            dfs(0,i,heights,pacific);
        for(int i=0;i<m;i++)
            dfs(i,0,heights,pacific);
        for(int i=0;i<n;i++)
            dfs(m-1,i,heights,atlantic);
        for(int i=0;i<m;i++)
            dfs(i,n-1,heights,atlantic);
        List<List<Integer>> res=new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(pacific[i][j]&&atlantic[i][j])
                    res.add(List.of(i,j));
            }
        }
        return res;
    }
    private void dfs(int r,int c,int[][] heights,boolean[][] visited){
        if(visited[r][c])
            return;
        visited[r][c]=true;
        for(int[] d : dirs){
            int newR=r+d[0],newC=c+d[1];
            if(newR<0||newC<0||newR>=m||newC>=n)
                continue;
            if(heights[newR][newC]<heights[r][c])
                continue;
            dfs(newR,newC,heights,visited);
        }
    }
}
