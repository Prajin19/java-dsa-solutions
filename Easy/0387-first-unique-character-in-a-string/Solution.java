/*
 * 387. First Unique Character in a String
 * Difficulty: Easy
 * Topics: Hash Table, String, Queue, Counting
 * Problem: https://leetcode.com/problems/first-unique-character-in-a-string/
 * Accepted: 2026-11-30 | Runtime: 6 ms | Memory: 46.3 MB
 */

class Solution {
    public int firstUniqChar(String s) {
        int[] freq=new int[26];
        for(char c : s.toCharArray()){
            freq[c-'a']++;
        }
        for(int i=0;i<s.length();i++){
            if(freq[s.charAt(i)-'a']==1)
                return i;
        }
        return -1;
    }
}
