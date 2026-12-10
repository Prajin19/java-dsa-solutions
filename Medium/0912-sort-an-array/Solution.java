/*
 * 912. Sort an Array
 * Difficulty: Medium
 * Topics: Array, Divide and Conquer, Sorting, Heap (Priority Queue), Merge Sort, Bucket Sort, Radix Sort, Counting Sort
 * Problem: https://leetcode.com/problems/sort-an-array/
 * Accepted: 2026-02-04 | Runtime: 25 ms | Memory: 86.8 MB
 */

class Solution {
    public int[] sortArray(int[] nums) {
        mergesort(nums,0,nums.length-1);
        return nums;
    }
    private static void mergesort(int[] nums,int start,int end){
        if(start<end){
            int mid=start+(end-start)/2;
            mergesort(nums,start,mid);
            mergesort(nums,mid+1,end);
            merge(nums,start,mid,end);
        }
    }
    private static void merge(int[] nums,int start,int mid,int end){
        int[] temp=new int[end-start+1];
        int i=start,j=mid+1,k=0;
        while(i<=mid&&j<=end){
            if(nums[i]<=nums[j])
                temp[k++]=nums[i++];
            else
                temp[k++]=nums[j++];
        }
        while(i<=mid)
            temp[k++]=nums[i++];
        while(j<=end)
            temp[k++]=nums[j++];
        
        for(int x=0,y=start;x<temp.length;x++,y++)
            nums[y]=temp[x];
    }
}
