/*
 * 462. Minimum Moves to Equal Array Elements II
 * Difficulty: Medium
 * Topics: Array, Math, Sorting
 * Problem: https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/
 * Accepted: 2026-12-02 | Runtime: 9 ms | Memory: 46.6 MB
 */

class Solution {
    public int minMoves2(int[] nums) {
        int res=0,n=nums.length;
        Arrays.sort(nums);
        int med=n%2==1?nums[n/2]:(nums[n/2-1]+nums[n/2])/2;
        for(int num : nums){
            res+=Math.abs(num-med);
        }
        return res;
    }
}
