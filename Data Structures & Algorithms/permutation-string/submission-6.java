class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s2.length() < s1.length()) {
            return false;
        }
        int[] c1 = new int[26];
        int[] c2 = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            c1[s1.charAt(i) - 'a']++;
            c2[s2.charAt(i) - 'a']++;
        }

        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (c1[i] == c2[i]) {
                matches++;
            }
        }

        // Sliding window
        int l = 0;
        for (int r = s1.length(); r < s2.length(); r++) {
            if (matches == 26) return true;

            // add right char
            int idx = s2.charAt(r) - 'a';
            c2[idx]++;
            if (c2[idx] == c1[idx]) {
                matches++;
            } else if (c2[idx] - 1 == c1[idx]) { // was equal, now isn't
                matches--;
            }

            // remove left char
            idx = s2.charAt(l) - 'a';
            c2[idx]--;
            if (c2[idx] == c1[idx]) {
                matches++;
            } else if (c2[idx] + 1 == c1[idx]) { // was equal, now isn't
                matches--;
            }
            l++;
        }

        return matches == 26;


    }
}
