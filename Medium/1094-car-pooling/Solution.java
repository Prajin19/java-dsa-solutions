/*
 * 1094. Car Pooling
 * Difficulty: Medium
 * Topics: Array, Sorting, Heap (Priority Queue), Simulation, Prefix Sum
 * Problem: https://leetcode.com/problems/car-pooling/
 * Accepted: 2026-11-04 | Runtime: 2 ms | Memory: 45.9 MB
 */

class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] netChange=new int[1001];
        for(int[] t : trips){
            netChange[t[1]]+=t[0];
            netChange[t[2]]-=t[0];
        }
        int currLoad=0;
        for(int i=0;i<1001;i++){
            currLoad+=netChange[i];
            if(currLoad>capacity)
                return false;
        }
        return true;
    }
}
