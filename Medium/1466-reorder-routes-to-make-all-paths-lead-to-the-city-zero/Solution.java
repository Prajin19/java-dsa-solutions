/*
 * 1466. Reorder Routes to Make All Paths Lead to the City Zero
 * Difficulty: Medium
 * Topics: Depth-First Search, Breadth-First Search, Graph Theory
 * Problem: https://leetcode.com/problems/reorder-routes-to-make-all-paths-lead-to-the-city-zero/
 * Accepted: 2026-11-03 | Runtime: 36 ms | Memory: 114.2 MB
 */

class Solution {
    public int minReorder(int n, int[][] connections) {
        List<int[]>[] graph=new ArrayList[n];
        for(int i=0;i<n;i++){
            graph[i]=new ArrayList<>();
        }
        for(int[] c : connections){
            graph[c[0]].add(new int[]{c[1],1});
            graph[c[1]].add(new int[]{c[0],0});
        }
        boolean[] visited=new boolean[n];
        return dfs(0,graph,visited);
    }
    private int dfs(int node,List<int[]>[] graph,boolean[] visited){
        visited[node]=true;
        int changes=0;
        for(int[] edge : graph[node]){
            if(!visited[edge[0]]){
                changes+=edge[1];
                changes+=dfs(edge[0],graph,visited);
            }
        }
        return changes;
    }
}
