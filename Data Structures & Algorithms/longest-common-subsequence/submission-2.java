class Solution {

    /*
     * Question: Longest Common Subsequence
     *
     * Given two strings text1 and text2, return the length of their
     * longest common subsequence. If there is none, return 0.
     *
     * A subsequence keeps the original order but can skip characters.
     *
     * Example:
     * text1 = "cat", text2 = "crabt"
     * Output = 3 (the common subsequence is "cat")
     *
     * dp[i][j] = LCS length of the first i characters of text1
     *            and the first j characters of text2
     */
    public int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length();
        int m = text2.length();
        int dp[][] = new int[n + 1][m + 1];

        // Initialize
        // An empty prefix has no common subsequence, so the LCS is 0
        for (int i = 0; i <= n; i++) {
            dp[i][0] = 0;
        }
        for (int j = 0; j <= m; j++) {
            dp[0][j] = 0;
        }

        // Bottom up
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    // Same character: it extends the LCS of the smaller prefixes
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    // Different: skip one character from either string, keep the better
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[n][m];
    }
}