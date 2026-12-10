/*
 * 39. Combination Sum
 * Difficulty: Medium
 * Topics: Array, Backtracking
 * Problem: https://leetcode.com/problems/combination-sum/
 * Accepted: 2026-01-29 | Runtime: 3 ms | Memory: 45.7 MB
 */

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates,target,0,new ArrayList<>(),res);
        return res;
    }
    private void backtrack(int[] c,int t,int s,List<Integer> curr,List<List<Integer>> res){
        if(t==0){
            res.add(new ArrayList<>(curr));
            return;
        }
        for(int i=s;i<c.length;i++){
            if(c[i]>t)
            break;
            curr.add(c[i]);
            backtrack(c,t-c[i],i,curr,res);
            curr.remove(curr.size()-1);
        }
    }
}
