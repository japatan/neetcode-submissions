class Solution {
    public int maxArea(int[] heights) {
        int l = 0;
        int r = heights.length - 1;
        int res = 0;
        
        while (l < r) {
            int water = (r - l) * Math.min(heights[l], heights[r]);
            if (heights[l] < heights[r]) {
                l++;
            } else if (heights[l] > heights[r]) {
                r--;
            } else {
                l++;
                r--;
            }
            res = Math.max(res, water);
        }

        return res;
    }
}
