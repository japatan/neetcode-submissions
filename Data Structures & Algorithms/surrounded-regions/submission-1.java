class Solution {
    int ROWS;
    int COLS;
    int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    public void solve(char[][] board) {
        if (board.length == 0) return;

        ROWS = board.length;
        COLS = board[0].length;

        Queue<int[]> q = new ArrayDeque<>();

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                boolean onEdge = r == 0 || r == ROWS - 1 || c == 0 || c == COLS - 1;
                if (onEdge && board[r][c] == 'O') {
                    board[r][c] = 'T'; // safe
                    q.offer(new int[]{r, c});
                }
            }
        }

        // 2. Spread "safe" to connected O's
        while (!q.isEmpty()) {
            int[] cell = q.poll();
            for (int[] dir : directions) {
                int nr = cell[0] + dir[0];
                int nc = cell[1] + dir[1];
                if (nr > 0 && nc > 0 && nr < ROWS - 1 && nc < COLS - 1 && board[nr][nc] == 'O') {
                    board[nr][nc] = 'T';
                    q.offer(new int[]{nr, nc});
                }
            }
        }

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (board[r][c] == 'O') {
                    board[r][c] = 'X';
                } else if (board[r][c] == 'T') {
                    board[r][c] = 'O';
                }
            }
        }
    }
}
