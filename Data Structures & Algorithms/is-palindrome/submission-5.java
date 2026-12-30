class Solution {
    public boolean isPalindrome(String s) {
        String stripped = s.strip().toLowerCase();  // .toLowerCase() or Character.toLowerCase()
        int l = 0;
        int r = stripped.length() - 1;

        while (l < r) {
            while (!Character.isLetterOrDigit(stripped.charAt(l)) && l < r) {
                l++;
            }
            while (!Character.isLetterOrDigit(stripped.charAt(r)) && r > l) {
                r--;
            }
            if (stripped.charAt(l) == stripped.charAt(r)) {
                l++;
                r--;
            } else {
                return false;
            }
            // return false;
        }
        return true;
    }
}
