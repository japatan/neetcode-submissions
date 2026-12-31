class Solution {
    public int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int l = 0;
        int best = 0;
        int mostFreq = 0;

        for (int r = 0; r < s.length(); r++) {
            // 1. add the new character
            int idx = s.charAt(r) - 'A';
            count[idx]++;
            mostFreq = Math.max(mostFreq, count[idx]);
            // 2. shrink if we'd need more than k replacements
            while (r - l + 1 - mostFreq > k) {
                count[s.charAt(l) - 'A']--;
                l++;
            }
            // 3. record the longest valid window
            best = Math.max(best, r - l + 1);
        }
        return best;
    }
}
