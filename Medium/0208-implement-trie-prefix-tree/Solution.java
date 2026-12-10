/*
 * 208. Implement Trie (Prefix Tree)
 * Difficulty: Medium
 * Topics: Hash Table, String, Design, Trie
 * Problem: https://leetcode.com/problems/implement-trie-prefix-tree/
 * Accepted: 2026-11-11 | Runtime: 33 ms | Memory: 61.4 MB
 */

class Trie {
    final private Node root;
    public Trie() {
        root=new Node();
    }

    class Node{
        Node[] child=new Node[26];
        boolean isEnd=false;
    }
    
    public void insert(String word) {
        Node curr=root;
        for(char c : word.toCharArray()){
            if(curr.child[c-'a']==null)
                curr.child[c-'a']=new Node();
            curr=curr.child[c-'a'];
        }
        curr.isEnd=true;
    }
    
    public boolean search(String word) {
        Node node=find(word);
        return node!=null&&node.isEnd;
    }
    
    public boolean startsWith(String prefix) {
        return find(prefix)!=null;
    }

    private Node find(String s){
        Node curr=root;
        for(char c : s.toCharArray()){
            curr=curr.child[c-'a'];
            if(curr==null)
                return null;
        }
        return curr;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */
