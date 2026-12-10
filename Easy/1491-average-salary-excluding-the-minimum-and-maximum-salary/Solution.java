/*
 * 1491. Average Salary Excluding the Minimum and Maximum Salary
 * Difficulty: Easy
 * Topics: Array, Sorting
 * Problem: https://leetcode.com/problems/average-salary-excluding-the-minimum-and-maximum-salary/
 * Accepted: 2026-01-29 | Runtime: 0 ms | Memory: 45.7 MB
 */

class Solution {
    public double average(int[] salary) {
        int min=salary[0],max=salary[0];
        double sum=0;
        for(int sal : salary){
            if(sal<min)
            min=sal;
            if(sal>max)
            max=sal;
            sum+=sal;
        }
        return (sum-max-min)/(salary.length-2);
    }
}
