class Solution {
    private final static int EMPTY = 0;
    private final static int FRESH = 1; 
    private final static int ROTTEN = 2;
    int[][] directions = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};

    public int orangesRotting(int[][] grid) {
        Queue<int[]> q = new ArrayDeque<>();

        int fresh = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == ROTTEN) {
                    q.offer(new int[]{r, c});
                } else if (grid[r][c] == FRESH) {
                    fresh++;
                }
            }
        }

        int time = 0;
        while (!q.isEmpty() && fresh > 0) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] cur = q.poll();
                for (int[] dir : directions) {
                    int nr = cur[0] + dir[0];
                    int nc = cur[1] + dir[1];
                    if (nr >= 0 && nc >= 0 && nr < grid.length && nc < grid[0].length && grid[nr][nc] == FRESH) {
                        grid[nr][nc] = ROTTEN;
                        fresh--;
                        q.offer(new int[]{nr, nc});
                    }
                }
            }
            time++;
        }

        return fresh == 0 ? time : -1;
    }
}
