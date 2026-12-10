/*
 * 448. Find All Numbers Disappeared in an Array
 * Difficulty: Easy
 * Topics: Array, Hash Table
 * Problem: https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/
 * Accepted: 2026-11-09 | Runtime: 4 ms | Memory: 70 MB
 */

class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int[] presence=new int[nums.length+1];
        for(int num : nums){
            presence[num]=1;
        }
        List<Integer> res=new ArrayList<>();
        for(int i=1;i<=nums.length;i++)
            if(presence[i]==0)
                res.add(i);
        return res;
    }
}
