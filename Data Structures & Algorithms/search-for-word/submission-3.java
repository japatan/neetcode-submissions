class Solution {
    private static final int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public boolean exist(char[][] board, String word) {
        if (board.length == 0) return false;
        int rows = board.length;
        int cols = board[0].length;
        
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (board[r][c] == word.charAt(0) && dfs(board, word, r, c, 1)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean dfs(char[][] board, String word, int r, int c, int index) {
        if (index == word.length()) {
            return true;
        }
        char temp = board[r][c];
        board[r][c] = '#';
        boolean res = false;
        for (int[] dir : dirs) {
            int nr = dir[0] + r;
            int nc = dir[1] + c;
            if (nr >= 0 && nc >= 0 && nr < board.length && nc < board[0].length && board[nr][nc] == word.charAt(index) && dfs(board, word, nr, nc, index + 1)) {
                res = true;
                break;
            }
        }
        board[r][c] = temp;
        return res;
    }
}
