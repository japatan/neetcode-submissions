class Solution {
    List<List<Integer>> res;

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        res = new ArrayList<>();
        List<Integer> track = new ArrayList<>();
        // boolean[] used = new boolean[candidates.length];
        backtrack(candidates, target, track, 0);
        return res;
    }

    private void backtrack(int[] candidates, int target, List<Integer> track, int index) {
        if (target == 0) {
            res.add(new ArrayList<>(track));
        }

        for (int i = index; i < candidates.length; i++) {
            if (i > index && candidates[i] == candidates[i - 1]) {
                continue;
            }
            if (candidates[i] <= target) {
                target -= candidates[i];
                track.add(candidates[i]);
                backtrack(candidates, target, track, i + 1);
                target += candidates[i];
                track.remove(track.size() - 1);
            }
        }
    }
}
