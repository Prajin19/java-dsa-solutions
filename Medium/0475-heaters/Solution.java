/*
 * 475. Heaters
 * Difficulty: Medium
 * Topics: Array, Two Pointers, Binary Search, Sorting
 * Problem: https://leetcode.com/problems/heaters/
 * Accepted: 2026-11-28 | Runtime: 16 ms | Memory: 47 MB
 */

class Solution {
    public int findRadius(int[] houses, int[] heaters) {
        int res=0,last=-1,i=0;
        Arrays.sort(houses);
        Arrays.sort(heaters);
        for(int h : houses){
            while(i<heaters.length&&h>=heaters[i]){
                last=heaters[i];
                i++;
            }
            int x=Math.min(last==-1?Integer.MAX_VALUE:h-last,i>=heaters.length?Integer.MAX_VALUE:heaters[i]-h);
            res=Math.max(res,x);
        }
        return res;
    }
}
