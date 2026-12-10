/*
 * 443. String Compression
 * Difficulty: Medium
 * Topics: Two Pointers, String
 * Problem: https://leetcode.com/problems/string-compression/
 * Accepted: 2026-11-26 | Runtime: 1 ms | Memory: 45.3 MB
 */

class Solution {
    public int compress(char[] chars) {
        int i=0,j=0,n=chars.length;
        while(i<n){
            char c=chars[i];
            int count=0;
            while(i<n){
                if(chars[i]==c){
                    i++;
                    count++;
                }else{
                    break;
                }
            }
            chars[j++]=c;
            if(count>1){
                for(char d : String.valueOf(count).toCharArray()){
                    chars[j++]=d;
                }
            }
        }
        return j;
    }
}
