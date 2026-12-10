/*
 * 414. Third Maximum Number
 * Difficulty: Easy
 * Topics: Array, Sorting
 * Problem: https://leetcode.com/problems/third-maximum-number/
 * Accepted: 2026-02-04 | Runtime: 1 ms | Memory: 44.7 MB
 */

class Solution {
    public int thirdMax(int[] nums) {
        long a=Long.MIN_VALUE, b=Long.MIN_VALUE, c=Long.MIN_VALUE;
        for(int num : nums){
            if(num>a){
                c=b;
                b=a;
                a=num;
            }
            else if(num>b&&num<a){
                c=b;
                b=num;
            }
            else if(num>c&&num<b)
                c=num;
        }
        return c==Long.MIN_VALUE?(int)a:(int)c;
    }
}
