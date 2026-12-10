/*
 * 207. Course Schedule
 * Difficulty: Medium
 * Topics: Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort, Directed Acyclic Graph
 * Problem: https://leetcode.com/problems/course-schedule/
 * Accepted: 2026-11-04 | Runtime: 6 ms | Memory: 46.6 MB
 */

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<Integer>[] adj=new ArrayList[numCourses];
        int[] indegree=new int[numCourses];
        for(int[] p : prerequisites){
            if(adj[p[1]]==null){
                adj[p[1]]=new ArrayList<>();
            }
            adj[p[1]].add(p[0]);
            indegree[p[0]]++;
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            if(indegree[i]==0)
                q.offer(i);
        }
        int count=0;
        while(!q.isEmpty()){
            int curr=q.poll();
            count++;
            if(adj[curr]!=null){
            for(Integer o : adj[curr]){
                indegree[o]--;
                if(indegree[o]==0)
                    q.offer(o);
            }
            }
        }
        return count==numCourses;
    }
}
