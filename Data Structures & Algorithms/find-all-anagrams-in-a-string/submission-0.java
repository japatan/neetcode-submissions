class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList<>();

        int n = s.length();
        int m = p.length();

        char[] pArr = p.toCharArray();
        Arrays.sort(pArr);
        String sortedP = new String(pArr);
        
        for (int i = 0; i <= n - m; i++) {
            char[] subArr = s.substring(i, i + m).toCharArray();
            Arrays.sort(subArr);
            if (new String(subArr).equals(sortedP)) {
                res.add(i);
            }
        }
        return res;
    }
}
