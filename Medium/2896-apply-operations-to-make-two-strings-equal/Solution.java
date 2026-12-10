/*
 * 2896. Apply Operations to Make Two Strings Equal
 * Difficulty: Medium
 * Topics: String, Dynamic Programming
 * Problem: https://leetcode.com/problems/apply-operations-to-make-two-strings-equal/
 * Accepted: 2026-02-02 | Runtime: 1 ms | Memory: 43.7 MB
 */

class Solution {
    public int minOperations(String s1, String s2, int x) {
        int n = s1.length(), done = 0, inf = 1000000, one = inf, last = inf, two = inf;
        for (int i = 0; i < n; i++) {
            if (s1.charAt(i) == s2.charAt(i)) {
                last++;
                two++;
            } else if (done < n) {
                one = Math.min(done, two + 1);
                last = Math.min(done, two + x);
                done = two = inf;
            } else {
                done = Math.min(one + x, last + 1);
                two = one;
                one = last = inf;
            }
        }
        return done < inf ? done : -1;
    }
}
