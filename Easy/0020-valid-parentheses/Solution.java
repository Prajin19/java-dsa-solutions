/*
 * 20. Valid Parentheses
 * Difficulty: Easy
 * Topics: String, Stack, Bracket Sequences
 * Problem: https://leetcode.com/problems/valid-parentheses/
 * Accepted: 2026-02-02 | Runtime: 3 ms | Memory: 43.6 MB
 */

class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if (ch == ')' && top != '(') {
                    return false;
                }
                if (ch == ']' && top != '[') {
                    return false;
                }
                if (ch == '}' && top != '{') {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
