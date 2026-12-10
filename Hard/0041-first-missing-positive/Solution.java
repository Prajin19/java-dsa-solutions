/*
 * 41. First Missing Positive
 * Difficulty: Hard
 * Topics: Array, Hash Table
 * Problem: https://leetcode.com/problems/first-missing-positive/
 * Accepted: 2026-12-04 | Runtime: 19 ms | Memory: 116.1 MB
 */

class Solution {
    public int firstMissingPositive(int[] nums) {
        Set<Integer> seen=new HashSet<>();
        for(int num : nums){
            if(num>0){
                seen.add(num);
            }
        }
        for(int i=1;i<Integer.MAX_VALUE;i++){
            if(!seen.contains(i))
                return i;
        }
        return -1;
    }
}
