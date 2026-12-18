class Solution {
    List<List<Integer>> res;

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        res = new ArrayList<>();
        List<Integer> cur = new ArrayList<>();
        backtrack(candidates, target, 0, cur);
        return res;
    }

    private void backtrack(int[] candidates, int target, int start, List<Integer> cur) {
        if (target <= 0) {
            res.add(new ArrayList<>(cur));
            return;
        }
        for (int i = start; i < candidates.length; i++) {
            if (i > start && candidates[i] == candidates[i - 1]) { // i > start to check prev val
                continue;
            }
            if (candidates[i] > target) break;
            cur.add(candidates[i]);
            target -= candidates[i];
            backtrack(candidates, target, i + 1, cur);
            cur.remove(cur.size() - 1);
            target += candidates[i];
        }
    }
}
