/*
 * 899. Orderly Queue
 * Difficulty: Hard
 * Topics: Math, String, Sorting, Lexicographically Minimal String Rotation
 * Problem: https://leetcode.com/problems/orderly-queue/
 * Accepted: 2026-03-10 | Runtime: 3 ms | Memory: 46.1 MB
 */

class Solution {
    public String orderlyQueue(String s, int k) {
        if(k>1){
            char tempArray[] = s.toCharArray();
            Arrays.sort(tempArray);
            return new String(tempArray);
        } else {
            String ans  = s;
            for(int i=0;i< s.length(); i++){
                s = s.substring(1) + s.substring(0,1);
                if(ans.compareTo(s) >0){
                    ans = s;
                }
            }
            return ans;
        }
    }
}
