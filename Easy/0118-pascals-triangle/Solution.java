/*
 * 118. Pascal's Triangle
 * Difficulty: Easy
 * Topics: Array, Dynamic Programming
 * Problem: https://leetcode.com/problems/pascals-triangle/
 * Accepted: 2026-11-14 | Runtime: 1 ms | Memory: 42.6 MB
 */

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res=new ArrayList<>();
        for(int i=0;i<numRows;i++)
            res.add(addRow(i));
        return res;
    }
    private List<Integer> addRow(int row){
        List<Integer> res=new ArrayList<>();
        int val=1;
        for(int i=0;i<=row;i++){
            res.add(val);
            val*=row-i;
            val/=i+1;
        }
        return res;
    }
}
