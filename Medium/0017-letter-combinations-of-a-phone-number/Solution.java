/*
 * 17. Letter Combinations of a Phone Number
 * Difficulty: Medium
 * Topics: Hash Table, String, Backtracking
 * Problem: https://leetcode.com/problems/letter-combinations-of-a-phone-number/
 * Accepted: 2026-01-29 | Runtime: 0 ms | Memory: 43.7 MB
 */

class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> res=new ArrayList<>();
        String[] phone={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        backtrack(res,new StringBuilder(),digits,0,phone);
        return res;
    }
    private void backtrack(List<String> res,StringBuilder curr,String dig,int index,String[] phone){
        if(curr.length()==dig.length()){
            res.add(curr.toString());
            return; 
        }
        char ch=dig.charAt(index);
        String st1=phone[ch-'0'];
        for(char c: st1.toCharArray()){
            curr.append(c);
            backtrack(res,curr,dig,index+1,phone);
            curr.deleteCharAt(curr.length()-1);
        }
    }
}
