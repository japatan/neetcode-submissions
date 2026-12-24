class Solution {
    int ROWS;
    int COLS;
    int maxArea;
    int[][] dirs = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};

    public int maxAreaOfIsland(int[][] grid) {
        if (grid.length == 0) return 0;
        ROWS = grid.length;
        COLS = grid[0].length;
        maxArea = 0;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (grid[r][c] == 1) {
                    bfs(grid, r, c);
                }
            }
        }
        return maxArea;
    }

    private void bfs(int[][] grid, int r, int c) {
        Deque<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{r, c});
        grid[r][c] = 0;
        int area = 0;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            area++;

            for (int[] dir : dirs) {
                int nr = dir[0] + cur[0];
                int nc = dir[1] + cur[1];
                if (nr >= 0 && nc >= 0 && nr < ROWS && nc < COLS && grid[nr][nc] == 1) {
                    q.offer(new int[]{nr, nc});
                    grid[nr][nc] = 0;
                }
            }
        }
        maxArea = Math.max(area, maxArea);
    }
}
