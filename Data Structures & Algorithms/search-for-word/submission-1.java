class Solution {
    private int ROWS;
    private int COLS;

    public boolean exist(char[][] board, String word) {
        ROWS = board.length;
        COLS = board[0].length;

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (dfs(board, word, r, c, 0)) {
                    return true;
                }
            }
        }
        return false; 
    }

    private boolean dfs(char[][] board, String word, int r, int c, int i) {
        if (i == word.length()) {
            return true;    // i serves as length counter for word
        }

        if (r < 0 || c < 0 || r >= ROWS || c >= COLS || board[r][c] != word.charAt(i)) {
            return false;   // checks boundaries
        }
        
        char temp = board[r][c];
        board[r][c] = '#';

        boolean res = dfs(board, word, r - 1, c, i + 1) || // UP
                  dfs(board, word, r + 1, c, i + 1) || // DOWN
                  dfs(board, word, r, c - 1, i + 1) || // LEFT
                  dfs(board, word, r, c + 1, i + 1); // RIGHT

        board[r][c] = temp;

        return res;
    }
}
