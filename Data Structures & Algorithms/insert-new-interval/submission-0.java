class Solution { // O(n logn)
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> list = new ArrayList<>(Arrays.asList(intervals));
        list.add(newInterval);
        list.sort((a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();
        for (int[] interval : list) {
            int[] last = merged.isEmpty() ? null : merged.get(merged.size() - 1);
            if (last == null || last[1] < interval[0]) {
                merged.add(interval);                      // no overlap
            } else {
                last[1] = Math.max(last[1], interval[1]);  // overlap, so extend
            }
        }
        return merged.toArray(new int[0][]);
    }
}