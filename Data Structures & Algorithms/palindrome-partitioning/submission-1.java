class Solution {
    List<List<String>> res;
    public List<List<String>> partition(String s) {
        // char[] sc = s.toCharArray();
        res = new ArrayList<>();
        List<String> cur = new ArrayList<>();
        backtrack(s, cur, 0);
        return res;
    }

    private void backtrack(String s, List<String> cur, int index) {
        if (index == s.length()) {
            res.add(new ArrayList<>(cur));
        }

        for (int i = index; i < s.length(); i++) {
            String piece = s.substring(index, i + 1);
            if (isPali(piece)) {
                cur.add(piece);
                backtrack(s, cur, i + 1);
                cur.remove(cur.size() - 1);
            }
        }
    }

    private boolean isPali(String s) {
        if (s.length() == 0) return true;
        int l = 0;
        int r = s.length() - 1;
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
