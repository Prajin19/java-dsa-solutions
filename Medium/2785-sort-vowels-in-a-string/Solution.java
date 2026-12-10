/*
 * 2785. Sort Vowels in a String
 * Difficulty: Medium
 * Topics: String, Sorting
 * Problem: https://leetcode.com/problems/sort-vowels-in-a-string/
 * Accepted: 2026-09-19 | Runtime: 52 ms | Memory: 50.2 MB
 */

class Solution {
    public String sortVowels(String s) {
        List<Character> vowels=new ArrayList<>();
        for(char c : s.toCharArray()){
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U')
                vowels.add(c);
        }
        Collections.sort(vowels);
        StringBuilder sb=new StringBuilder();
        int index=0;
        for(char c : s.toCharArray()){
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U'){
                sb.append(vowels.get(index++));
            }else{
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
