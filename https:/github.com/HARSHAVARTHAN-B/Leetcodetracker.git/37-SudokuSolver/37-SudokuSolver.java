// Last updated: 12/22/2026, 2:30:46 PM
class Solution {
    public void solveSudoku(char[][] board) {
        solve(board);
    }
    
    private boolean solve(char[][] board) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.') {
                    for (char val = '1'; val <= '9'; val++) {
                        if (isValid(board, r, c, val)) {
                            board[r][c] = val;
                            if (solve(board)) return true;
                            board[r][c] = '.'; // Backtrack
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
    
    private boolean isValid(char[][] board, int r, int c, char val) {
        for (int i = 0; i < 9; i++) {
            if (board[r][i] == val) return false; // Row check
            if (board[i][c] == val) return false; // Column check
            if (board[3 * (r / 3) + i / 3][3 * (c / 3) + i % 3] == val) return false; // Box check
        }
        return true;
    }
}