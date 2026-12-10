/*
 * 1170. Compare Strings by Frequency of the Smallest Character
 * Difficulty: Medium
 * Topics: Array, Hash Table, String, Binary Search, Sorting
 * Problem: https://leetcode.com/problems/compare-strings-by-frequency-of-the-smallest-character/
 * Accepted: 2026-02-08 | Runtime: 5 ms | Memory: 46.8 MB
 */

class Solution {
    public int[] numSmallerByFrequency(String[] queries, String[] words) {
        int[] wordFreq=new int[words.length];
        int i=0;
        for(String word : words){
            wordFreq[i++]=freqOfSmall(word);
        }
        Arrays.sort(wordFreq);
        i=0;
        int[] res=new int[queries.length];
        for(String q : queries){
            int fre=freqOfSmall(q);
            int idx=binarySearch(wordFreq,fre);
            res[i++]=words.length-idx;
        }
        return res;
    }
    private int freqOfSmall(String word){
        int[] freq=new int[26];
        for(char w : word.toCharArray()){
            freq[w-'a']++;
        }
        for(int f : freq){
            if(f>0)
                return f;
        }
        return 1;
    }
    private int binarySearch(int[] wordfreq,int search){
        int left=0,right=wordfreq.length;
        while(left<right){
            int mid=left+(right-left)/2;
            if(wordfreq[mid]<=search)
                left=mid+1;
            else
                right=mid;
        }
        return left;
    }
}
