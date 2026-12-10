/*
 * 58. Length of Last Word
 * Difficulty: Easy
 * Topics: String
 * Problem: https://leetcode.com/problems/length-of-last-word/
 * Accepted: 2026-10-29 | Runtime: 0 ms | Memory: 42.5 MB
 */

class Solution {
    public int lengthOfLastWord(String s) {
        s=s.trim();
        int l=0;
        for(int i=s.length()-1;i>=0;i--){
            char c=s.charAt(i);
            if(c!=' ')
                l++;
            else if(c==' ')
                break;
        }
        return l;
    }
}
