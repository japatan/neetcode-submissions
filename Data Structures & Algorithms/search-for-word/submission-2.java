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

    private boolean dfs(char[][] board, String word, int r, int c, int index) {
        // Check success FIRST: index == word.length() means every letter matched, so return true (not false).
        if (index == word.length()) {
            return true; // every character matched
        }

        if (r < 0 || c < 0 || r >= ROWS || c >= COLS || index >= word.length() || board[r][c] != word.charAt(index)) {
            return false;
        }

        char temp = board[r][c];
        board[r][c] = '#';
        boolean res = dfs(board, word, r - 1, c, index + 1) || 
                      dfs(board, word, r + 1, c, index + 1) || 
                      dfs(board, word, r, c - 1, index + 1) || 
                      dfs(board, word, r, c + 1, index + 1);
        board[r][c] = temp;
        System.out.println(board[r][c]);
        return res;
    }
}
