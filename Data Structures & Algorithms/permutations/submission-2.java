class Solution {
    List<List<Integer>> res;
    List<Integer> cur;

    public List<List<Integer>> permute(int[] nums) {
        res = new ArrayList<>();
        cur = new ArrayList<>();
        boolean[] used = new boolean[nums.length];  // all false at the start
        backtrack(nums, cur, used);
        return res;
    }

    private void backtrack(int[] nums, List<Integer> cur, boolean[] used) {
        if (cur.size() == nums.length) {
            res.add(new ArrayList<>(cur));
            // System.out.println(cur);
            return;
        }
        
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }
            cur.add(nums[i]);
            used[i] = true;
            backtrack(nums, cur, used);
            cur.remove(cur.size() - 1);
            used[i] = false;
        }
    }
}
