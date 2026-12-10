/*
 * 345. Reverse Vowels of a String
 * Difficulty: Easy
 * Topics: Two Pointers, String
 * Problem: https://leetcode.com/problems/reverse-vowels-of-a-string/
 * Accepted: 2026-07-02 | Runtime: 2 ms | Memory: 46.8 MB
 */

class Solution {
    public String reverseVowels(String s) {
        char[] sa=s.toCharArray();
        int left=0,right=sa.length-1;
        while(left<right){
            while(left<right&&!isVowel(sa[left])){
                left++;
            }
            while(left<right&&!isVowel(sa[right])){
                right--;
            }
            char temp=sa[left];
            sa[left]=sa[right];
            sa[right]=temp;
            left++;
            right--;
        }
        return new String(sa);
    }
    boolean isVowel(char c){
        return c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U';
    }
}
