/*
 * 1431. Kids With the Greatest Number of Candies
 * Difficulty: Easy
 * Topics: Array
 * Problem: https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/
 * Accepted: 2026-10-24 | Runtime: 1 ms | Memory: 43.1 MB
 */

class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> res=new ArrayList<>();
        int max=Integer.MIN_VALUE;
        for(int c : candies)
            max=Math.max(c,max);
        for(int c : candies){
            if(c+extraCandies>=max)
                res.add(true);
            else
                res.add(false);
        }
        return res;
    }
}
