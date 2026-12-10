/*
 * 547. Number of Provinces
 * Difficulty: Medium
 * Topics: Depth-First Search, Breadth-First Search, Union-Find, Graph Theory
 * Problem: https://leetcode.com/problems/number-of-provinces/
 * Accepted: 2026-11-02 | Runtime: 1 ms | Memory: 46.8 MB
 */

class Solution {
    public int findCircleNum(int[][] isConnected) {
        boolean[] seen=new boolean[isConnected.length];
        int count=0;
        for(int i=0;i<isConnected.length;i++){
            if(!seen[i]){
                count++;
                dfs(isConnected,seen,i);
            }
        }
        return count;
    }
    private void dfs(int[][] isConnected,boolean[] seen,int idx){
        seen[idx]=true;
        for(int j=0;j<isConnected.length;j++){
            if(isConnected[idx][j]==1  && seen[j]==false)
                dfs(isConnected,seen,j);
        }
    }
}
