/*
 * 1207. Unique Number of Occurrences
 * Difficulty: Easy
 * Topics: Array, Hash Table
 * Problem: https://leetcode.com/problems/unique-number-of-occurrences/
 * Accepted: 2026-10-24 | Runtime: 2 ms | Memory: 43.2 MB
 */

class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int num : arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        Set<Integer> set=new HashSet<>();
        for(int num : map.values()){
            if(set.contains(num))
                return false;
            set.add(num);
        }
        return true;
    }
}
