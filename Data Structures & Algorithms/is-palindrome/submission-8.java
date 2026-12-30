class Solution {
    public boolean isPalindrome(String s) {
        // .toLowerCase() or Character.toLowerCase()
        // String stripped = s.strip().toLowerCase(); this is O(n) extra space
        int l = 0;
        int r = s.length() - 1;

        while (l < r) {
            while (!Character.isLetterOrDigit(s.charAt(l)) && l < r) {
                l++;
            }
            while (!Character.isLetterOrDigit(s.charAt(r)) && r > l) {
                r--;
            }
            if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) {
                return false;
            }
            l++;
            r--;
            // return false;
        }
        return true;
    }
}
