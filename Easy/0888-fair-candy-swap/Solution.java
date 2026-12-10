/*
 * 888. Fair Candy Swap
 * Difficulty: Easy
 * Topics: Array, Hash Table, Binary Search, Sorting
 * Problem: https://leetcode.com/problems/fair-candy-swap/
 * Accepted: 2026-12-06 | Runtime: 9 ms | Memory: 47.8 MB
 */

class Solution {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int asum=0,bsum=0;
        Set<Integer> seen=new HashSet<>();
        for(int a : aliceSizes)
            asum+=a;
        for(int b : bobSizes){
            bsum+=b;
            seen.add(b);
        }
        int diff=(bsum-asum)/2;
        for(int a : aliceSizes){
            if(seen.contains(a+diff))
                return new int[]{a,a+diff};
        }
        return new int[]{};
    }
}
