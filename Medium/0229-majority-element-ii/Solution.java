/*
 * 229. Majority Element II
 * Difficulty: Medium
 * Topics: Array, Hash Table, Sorting, Counting, Boyer–Moore Majority Vote Algorithm
 * Problem: https://leetcode.com/problems/majority-element-ii/
 * Accepted: 2026-12-05 | Runtime: 2 ms | Memory: 52.2 MB
 */

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> res=new ArrayList<>();
        int h1=0,h2=0,c1=0,c2=0;
        for(int num : nums){
            if(num==h1){
                c1++;
            }else if(num==h2){
                c2++;
            }else if(c1==0&&num!=h1){
                c1=1;
                h1=num;
            }else if(c2==0&&num!=h2){
                c2=1;
                h2=num;
            } else{
                c1--;
                c2--;
            }
        }
        c1=0;
        c2=0;
        for(int num : nums){
            if(num==h1)
                c1++;
            else if(num==h2)
                c2++;
        }
        if(c1>nums.length/3)
            res.add(h1);
        if(c2>nums.length/3)
            res.add(h2);
        return res;
    }
}
