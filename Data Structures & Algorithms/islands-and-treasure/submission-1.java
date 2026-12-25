class Solution {
    int ROWS;
    int COLS;
    int WATER = -1;
    int TREASURE = 0;
    int INF = 2147483647;
    int[][] directions = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};

    public void islandsAndTreasure(int[][] grid) {
        if (grid.length == 0) return;

        ROWS = grid.length;
        COLS = grid[0].length;
        Queue<int[]> q = new ArrayDeque<>();

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (grid[r][c] == TREASURE) {
                    q.offer(new int[]{r, c});
                }
            }
        }

        bfs(grid, q);
    }

    private void bfs(int[][] grid, Queue<int[]> q) {
        while (!q.isEmpty()) {
            int[] v = q.poll();
            for (int[] dir : directions) {
                int nr = v[0] + dir[0];
                int nc = v[1] + dir[1];
                if (nr >= 0 && nc >= 0 && nr < ROWS && nc < COLS) {
                    if (grid[nr][nc] == INF) {
                        grid[nr][nc] = grid[v[0]][v[1]] + 1;
                        q.offer(new int[]{nr, nc});
                    }
                }
            }
        }
    }
}