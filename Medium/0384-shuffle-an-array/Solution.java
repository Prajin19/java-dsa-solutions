/*
 * 384. Shuffle an Array
 * Difficulty: Medium
 * Topics: Array, Math, Design, Randomized
 * Problem: https://leetcode.com/problems/shuffle-an-array/
 * Accepted: 2026-11-28 | Runtime: 57 ms | Memory: 51.8 MB
 */

class Solution {
    int[] original;
    public Solution(int[] nums) {
        original=nums.clone();
    }
    
    public int[] reset() {
        return original.clone();
    }
    
    public int[] shuffle() {
        Random rand=new Random();
        int[] arr=original.clone();
        for(int i=arr.length-1;i>0;i--){
            int j=rand.nextInt(i+1);
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        }
        return arr;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(nums);
 * int[] param_1 = obj.reset();
 * int[] param_2 = obj.shuffle();
 */
