/*
 * 300. Longest Increasing Subsequence
 * Difficulty: Medium
 * Topics: Array, Binary Search, Dynamic Programming, Longest Increasing Subsequence
 * Problem: https://leetcode.com/problems/longest-increasing-subsequence/
 * Accepted: 2026-12-04 | Runtime: 7 ms | Memory: 45.9 MB
 */

class Solution {
    public int lengthOfLIS(int[] nums) {
        List<Integer> res=new ArrayList<>();
        for(int n : nums){
            if(res.isEmpty()||res.get(res.size()-1)<n){
                res.add(n);
            }else{
                int idx=binarysearch(res,n);
                res.set(idx,n);
            }
        }
        return res.size();
    }
    private int binarysearch(List<Integer> arr,int target){
        int left=0,right=arr.size()-1;
        while(left<=right){
            int mid=(left+right)/2;
            if(arr.get(mid)==target){
                return mid;
            }else if(arr.get(mid)<target){
                left=mid+1;
            }else{
                right=mid-1;
            }
        }
        return left;
    }
}
