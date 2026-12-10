/*
 * 228. Summary Ranges
 * Difficulty: Easy
 * Topics: Array
 * Problem: https://leetcode.com/problems/summary-ranges/
 * Accepted: 2026-11-14 | Runtime: 3 ms | Memory: 42.7 MB
 */

class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> ans=new ArrayList<>();
        int i=0,j;
        while(i<nums.length){
            int start=nums[i];
            j=i;
            while(j+1<nums.length&&nums[j+1]==nums[j]+1){
                j++;
            }
            if(nums[j]==start){
                ans.add(String.valueOf(start));
            }else{
                ans.add(start+"->"+nums[j]);
            }
            i=j+1;
        }
        return ans;
    }
}
