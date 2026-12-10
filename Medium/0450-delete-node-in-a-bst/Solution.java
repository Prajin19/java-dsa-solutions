/*
 * 450. Delete Node in a BST
 * Difficulty: Medium
 * Topics: Tree, Binary Search Tree, Binary Tree
 * Problem: https://leetcode.com/problems/delete-node-in-a-bst/
 * Accepted: 2026-11-11 | Runtime: 0 ms | Memory: 47.1 MB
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
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root==null)
            return null;
        if(root.val<key)
            root.right=deleteNode(root.right,key);
        else if(root.val>key)
            root.left=deleteNode(root.left,key);
        else{
            if(root.left==null)
                return root.right;
            if(root.right==null)
                return root.left;
            TreeNode nextNode=findSuccessor(root.right);
            root.val=nextNode.val;
            root.right=deleteNode(root.right,nextNode.val);
        }
        return root;
    }
    private TreeNode findSuccessor(TreeNode root){
        while(root.left!=null){
            root=root.left;
        }
        return root;
    }
}
