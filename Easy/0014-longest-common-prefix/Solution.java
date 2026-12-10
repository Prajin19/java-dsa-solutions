/*
 * 14. Longest Common Prefix
 * Difficulty: Easy
 * Topics: Array, String, Trie
 * Problem: https://leetcode.com/problems/longest-common-prefix/
 * Accepted: 2026-09-10 | Runtime: 1 ms | Memory: 43.2 MB
 */

class Solution {
    public String longestCommonPrefix(String[] strs) {
        String prefix = strs[0];
        for(int i=1; i<strs.length; i++){
            int len=Math.min(prefix.length(),strs[i].length());
            int j=0;
            while(j<len && prefix.charAt(j)==strs[i].charAt(j))
                j++;
            prefix=prefix.substring(0,j);
        }
        return prefix;
    }
}
