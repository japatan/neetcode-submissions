class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int rows = heights.length, cols = heights[0].length;
        boolean[][] pac = new boolean[rows][cols];
        boolean[][] atl = new boolean[rows][cols];

        for (int r = 0; r < rows; r++) {
            dfs(heights, pac, r, 0, 0);          // left edge
            dfs(heights, atl, r, cols - 1, 0);   // right edge
        }
        for (int c = 0; c < cols; c++) {
            dfs(heights, pac, 0, c, 0);          // top edge
            dfs(heights, atl, rows - 1, c, 0);   // bottom edge
        }

        List<List<Integer>> res = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (pac[r][c] && atl[r][c]) res.add(List.of(r, c));
            }
        }
        return res;
    }

    private void dfs(int[][] h, boolean[][] seen, int r, int c, int prev) {
        // off the grid, already seen, or going downhill
        if (r < 0 || c < 0 || r >= h.length || c >= h[0].length
                || seen[r][c] || h[r][c] < prev) return;

        seen[r][c] = true;
        dfs(h, seen, r + 1, c, h[r][c]);
        dfs(h, seen, r - 1, c, h[r][c]);
        dfs(h, seen, r, c + 1, h[r][c]);
        dfs(h, seen, r, c - 1, h[r][c]);
    }
}