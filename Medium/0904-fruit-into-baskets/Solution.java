/*
 * 904. Fruit Into Baskets
 * Difficulty: Medium
 * Topics: Array, Hash Table, Sliding Window
 * Problem: https://leetcode.com/problems/fruit-into-baskets/
 * Accepted: 2026-12-07 | Runtime: 8 ms | Memory: 61.6 MB
 */

class Solution {
    public int totalFruit(int[] fruits) {
        int ans=0,left=0,types=0;
        int[] freq=new int[fruits.length];
        for(int right=0;right<fruits.length;right++){
            if(freq[fruits[right]]==0)
                types++;
            freq[fruits[right]]++;
            while(types>2){
                freq[fruits[left]]--;
                if(freq[fruits[left]]==0)
                    types--;
                left++;
            }
            ans=Math.max(ans,right-left+1);
        }
        return ans;
    }
}
