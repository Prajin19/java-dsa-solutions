/*
 * 541. Reverse String II
 * Difficulty: Easy
 * Topics: Two Pointers, String
 * Problem: https://leetcode.com/problems/reverse-string-ii/
 * Accepted: 2026-11-26 | Runtime: 1 ms | Memory: 44 MB
 */

class Solution {
    public String reverseStr(String s, int k) {
        char[] sa=s.toCharArray();
        for(int i=0;i<sa.length;i+=2*k){
            if(i+k-1<sa.length)
                reverse(sa,i,i+k-1);
            else
                reverse(sa,i,sa.length-1);
        }
        return new String(sa);
    }
    private void reverse(char[] sa,int i,int j){
        while(i<j){
            char c=sa[i];
            sa[i++]=sa[j];
            sa[j--]=c;
        }
    }
}
