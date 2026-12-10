/*
 * 90. Subsets II
 * Difficulty: Medium
 * Topics: Array, Backtracking, Bit Manipulation
 * Problem: https://leetcode.com/problems/subsets-ii/
 * Accepted: 2026-11-12 | Runtime: 3 ms | Memory: 44.7 MB
 */

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(nums);
        helper(nums,new ArrayList<>(),res,0);
        return res;
    }
    private void helper(int[] nums,List<Integer> l,List<List<Integer>> res,int idx){
        res.add(new ArrayList<>(l));
        for(int i=idx;i<nums.length;i++){
            if(i!=idx&&nums[i]==nums[i-1])
                continue;
            l.add(nums[i]);
            helper(nums,l,res,i+1);
            l.remove(l.size()-1);
        }
    }
}
