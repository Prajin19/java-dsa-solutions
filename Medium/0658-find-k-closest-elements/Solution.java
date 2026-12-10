/*
 * 658. Find K Closest Elements
 * Difficulty: Medium
 * Topics: Array, Two Pointers, Binary Search, Sliding Window, Sorting, Heap (Priority Queue)
 * Problem: https://leetcode.com/problems/find-k-closest-elements/
 * Accepted: 2026-11-27 | Runtime: 4 ms | Memory: 47.3 MB
 */

class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int n=arr.length,left=0,right=n-k;
        while(left<right){
            int mid=left+(right-left)/2;
            if(x-arr[mid]>arr[mid+k]-x){
                left=mid+1;
            }else{
                right=mid;
            }
        }
        List<Integer> res=new ArrayList<>();
        for(int i=left;i<left+k;i++){
            res.add(arr[i]);
        }
        return res;
    }
}
