class Solution {
    List<List<String>> res;
    List<String> cur;
    public List<List<String>> partition(String s) {
        res = new ArrayList<>();
        cur = new ArrayList<>();
        backtrack(0, 0, s);
        return res;
    }

    private void backtrack(int j, int i, String s) {
        if (i >= s.length()) {
            if (i == j) {
                res.add(new ArrayList<>(cur));
            }
            return;
        }
        if (isPali(j, i, s)) {
            cur.add(s.substring(j, i + 1));
            backtrack(i + 1, i + 1, s);
            cur.remove(cur.size() - 1);
        }
        backtrack(j, i + 1, s);
    }

    private boolean isPali(int l, int r, String s) {
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}
