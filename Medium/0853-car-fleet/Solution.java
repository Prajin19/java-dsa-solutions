/*
 * 853. Car Fleet
 * Difficulty: Medium
 * Topics: Array, Stack, Sorting, Monotonic Stack
 * Problem: https://leetcode.com/problems/car-fleet/
 * Accepted: 2026-12-07 | Runtime: 66 ms | Memory: 160.5 MB
 */

class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        double[] cars=new double[target+1];
        for(int i=0;i<position.length;i++){
            cars[position[i]]=(double)(target-position[i])/speed[i];
        }
        int ans=0;
        double prev=0;
        for(int i=target;i>=0;i--){
            double time=cars[i];
            if(time>prev){
                ans++;
                prev=time;
            }
        }
        return ans;
    }
}
