class Solution {
    public String longestPalindrome(String s) {
        String y = "";

        for (int k = 0; k < s.length(); k++) {
            int i = k;
            int j = k;

            while (i >= 0 && j < s.length()
                   && s.charAt(i) == s.charAt(j)) {

                if (j - i + 1 > y.length()) {
                    y = s.substring(i, j + 1);
                }

                i--;
                j++;
            }

            // Even-length palindromes
            i = k;
            j = k + 1;

            while (i >= 0 && j < s.length()
                   && s.charAt(i) == s.charAt(j)) {

                if (j - i + 1 > y.length()) {
                    y = s.substring(i, j + 1);
                }

                i--;
                j++;
            }
        }

        return y;
    }
}
