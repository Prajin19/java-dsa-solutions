/*
 * 3732. Maximum Product of Three Elements After One Replacement
 * Difficulty: Medium
 * Topics: Array, Math, Greedy, Sorting
 * Problem: https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/
 * Accepted: 2026-12-12 | Runtime: 21 ms | Memory: 95.5 MB
 */

class Solution {
    public long maxProduct(int[] nums) {
        long m1=0,m2=0;
        for(int num : nums){
            if(Math.abs(num)>m1){
                m2=m1;
                m1=Math.abs(num);
                System.out.println(m2+" "+m1);
            }else if(Math.abs(num)>m2){
                m2=Math.abs(num);
            }
        }
        return m1*m2*100000;
    }
}
