/*
 * 133. Clone Graph
 * Difficulty: Medium
 * Topics: Hash Table, Depth-First Search, Breadth-First Search, Graph Theory
 * Problem: https://leetcode.com/problems/clone-graph/
 * Accepted: 2026-11-02 | Runtime: 26 ms | Memory: 43.7 MB
 */

/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    Map<Node,Node> copies=new HashMap<>();
    public Node cloneGraph(Node node) {
        if(node==null)
            return null;
        if(copies.containsKey(node))
            return copies.get(node);
        var copy=new Node(node.val);
        copies.put(node,copy);
        for(Node n : node.neighbors){
            copy.neighbors.add(cloneGraph(n));
        }
        return copy;
    }
}
