/*
 * 15. 3Sum
 * Difficulty: Medium
 * Topics: Array, Two Pointers, Sorting
 * Problem: https://leetcode.com/problems/3sum/
 * Accepted: 2026-03-30 | Runtime: 30 ms | Memory: 59 MB
 */

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            if(i>0&&nums[i]==nums[i-1])
                continue;
            int j=i+1;
            int k=nums.length-1;
            while(j<k){
                int total=nums[i]+nums[j]+nums[k];
                if(total<0)
                    j++;
                else if(total>0)
                    k--;
                else{
                    res.add(Arrays.asList(nums[i],nums[j],nums[k]));
                    j++;
                    while(j<k&&nums[j]==nums[j-1])
                        j++;
                }
            }
        }
        return res;
    }
}
