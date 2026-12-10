/*
 * 278. First Bad Version
 * Difficulty: Easy
 * Topics: Binary Search, Interactive
 * Problem: https://leetcode.com/problems/first-bad-version/
 * Accepted: 2026-02-03 | Runtime: 13 ms | Memory: 42.3 MB
 */

/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left=1,mid,right=n;
        while(left<right){
            mid=left+(right-left)/2;
            if(isBadVersion(mid)){
                right=mid;
            }
            else{
                left=mid+1;
            }
        }
        return left;
    }
}
