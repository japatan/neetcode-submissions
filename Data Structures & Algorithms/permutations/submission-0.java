class Solution {
    List<List<Integer>> res;

    public List<List<Integer>> permute(int[] nums) {
        res = new ArrayList<>();
        LinkedList<Integer> track = new LinkedList<>();
        boolean[] used = new boolean[nums.length];
        backtrack(nums, track, used);
        return res;
    }

    private void backtrack(int[] nums, LinkedList<Integer> track, boolean[] used) {
        if (track.size() == nums.length) {
            res.add(new LinkedList(track));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            // Exclude invalid choices
            if (used[i]) {
                // skip if nums[i] is already in track
                continue;
            }
            // Make a choice
            track.add(nums[i]);
            used[i] = true;
            // Enter the next level of the decision tree;
            backtrack(nums, track, used);
            // Cancel the choice
            track.removeLast();
            used[i] = false;

        }


    }

}
