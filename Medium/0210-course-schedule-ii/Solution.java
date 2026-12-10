/*
 * 210. Course Schedule II
 * Difficulty: Medium
 * Topics: Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort
 * Problem: https://leetcode.com/problems/course-schedule-ii/
 * Accepted: 2026-11-04 | Runtime: 5 ms | Memory: 46.5 MB
 */

class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<Integer>[] adj =new List[numCourses];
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
        List<Integer> res=new ArrayList<>();
        while(!q.isEmpty()){
            int curr=q.poll();
            res.add(curr);
            if(adj[curr]!=null){
                for(int next : adj[curr]){
                    indegree[next]--;
                    if(indegree[next]==0)
                        q.offer(next);
                }
            }
        }if (res.size() != numCourses) {
    return new int[]{};
}

int[] result = new int[numCourses];

for (int i = 0; i < numCourses; i++) {
    result[i] = res.get(i);
}

return result;
    }
}
