/*
 * 455. Assign Cookies
 * Difficulty: Easy
 * Topics: Array, Two Pointers, Greedy, Sorting, Quicksort
 * Problem: https://leetcode.com/problems/assign-cookies/
 * Accepted: 2026-11-04 | Runtime: 16 ms | Memory: 51 MB
 */

class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int i=0,j=0,c=0;
        while(i<g.length&&j<s.length){
            if(g[i]>s[j])
                j++;
            else{
                j++;
                c++;
                i++;
            }
        }
        return c;
    }
}
