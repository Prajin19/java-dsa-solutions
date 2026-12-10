/*
 * 2491. Divide Players Into Teams of Equal Skill
 * Difficulty: Medium
 * Topics: Array, Hash Table, Two Pointers, Sorting
 * Problem: https://leetcode.com/problems/divide-players-into-teams-of-equal-skill/
 * Accepted: 2026-12-02 | Runtime: 20 ms | Memory: 76.3 MB
 */

class Solution {
    public long dividePlayers(int[] skill) {
        Arrays.sort(skill);
        long target=skill[0]+skill[skill.length-1];
        long res=0;
        int left=0,right=skill.length-1;
        while(left<right){
            if(skill[left]+skill[right]==target){
                res+=skill[left++]*skill[right--];
            }else{
                return -1;
            }
        }
        return res;
    }
}

//[1,2,3,3,4,5][3,4][1,1,3,4]
