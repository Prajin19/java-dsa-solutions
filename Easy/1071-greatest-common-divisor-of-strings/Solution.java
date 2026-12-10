/*
 * 1071. Greatest Common Divisor of Strings
 * Difficulty: Easy
 * Topics: Math, String, Euclidean Algorithm, Greatest Common Divisor
 * Problem: https://leetcode.com/problems/greatest-common-divisor-of-strings/
 * Accepted: 2026-10-24 | Runtime: 1 ms | Memory: 42.7 MB
 */

class Solution {
    public String gcdOfStrings(String str1, String str2) {
        if(!(str1+str2).equals(str2+str1)){
            return "";
        }
        int gcd=gcd(str1.length(),str2.length());
        return str1.substring(0,gcd);
    }
    int gcd(int a, int b){
        return b==0?a:gcd(b,a%b);
    }
}
