/*
 * 22. Generate Parentheses
 * Difficulty: Medium
 * Topics: String, Dynamic Programming, Backtracking, Bracket Sequences
 * Problem: https://leetcode.com/problems/generate-parentheses/
 * Accepted: 2026-01-29 | Runtime: 0 ms | Memory: 44.1 MB
 */

class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result=new ArrayList<>();
        backtrack(result,new StringBuilder(),0,0,n);
        return result;
    }
    private void backtrack(List<String> res,StringBuilder sb,int open,int end,int max){
        if(sb.length()==max*2){
            res.add(sb.toString());
            return;
        }
        if(open<max){
            sb.append("(");
            backtrack(res,sb,open+1,end,max);
            sb.deleteCharAt(sb.length()-1);
        }
        if(end<open){
            sb.append(")");
            backtrack(res,sb,open,end+1,max);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}
