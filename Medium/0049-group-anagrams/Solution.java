/*
 * 49. Group Anagrams
 * Difficulty: Medium
 * Topics: Array, Hash Table, String, Sorting
 * Problem: https://leetcode.com/problems/group-anagrams/
 * Accepted: 2026-08-10 | Runtime: 7 ms | Memory: 50 MB
 */

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map=new HashMap<>();
        for(String str : strs){
            char[] word=str.toCharArray();
            Arrays.sort(word);
            String key=new String(word);
            map.computeIfAbsent(key,k->new ArrayList<>()).add(str);
        }
        return new ArrayList<>(map.values());
    }
}
