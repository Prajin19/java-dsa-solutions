/*
 * 680. Valid Palindrome II
 * Difficulty: Easy
 * Topics: Two Pointers, String, Greedy
 * Problem: https://leetcode.com/problems/valid-palindrome-ii/
 * Accepted: 2026-09-10 | Runtime: 4 ms | Memory: 47.9 MB
 */

class Solution {
    public boolean validPalindrome(String s) {
        int left=0,right=s.length()-1;
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return isValid(s,left+1,right)||isValid(s,left,right-1);
            }
            left++;
            right--;
        }
        return true;
    }
    private boolean isValid(String s,int left,int right){
        while(left<right){
            if(s.charAt(left)!=s.charAt(right))
                return false;
            left++;
            right--;
        }
        return true;
    }
}
