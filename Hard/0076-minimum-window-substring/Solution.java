/*
 * 76. Minimum Window Substring
 * Difficulty: Hard
 * Topics: Hash Table, String, Sliding Window
 * Problem: https://leetcode.com/problems/minimum-window-substring/
 * Accepted: 2026-03-31 | Runtime: 2 ms | Memory: 46.3 MB
 */

class Solution {
    public String minWindow(String s, String t) {
        if(s==null||t==null||s.length()==0||t.length()==0||s.length()<t.length())
            return "";
        int map[]=new int[128];
        for(char c: t.toCharArray())
            map[c]++;
        int start=0,end=0,count=t.length(),startIndex=0;
        int minLength=Integer.MAX_VALUE;
        char[] charArr=s.toCharArray();
        while(end<charArr.length){
            if(map[charArr[end++]]-->0)
                count--;
            while(count==0){
                if(end-start<minLength){
                    startIndex=start;
                    minLength=end-start;
                }
                if(map[charArr[start++]]++==0)
                    count++;
            }
        }
        return minLength==Integer.MAX_VALUE?"":s.substring(startIndex,startIndex+minLength);
    }
}
