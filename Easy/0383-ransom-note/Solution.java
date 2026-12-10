/*
 * 383. Ransom Note
 * Difficulty: Easy
 * Topics: Hash Table, String, Counting
 * Problem: https://leetcode.com/problems/ransom-note/
 * Accepted: 2026-09-11 | Runtime: 1 ms | Memory: 46.6 MB
 */

class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
		if (ransomNote.length() > magazine.length()) return false;
        int[] alphabets_counter = new int[26];
        
        for (char c : magazine.toCharArray())
            alphabets_counter[c-'a']++;

        for (char c : ransomNote.toCharArray()){
            if (alphabets_counter[c-'a'] == 0) return false;
            alphabets_counter[c-'a']--;
        }
        return true;
    }
}
