/*
 * 1971. Find if Path Exists in Graph
 * Difficulty: Easy
 * Topics: Depth-First Search, Breadth-First Search, Union-Find, Graph Theory
 * Problem: https://leetcode.com/problems/find-if-path-exists-in-graph/
 * Accepted: 2026-11-16 | Runtime: 67 ms | Memory: 257.4 MB
 */

class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<Integer>[] adj=new List[n];
        for(int i=0;i<n;i++)
            adj[i]=new ArrayList<>();
        for(int[] e : edges){
            adj[e[0]].add(e[1]);
            adj[e[1]].add(e[0]);
        }
        boolean[] visited=new boolean[n];
        Queue<Integer> q=new LinkedList<>();
        q.offer(source);
        visited[source]=true;
        while(!q.isEmpty()){
            int curr=q.poll();
            if(curr==destination){
                return true;
            }
            for(int next : adj[curr]){
                if(!visited[next]){
                    q.offer(next);
                    visited[next]=true;
                }
            }
        }
        return false;
    }
}
