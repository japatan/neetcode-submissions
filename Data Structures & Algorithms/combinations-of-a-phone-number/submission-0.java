class Solution {
    List<String> res;
    Map<String, String> dict = Map.of("2","abc",
                                      "3", "def",
                                      "4", "ghi",
                                      "5", "jkl",
                                      "6", "mno",
                                      "7", "pqrs",
                                      "8", "tuv",
                                      "9", "wxyz");
    public List<String> letterCombinations(String digits) {
        res = new ArrayList<>();
        StringBuilder cur = new StringBuilder();
        backtrack(digits, cur, 0);
        return res;
    }

    private void backtrack(String digits, StringBuilder cur, int digitIndex) {
        if (digits.equals("")) {
            return;
        }
        if (cur.length() == digits.length()) {
            res.add(cur.toString());
            return;
        }
        String letters = dict.get(String.valueOf(digits.charAt(digitIndex)));
        for (char c : letters.toCharArray()) {
            cur.append(c);
            backtrack(digits, cur, digitIndex + 1);
            cur.deleteCharAt(cur.length() - 1);
        }
    }
}
