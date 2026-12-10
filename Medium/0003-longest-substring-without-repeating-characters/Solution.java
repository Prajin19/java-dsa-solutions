/*
 * 3. Longest Substring Without Repeating Characters
 * Difficulty: Medium
 * Topics: Hash Table, String, Sliding Window
 * Problem: https://leetcode.com/problems/longest-substring-without-repeating-characters/
 * Accepted: 2026-11-20 | Runtime: 7 ms | Memory: 47.5 MB
 */

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] lastSeen=new int[128];
        Arrays.fill(lastSeen,-1);
        int l=0,res=0;
        for(int r=0;r<s.length();r++){
            char c=s.charAt(r);
            if(lastSeen[c]>=l){
                l=lastSeen[c]+1;
            }
            lastSeen[c]=r;
            res=Math.max(res,r-l+1);
        }
        return res;
    }
}
