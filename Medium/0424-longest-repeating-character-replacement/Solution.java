/*
 * 424. Longest Repeating Character Replacement
 * Difficulty: Medium
 * Topics: Hash Table, String, Sliding Window
 * Problem: https://leetcode.com/problems/longest-repeating-character-replacement/
 * Accepted: 2026-11-28 | Runtime: 7 ms | Memory: 46 MB
 */

class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq=new int[26];
        int left=0,right=0,maxFreq=0,res=0;
        while(right<s.length()){
            char c=s.charAt(right);
            freq[c-'A']++;
            maxFreq=Math.max(maxFreq,freq[c-'A']);
            int extra=right-left+1-maxFreq;
            while(extra>k){
                char d=s.charAt(left);
                freq[d-'A']--;
                left++;
                extra=right-left+1-maxFreq;
            }
            res=Math.max(res,right-left+1);
            right++;
        }
        return res;
    }
}
