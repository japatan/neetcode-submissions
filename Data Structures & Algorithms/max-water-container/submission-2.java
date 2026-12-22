class Solution {
    public int maxArea(int[] heights) {
        int l = 0;
        int r = heights.length - 1;
        int res = 0;
        while (l < r) {
            if (heights[l] < heights[r]) {
                int x = r - l;
                int y = Math.min(heights[l], heights[r]);
                int area = x * y;
                res = Math.max(res, area);
                l++;
            } else {
                int x = r - l;
                int y = Math.min(heights[l], heights[r]);
                int area = x * y;
                res = Math.max(res, area);
                r--;
            }
        }
        return res;
    }
}
