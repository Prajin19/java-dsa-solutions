/*
 * 802. Find Eventual Safe States
 * Difficulty: Medium
 * Topics: Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort, Kosaraju's Algorithm, Tarjan's SCC Algorithm
 * Problem: https://leetcode.com/problems/find-eventual-safe-states/
 * Accepted: 2026-11-05 | Runtime: 4 ms | Memory: 62.8 MB
 */

class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n=graph.length;
        int[] state=new int[n];
        List<Integer> res=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(dfs(graph,state,i))
                res.add(i);
        }
        return res;
    }
    private boolean dfs(int[][] graph,int[] state,int node){
        if(state[node]==1)
            return false;
        if(state[node]==2)
            return true;
        if(state[node]==3)
            return false;
        state[node]=1;
        for(int next : graph[node]){
            if(!dfs(graph,state,next)){
                state[next]=3;
                return false;
            }
        }
        state[node]=2;
        return true;
    }
}
