/*
 * 350. Intersection of Two Arrays II
 * Difficulty: Easy
 * Topics: Array, Hash Table, Two Pointers, Binary Search, Sorting
 * Problem: https://leetcode.com/problems/intersection-of-two-arrays-ii/
 * Accepted: 2026-12-04 | Runtime: 3 ms | Memory: 44.5 MB
 */

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int m=nums1.length,n=nums2.length;
        if(m>n){
            int[] temp=nums2;
            nums2=nums1;
            nums1=temp;
        }
        Map<Integer,Integer> seen=new HashMap<>();
        for(int num : nums1){
            seen.put(num, seen.getOrDefault(num, 0) + 1);
        }
        List<Integer> res=new ArrayList<>();
        for(int num : nums2){
            if(seen.containsKey(num)){
                res.add(num);
                seen.put(num,seen.get(num)-1);
                if(seen.get(num)==0)
                    seen.remove(num);
            }
        }
        int[] ans=new int[res.size()];
        int idx=0;
        for(int num : res){
            ans[idx++]=num;
        }
        return ans;
    }
}
