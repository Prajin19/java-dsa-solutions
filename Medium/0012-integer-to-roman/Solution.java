/*
 * 12. Integer to Roman
 * Difficulty: Medium
 * Topics: Hash Table, Math, String
 * Problem: https://leetcode.com/problems/integer-to-roman/
 * Accepted: 2026-11-10 | Runtime: 7 ms | Memory: 45.7 MB
 */

class Solution {
    public String intToRoman(int num) {
        int[]    values  = {1000, 900, 500, 400, 100, 90,  
  50, 40, 10, 9, 5, 4, 1};                                     
            String[] symbols = {"M","CM","D","CD","C","XC","L",
  "XL","X","IX","V","IV","I"};                                 
                                                               
            StringBuilder result = new StringBuilder();        
                                                               
            for (int i = 0; i < values.length; i++) {          
                while (num >= values[i]) {                     
                    result.append(symbols[i]);                 
                    num -= values[i];                          
                }                                              
            }                                                  
                                                               
            return result.toString();
    }
}
