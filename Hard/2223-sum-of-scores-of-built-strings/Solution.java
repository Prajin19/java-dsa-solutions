/*
 * 2223. Sum of Scores of Built Strings
 * Difficulty: Hard
 * Topics: String, Binary Search, Rolling Hash, Suffix Array, String Matching, Hash Function, Z Algorithm, Knuth–Morris–Pratt Algorithm
 * Problem: https://leetcode.com/problems/sum-of-scores-of-built-strings/
 * Accepted: 2026-02-14 | Runtime: 9 ms | Memory: 48.1 MB
 */

class Solution {
    public long sumScores(String s) {
        int n=s.length();
        int[] Z=new int[n];
        char[] input=s.toCharArray();
        int left=0,right=0;
        for(int i=1;i<n;i++){
            if(i>right){
                left=right=i;
                while(right<n&&input[right]==input[right-left])
                    right++;
                Z[i]=right-left;
                right--;
            }else{
                int k=i-left;
                if(Z[k]<right-i+1)
                    Z[i]=Z[k];
                else{
                    left=i;
                    while(right<n&&input[right]==input[right-left])
                        right++;
                    Z[i]=right-left;
                    right--;
                }
            }
        }
        long sum=n;
        for(int c : Z)
            sum+=c;
        return sum;
    }
}
