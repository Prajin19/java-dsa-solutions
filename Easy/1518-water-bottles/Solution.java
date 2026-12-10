/*
 * 1518. Water Bottles
 * Difficulty: Easy
 * Topics: Math, Simulation
 * Problem: https://leetcode.com/problems/water-bottles/
 * Accepted: 2026-06-29 | Runtime: 0 ms | Memory: 41.8 MB
 */

class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int re=numBottles;
        while(numBottles>=numExchange){
            int newBo=numBottles/numExchange;
            int rem=numBottles%numExchange;
            re+=newBo;
            numBottles=newBo+rem;
        }
        return re;
    }
}
