/*
 * 2215. Find the Difference of Two Arrays
 * Difficulty: Easy
 * Topics: Array, Hash Table
 * Problem: https://leetcode.com/problems/find-the-difference-of-two-arrays/
 * Accepted: 2026-10-24 | Runtime: 10 ms | Memory: 46.6 MB
 */

class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer> set1=new HashSet<>(),set2=new HashSet<>();
        for(int num: nums1)
            set1.add(num);
        for(int num : nums2)
            set2.add(num);
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> l1=new ArrayList<>();
        List<Integer> l2=new ArrayList<>();
        for(int num : set1)
            if(!set2.contains(num))
                l1.add(num);
        for(int num : set2)
            if(!set1.contains(num))
                l2.add(num);
        res.add(l1);
        res.add(l2);
        return res;
    }
}
