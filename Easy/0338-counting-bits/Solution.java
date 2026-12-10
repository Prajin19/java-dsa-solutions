/*
 * 338. Counting Bits
 * Difficulty: Easy
 * Topics: Dynamic Programming, Bit Manipulation
 * Problem: https://leetcode.com/problems/counting-bits/
 * Accepted: 2026-11-17 | Runtime: 2 ms | Memory: 48.3 MB
 */

class Solution {
    public int[] countBits(int n) {
        int[] res=new int[n+1];
        for(int i=0;i<=n;i++){
            if(i==0){
                res[i]=0;
                continue;
            }
            if(i==1){
                res[i]=1;
                continue;
            }
            res[i]=res[i>>1]+(i&1);
        }
        return res;
    }
}
