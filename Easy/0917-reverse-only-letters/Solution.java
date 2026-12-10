/*
 * 917. Reverse Only Letters
 * Difficulty: Easy
 * Topics: Two Pointers, String
 * Problem: https://leetcode.com/problems/reverse-only-letters/
 * Accepted: 2026-11-26 | Runtime: 0 ms | Memory: 42.3 MB
 */

class Solution {
    public String reverseOnlyLetters(String s) {
        char[] sa=s.toCharArray();
        int left=0,right=sa.length-1;
        while(left<right){
            while(left<right&&!Character.isLetter(sa[left])){
                left++;
            }
            while(left<right&&!Character.isLetter(sa[right])){
                right--;
            }
            char c=sa[left];
            sa[left++]=sa[right];
            sa[right--]=c;
        }
        return new String(sa);
    }
}
