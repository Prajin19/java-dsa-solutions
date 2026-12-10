/*
 * 887. Super Egg Drop
 * Difficulty: Hard
 * Topics: Math, Binary Search, Dynamic Programming
 * Problem: https://leetcode.com/problems/super-egg-drop/
 * Accepted: 2026-07-01 | Runtime: 220 ms | Memory: 50.5 MB
 */

class Solution {
    public int superEggDrop(int k, int n) {
        int dp[][]=new int[k+1][n+1];
        for(int i=1;i<=n;i++){
            dp[1][i]=i;
        }
        for(int i=1;i<=k;i++){
            dp[i][1]=1;
        }
        for(int e=2;e<=k;e++){
            for(int f=2;f<=n;f++){
                int lo=1,hi=f;
                int res=f;
                while(lo<=hi){
                    int x=lo+(hi-lo)/2;
                    int broken=dp[e-1][x-1];
                    int safe=dp[e][f-x];
                    int worst=Math.max(broken,safe);
                    res=Math.min(res,worst);
                    if(broken>safe){
                        hi=x-1;
                    }else{
                        lo=x+1;
                    }
                }
                dp[e][f]=res+1;
            }
        }
        return dp[k][n];
    }
}
