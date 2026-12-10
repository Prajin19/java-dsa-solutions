/*
 * 406. Queue Reconstruction by Height
 * Difficulty: Medium
 * Topics: Array, Binary Indexed Tree, Segment Tree, Sorting
 * Problem: https://leetcode.com/problems/queue-reconstruction-by-height/
 * Accepted: 2026-03-10 | Runtime: 7 ms | Memory: 47.5 MB
 */

class Solution {
    public int[][] reconstructQueue(int[][] people) {
        Arrays.sort(people, (a,b) -> a[0] == b[0] ? a[1] - b[1] : b[0] - a[0]);

	    List<int[]> ordered = new ArrayList<>(people.length);
	    for (int[] p: people) ordered.add(p[1], p);

	    return ordered.toArray(new int[people.length][2]);
    }
}
