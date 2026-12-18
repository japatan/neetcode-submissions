class Solution {
    List<List<Integer>> res;

    public List<List<Integer>> permute(int[] nums) {
        res = new ArrayList<>();
        List<Integer> track = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        backtrack(nums, track, used);
        return res;
    }

    private void backtrack(int[] nums, List<Integer> track, boolean[]used) {
        if (track.size() == nums.length) {
            res.add(new ArrayList<>(track));
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            track.add(nums[i]);
            used[i] = true;
            backtrack(nums, track, used);
            track.remove(track.size() - 1);
            used[i] = false;
        }
    }

}
