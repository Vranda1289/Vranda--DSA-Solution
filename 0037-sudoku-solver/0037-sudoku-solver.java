class Solution {
    public void solveSudoku(char[][] board) {
        helper(board);
    }

    static boolean helper(char[][] mat) {
        for(int row = 0; row < 9; row++) {
            for(int col = 0; col < 9; col++) {

                if(mat[row][col] == '.') {
                    for(char num = '1'; num <= '9'; num++) {

                        if(issafe(mat, row, col, num)) {
                            mat[row][col] = num;

                            if(helper(mat)) return true;

                            mat[row][col] = '.';
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    static boolean issafe(char[][] mat, int row, int col, char num) {

        for(int i = 0; i < 9; i++) {
            if(mat[i][col] == num || mat[row][i] == num)
                return false;
        }

        int startrow = (row / 3) * 3;
        int startcol = (col / 3) * 3;

        for(int i = startrow; i < startrow + 3; i++) {
            for(int j = startcol; j < startcol + 3; j++) {
                if(mat[i][j] == num)
                    return false;
            }
        }

        return true;
    }
}