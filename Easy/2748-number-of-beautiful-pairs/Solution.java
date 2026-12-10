/*
 * 2748. Number of Beautiful Pairs
 * Difficulty: Easy
 * Topics: Array, Hash Table, Math, Counting, Number Theory
 * Problem: https://leetcode.com/problems/number-of-beautiful-pairs/
 * Accepted: 2026-11-17 | Runtime: 13 ms | Memory: 46.2 MB
 */

class Solution {
    public int countBeautifulPairs(int[] nums) {
        int res=0;
        for(int i=0;i<nums.length-1;i++){
            int d=nums[i];
            while(d>=10){
                d/=10;
            }
            for(int j=i+1;j<nums.length;j++){
                int e=nums[j]%10;
                if(gcd(Math.max(d,e),Math.min(d,e))==1)
                    res++;
            }
        }
        return res;
    }
    private int gcd(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
}
