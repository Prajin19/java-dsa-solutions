/*
 * 103. Binary Tree Zigzag Level Order Traversal
 * Difficulty: Medium
 * Topics: Tree, Breadth-First Search, Binary Tree
 * Problem: https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/
 * Accepted: 2026-11-30 | Runtime: 1 ms | Memory: 43.6 MB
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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        Queue<TreeNode> q=new LinkedList<>();
        List<List<Integer>> res=new ArrayList<>();
        if(root==null)
            return res;
        q.add(root);
        boolean flag=true;
        while(!q.isEmpty()){
            int len=q.size();
            List<Integer> level=new ArrayList<>();
            for(int i=0;i<len;i++){
                TreeNode curr=q.poll();
                level.add(curr.val);
                if(curr.left!=null){
                    q.add(curr.left);
                }if(curr.right!=null){
                    q.add(curr.right);
                }
            }
            if(flag)
                res.add(level);
            else{
                Collections.reverse(level);
                res.add(level);
            }
            flag=!flag;
        }
        return res;
    }
}
