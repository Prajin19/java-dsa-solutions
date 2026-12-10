/*
 * 6. Zigzag Conversion
 * Difficulty: Medium
 * Topics: String
 * Problem: https://leetcode.com/problems/zigzag-conversion/
 * Accepted: 2026-11-09 | Runtime: 3 ms | Memory: 46.2 MB
 */

class Solution {
    public String convert(String s, int numRows) {
        if(s==null||numRows<=1||s.length()<=numRows)
            return s;
        int n=s.length(),cycle=2*numRows-2;
        StringBuilder res=new StringBuilder();
        for(int r=0;r<numRows;r++){
            for(int i=r;i<n;i+=cycle){
                res.append(s.charAt(i));
                int mid=i+(cycle-2*r);
                if(r!=0&&r!=numRows-1&&mid<n)
                    res.append(s.charAt(mid));
            }
        }
        return res.toString();
    }
}
