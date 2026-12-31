class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> container = new ArrayList<>();
        container.add(intervals[0]);
        int res = 0;
        for (int i = 1; i < intervals.length; i++) {
            int[] poll = container.get(container.size() - 1);
            int[] cur = intervals[i];
            if (cur[0] < poll[1]) {
                res++;
                if (cur[1] < poll[1]) {   // NEW
                    container.remove(container.size() - 1);   // NEW
                    container.add(cur);   // NEW
                }
            } else {
                container.remove(container.size() - 1);
                container.add(cur);
            }
        }
        return res;
    }
}
