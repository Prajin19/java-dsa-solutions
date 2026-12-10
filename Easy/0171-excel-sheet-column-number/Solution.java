/*
 * 171. Excel Sheet Column Number
 * Difficulty: Easy
 * Topics: Math, String
 * Problem: https://leetcode.com/problems/excel-sheet-column-number/
 * Accepted: 2026-11-09 | Runtime: 1 ms | Memory: 43.2 MB
 */

class Solution {
    public int titleToNumber(String columnTitle) {
        int res=0,len=columnTitle.length(),i=0;
        while(i<len){
            res*=26;
            res+=(columnTitle.charAt(i)-'A'+1);
            i++;
        }
        return res;
    }
}
