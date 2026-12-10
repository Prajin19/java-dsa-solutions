/*
 * 567. Permutation in String
 * Difficulty: Medium
 * Topics: Hash Table, Two Pointers, String, Sliding Window
 * Problem: https://leetcode.com/problems/permutation-in-string/
 * Accepted: 2026-12-06 | Runtime: 5 ms | Memory: 43.1 MB
 */

class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) 
            return false;
        int[] freq = new int[26];
        for(char ch : s1.toCharArray())
            freq[ch-'a']++;
        int k = s1.length();
        for(int i = 0; i < k; i++)
            freq[s2.charAt(i)-'a']--;
        if(isValid(freq)) return true;
        for(int i = k; i < s2.length(); i++) {
            freq[s2.charAt(i)-'a']--;
            freq[s2.charAt(i-k)-'a']++;
            if(isValid(freq)) return true;
        }

        return false;
    }

    public boolean isValid(int[] freq) {
        for(int i : freq) {
            if(i != 0)
                return false;
        }
        return true;
    }
}
