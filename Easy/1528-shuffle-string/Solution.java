/*
 * 1528. Shuffle String
 * Difficulty: Easy
 * Topics: Array, String
 * Problem: https://leetcode.com/problems/shuffle-string/
 * Accepted: 2026-11-26 | Runtime: 1 ms | Memory: 44.4 MB
 */

class Solution {
    public String restoreString(String s, int[] indices) {
        int j=0;
        char[] res=new char[s.length()];
        for(int i : indices){
            res[i]=s.charAt(j++);
        }
        return new String(res);
    }
}
