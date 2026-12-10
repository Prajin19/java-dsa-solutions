/*
 * 3884. First Matching Character From Both Ends
 * Difficulty: Easy
 * Topics: Two Pointers, String
 * Problem: https://leetcode.com/problems/first-matching-character-from-both-ends/
 * Accepted: 2026-12-04 | Runtime: 1 ms | Memory: 43 MB
 */

class Solution {
    public int firstMatchingIndex(String s) {
        int left=0,right=s.length()-1;
        while(left<=right){
            if(s.charAt(left)==s.charAt(right)){
                return left;
            }else{
                left++;
                right--;
            }
        }
        return -1;
    }
}
