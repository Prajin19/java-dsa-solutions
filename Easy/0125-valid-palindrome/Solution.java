/*
 * 125. Valid Palindrome
 * Difficulty: Easy
 * Topics: Two Pointers, String
 * Problem: https://leetcode.com/problems/valid-palindrome/
 * Accepted: 2026-01-29 | Runtime: 2 ms | Memory: 44.2 MB
 */

class Solution {
    public boolean isPalindrome(String s) {
        if(s==null || s.length()==0)
        return true;
        int i=0;
        int j=s.length()-1;
        while(i<j){
            if(!Character.isLetterOrDigit(s.charAt(i)))
            i++;
            else if(!Character.isLetterOrDigit(s.charAt(j)))
            j--;
            else{
                if(Character.toLowerCase(s.charAt(i))!=Character.toLowerCase(s.charAt(j)))
                return false;
                i++;
                j--;
            }
        }
        return true;
    }
}
