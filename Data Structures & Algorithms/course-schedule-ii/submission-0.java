class Solution {
    private Map<Integer, List<Integer>> preMap = new HashMap<>();
    private Set<Integer> visiting = new HashSet<>();
    // private Set<Integer> visited = new HashSet<>();
    private Set<Integer> res;

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        res = new LinkedHashSet<>();

        for (int i = 0; i < numCourses; i++) {
            preMap.put(i, new ArrayList<>());
        }
        for (int[] preReq : prerequisites) {
            preMap.get(preReq[0]).add(preReq[1]);
        }
        for (int c = 0; c < numCourses; c++) {
            if (!dfs(c)) {
                return new int[]{};
            }
        }
        return res.stream().mapToInt(Integer::intValue).toArray();
    }

    private boolean dfs(int course) {
        if (visiting.contains(course)) return false;
        // if (preMap.get(course).isEmpty()) return true;

        visiting.add(course);
        for (int pre : preMap.get(course)) {
            if (!dfs(pre)) return false;
        }
        visiting.remove(course);

        preMap.put(course, new ArrayList<>()); // don't explore again
        res.add(course); // LinkedHashSet ignores duplicates
        return true;
    }
}
