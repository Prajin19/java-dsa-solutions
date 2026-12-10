/*
 * 987. Vertical Order Traversal of a Binary Tree
 * Difficulty: Hard
 * Topics: Hash Table, Tree, Depth-First Search, Breadth-First Search, Sorting, Binary Tree
 * Problem: https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/
 * Accepted: 2026-11-03 | Runtime: 3 ms | Memory: 43.5 MB
 */

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<int[]> edges=new ArrayList<>();
        dfs(root,edges,0,0);
        edges.sort((a,b)->{if(a[0]!=b[0]) return Integer.compare(a[0],b[0]);
        if(a[1]!=b[1]) return Integer.compare(a[1],b[1]);
        return Integer.compare(a[2],b[2]);
        });
        List<List<Integer>> res=new ArrayList<>();
        int prevCol=Integer.MIN_VALUE;
        for(int[] e : edges){
            if(prevCol!=e[0]){
                res.add(new ArrayList<>());
                prevCol=e[0];
            }
            res.get(res.size()-1).add(e[2]);
        }
        return res;
    }
    private void dfs(TreeNode root,List<int[]> edges,int row,int col){
        if(root==null)
            return;
        edges.add(new int[]{col,row,root.val});
        dfs(root.left,edges,row+1,col-1);
        dfs(root.right,edges,row+1,col+1);
    }
}
