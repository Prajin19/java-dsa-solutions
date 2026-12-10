/*
 * 496. Next Greater Element I
 * Difficulty: Easy
 * Topics: Array, Hash Table, Stack, Monotonic Stack
 * Problem: https://leetcode.com/problems/next-greater-element-i/
 * Accepted: 2026-11-30 | Runtime: 4 ms | Memory: 44.2 MB
 */

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Deque<Integer> st=new ArrayDeque<>();
        Map<Integer,Integer> res=new HashMap<>();
        int n=nums2.length;
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty()&&st.peek()<=nums2[i]){
                st.pop();
            }
            if(st.isEmpty())
                res.put(nums2[i],-1);
            else
                res.put(nums2[i],st.peek());
            st.push(nums2[i]);
        }
        n=nums1.length;
        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            ans[i]=res.get(nums1[i]);
        }
        return ans;
    }
}
