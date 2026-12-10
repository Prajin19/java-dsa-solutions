/*
 * 1051. Height Checker
 * Difficulty: Easy
 * Topics: Array, Sorting, Counting Sort, Bubble Sort
 * Problem: https://leetcode.com/problems/height-checker/
 * Accepted: 2026-02-04 | Runtime: 0 ms | Memory: 43.4 MB
 */

class Solution {
    public int heightChecker(int[] heights) {
        int[] count=new int[101];
        for(int height : heights)
            count[height]++;
        int result=0,index=0;
        for(int h=1;h<=100;h++){
            while(count[h]>0){
                if(heights[index]!=h)
                    result++;
                index++;
                count[h]--;
            }
        }
        return result;
    }
}
