/*
 * 941. Valid Mountain Array
 * Difficulty: Easy
 * Topics: Array
 * Problem: https://leetcode.com/problems/valid-mountain-array/
 * Accepted: 2026-12-04 | Runtime: 2 ms | Memory: 47.1 MB
 */

class Solution {
    public boolean validMountainArray(int[] arr) {
        if(arr.length<3)
            return false;
        int idx=0;
        while(idx<arr.length-1&&arr[idx]<arr[idx+1]){
            idx++;
        }
        if(idx==arr.length-1||idx==0)
            return false;
        while(idx<arr.length-1&&arr[idx]>arr[idx+1]){
            idx++;
        }
        if(idx==arr.length-1)
            return true;
        else
            return false;
    }
}
