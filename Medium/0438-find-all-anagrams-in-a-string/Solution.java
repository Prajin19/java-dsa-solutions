/*
 * 438. Find All Anagrams in a String
 * Difficulty: Medium
 * Topics: Hash Table, String, Sliding Window
 * Problem: https://leetcode.com/problems/find-all-anagrams-in-a-string/
 * Accepted: 2026-11-11 | Runtime: 10 ms | Memory: 46.2 MB
 */

class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int m=s.length(),n=p.length();
        int[] sarr=new int[26],parr=new int[26];
        if(m<n)
            return new ArrayList<>();
        for(int i=0;i<n;i++){
            sarr[s.charAt(i)-'a']++;
            parr[p.charAt(i)-'a']++;
        }
        List<Integer> res=new ArrayList<>();
        if(Arrays.equals(sarr,parr)){
            res.add(0);
        }
        int l=1,r=n-1;
        while(r<m-1){
            sarr[s.charAt(l-1)-'a']--;
            sarr[s.charAt(r+1)-'a']++;
            if(Arrays.equals(sarr,parr))
                res.add(l);
            l++;
            r++;
        }
        return res;
    }
}
