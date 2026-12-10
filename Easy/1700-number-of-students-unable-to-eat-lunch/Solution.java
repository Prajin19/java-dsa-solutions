/*
 * 1700. Number of Students Unable to Eat Lunch
 * Difficulty: Easy
 * Topics: Array, Stack, Queue, Simulation
 * Problem: https://leetcode.com/problems/number-of-students-unable-to-eat-lunch/
 * Accepted: 2026-02-28 | Runtime: 0 ms | Memory: 43.3 MB
 */

class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int[] counts = new int[2];
        for (int student : students) counts[student]++;
        
        int remaining = sandwiches.length;
        for (int sandwich : sandwiches) {
            if (counts[sandwich] == 0) break;
            if (remaining-- == 0) break;
            counts[sandwich]--;
        }
        
        return remaining;
    }
}
