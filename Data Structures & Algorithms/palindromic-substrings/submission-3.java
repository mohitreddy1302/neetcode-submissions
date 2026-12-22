class Solution {

    /*
     * Question: Palindromic Substrings
     *
     * Given a string s, return the number of palindromic substrings in it.
     * A substring is a contiguous part of the string, and it counts
     * even if it's a single character.
     *
     * Example:
     * s = "abc"  -> output 3 ("a", "b", "c")
     * s = "aaa"  -> output 6 ("a", "a", "a", "aa", "aa", "aaa")
     *
     * dp[i][j] = true if s[i..j] is a palindrome, false otherwise
     */
    public int countSubstrings(String s) {
        int n = s.length();
        boolean dp[][] = new boolean[n][n];
        int count = 0;

        // Fill by substring length, shortest first, so that
        // dp[i+1][j-1] is always ready when we need it
        for (int len = 1; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;

                if (len == 1) {
                    // A single character is always a palindrome
                    dp[i][j] = true;
                } else if (len == 2) {
                    // Two characters: palindrome only if they match
                    dp[i][j] = s.charAt(i) == s.charAt(j);
                } else {
                    // Longer: outer characters must match, and the inside must be a palindrome
                    dp[i][j] = s.charAt(i) == s.charAt(j) && dp[i + 1][j - 1];
                }

                // Count this substring if it's a palindrome
                if (dp[i][j]) {
                    count++;
                }
            }
        }

        return count;
    }
}