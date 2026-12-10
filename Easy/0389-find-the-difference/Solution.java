/*
 * 389. Find the Difference
 * Difficulty: Easy
 * Topics: Hash Table, String, Bit Manipulation, Sorting
 * Problem: https://leetcode.com/problems/find-the-difference/
 * Accepted: 2026-12-10 | Runtime: 3 ms | Memory: 42.8 MB
 */

class Solution {
    public char findTheDifference(String s, String t) {
        int[] dict=new int[26];
        for(int i=0;i<s.length();i++)
            dict[s.charAt(i)-'a']++;
        for(int i=0;i<t.length();i++)
            dict[t.charAt(i)-'a']--;
        for(int i=0;i<26;i++)
            if(dict[i]!=0)
                return (char)('a'+i);
        return ' ';
    }
}
