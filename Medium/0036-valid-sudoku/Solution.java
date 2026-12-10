/*
 * 36. Valid Sudoku
 * Difficulty: Medium
 * Topics: Array, Hash Table, Matrix
 * Problem: https://leetcode.com/problems/valid-sudoku/
 * Accepted: 2026-09-09 | Runtime: 1 ms | Memory: 46.5 MB
 */

class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean[][] rows=new boolean[9][9],cols=new boolean[9][9],boxes=new boolean[9][9];
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]!='.'){
                    int num=board[i][j]-'1';
                    int box=(i/3)*3+j/3;
                    if(rows[i][num]||cols[j][num]||boxes[box][num])
                        return false;
                    rows[i][num]=cols[j][num]=boxes[box][num]=true;
                }
            }
        }
        return true;

    }
}
