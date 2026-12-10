/*
 * 2810. Faulty Keyboard
 * Difficulty: Easy
 * Topics: String, Simulation
 * Problem: https://leetcode.com/problems/faulty-keyboard/
 * Accepted: 2026-11-26 | Runtime: 5 ms | Memory: 45.4 MB
 */

class Solution {
    public String finalString(String s) {
        StringBuilder sb=new StringBuilder();
        for(char c : s.toCharArray()){
            if(c=='i')
                sb.reverse();
            else
                sb.append(c);
        }
        return sb.toString();
    }
}
