/*
 * 733. Flood Fill
 * Difficulty: Easy
 * Topics: Array, Depth-First Search, Breadth-First Search, Matrix
 * Problem: https://leetcode.com/problems/flood-fill/
 * Accepted: 2026-11-02 | Runtime: 1 ms | Memory: 46.3 MB
 */

class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int old=image[sr][sc];
        if(old!=color){
            fill(image,sr,sc,old,color);
        }
        return image;
    }
    private void fill(int[][] image,int r,int c, int old, int color){
        if(r<0||c<0||r>=image.length||c>=image[0].length||image[r][c]!=old)
            return;
        image[r][c]=color;
        fill(image,r+1,c,old,color);
        fill(image,r,c+1,old,color);
        fill(image,r-1,c,old,color);
        fill(image,r,c-1,old,color);
    }
}
