/*
 * 1497. Check If Array Pairs Are Divisible by k
 * Difficulty: Medium
 * Topics: Array, Hash Table, Counting
 * Problem: https://leetcode.com/problems/check-if-array-pairs-are-divisible-by-k/
 * Accepted: 2026-11-28 | Runtime: 4 ms | Memory: 84 MB
 */

class Solution {
    public boolean canArrange(int[] arr, int k) {
        int[] rem=new int[k];
        for(int a : arr){
            rem[((a%k)+k)%k]++;
        }
        if(rem[0]%2!=0)
            return false;
        for(int i=1;i<k;i++){
            if(rem[i]!=rem[k-i])
                return false;
        }
        return true;
    }
}
