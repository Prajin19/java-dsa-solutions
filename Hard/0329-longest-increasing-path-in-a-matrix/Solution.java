/*
 * 329. Longest Increasing Path in a Matrix
 * Difficulty: Hard
 * Topics: Array, Dynamic Programming, Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort, Memoization, Matrix, Directed Acyclic Graph
 * Problem: https://leetcode.com/problems/longest-increasing-path-in-a-matrix/
 * Accepted: 2026-11-26 | Runtime: 18 ms | Memory: 46.6 MB
 */

class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int m=matrix.length,n=matrix[0].length;
        if(m==0||n==0){
            return 0;
        }
        int[][] dirs={{-1,0},{1,0},{0,-1},{0,1}};
        int[][] indegree=new int[m][n];
        Queue<int []> q=new ArrayDeque<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                for(int[] d: dirs){
                    int x=i+d[0],y=j+d[1];
                    if(x>=0&&y>=0&&x<m&&y<n&&matrix[i][j]>matrix[x][y])
                        indegree[i][j]++;
                }
                if(indegree[i][j]==0){
                    q.offer(new int[]{i,j});
                }
            }
        }
        int maxLength=0;
        while(!q.isEmpty()){
            maxLength++;
            int size=q.size();
            while(size-->0){
                int[] curr=q.poll();
                for(int[] d : dirs){
                    int x=curr[0]+d[0],y=curr[1]+d[1];
                    if(x>=0&&y>=0&&x<m&&y<n&&matrix[x][y]>matrix[curr[0]][curr[1]]){
                        indegree[x][y]--;
                        if(indegree[x][y]==0)
                            q.offer(new int[]{x,y});
                    }
                }
            }
        }
        return maxLength;
    }
}
