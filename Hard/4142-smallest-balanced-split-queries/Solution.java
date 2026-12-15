/*
 * 4142. Smallest Balanced Split Queries
 * Difficulty: Hard
 * Topics: -
 * Problem: https://leetcode.com/problems/smallest-balanced-split-queries/
 * Accepted: 2026-12-15 | Runtime: 60 ms | Memory: 128.2 MB
 */

class Solution {
    public int[] balancedSplits(String s, String[] queries) {
        int[] fst = new int[26], lst = new int[26];
        Arrays.fill(fst, -1);
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            if (fst[c] < 0) fst[c] = i;
            lst[c] = i;
        }
        List<Integer> ind = new ArrayList<>();
        for (int c = 0; c < 26; c++)
            if (fst[c] >= 0) {
                ind.add(fst[c]);
                ind.add(lst[c]);
            }
        Collections.sort(ind);
        Map<String, Integer> memo = new HashMap<>();
        int[] res = new int[queries.length];
        for (int j = 0; j < queries.length; j++)
            res[j] = memo.computeIfAbsent(queries[j], q -> solve(s, ind, q));
        return res;
    }

    private int solve(String s, List<Integer> ind, String q) {
        List<Integer> idx = new ArrayList<>();
        for (int i : ind)
            if (q.charAt(0) <= s.charAt(i) && s.charAt(i) <= q.charAt(1))
                idx.add(i);
        int k = idx.size() / 2;
        if (k == 0) return 0;
        return idx.get(k - 1) < idx.get(k) ? idx.get(k - 1) : -1;
    }
}
