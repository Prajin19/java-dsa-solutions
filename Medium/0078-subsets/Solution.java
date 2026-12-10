/*
 * 78. Subsets
 * Difficulty: Medium
 * Topics: Array, Backtracking, Bit Manipulation
 * Problem: https://leetcode.com/problems/subsets/
 * Accepted: 2026-09-19 | Runtime: 1 ms | Memory: 44 MB
 */

class Solution {
    List<List<Integer>> res=new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        backtrack(nums,0,new ArrayList<>());
        return res;
    }
    private void backtrack(int[] nums,int ind,List<Integer> list){
        res.add(new ArrayList<>(list));
        for(int i=ind;i<nums.length;i++){
            list.add(nums[i]);
            backtrack(nums,i+1,list);
            list.remove(list.size()-1);
        }
    }
}
