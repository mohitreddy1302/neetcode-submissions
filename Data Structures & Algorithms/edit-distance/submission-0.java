class Solution {

    /*
     * Question: Edit Distance
     *
     * You are given two strings word1 and word2.
     * You can do three operations on word1 any number of times:
     * 1) Insert a character at any position
     * 2) Delete a character at any position
     * 3) Replace a character at any position
     *
     * Return the minimum number of operations to make word1 equal word2.
     *
     * Example:
     * word1 = "monkeys", word2 = "money"
     * Output = 2 (remove 'k' and 'y' -> "money")
     *
     * dp[i][j] = minimum operations to turn the first i characters of word1
     *            into the first j characters of word2
     */
    public int minDistance(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();
        int dp[][] = new int[n + 1][m + 1];

        // Initialize
        // Turning word1's first i characters into an empty string takes i deletions
        // Turning an empty string into word2's first j characters takes j insertions
        for (int i = 0; i <= n; i++) {
            dp[i][0] = i;
        }
        for (int j = 0; j <= m; j++) {
            dp[0][j] = j;
        }

        // Bottom up
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    // Same character: no operation needed
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    // Different: pick the cheapest of three operations
                    int insert  = dp[i][j - 1];      // insert word2[j-1] into word1
                    int delete  = dp[i - 1][j];      // delete word1[i-1]
                    int replace = dp[i - 1][j - 1];  // replace word1[i-1] with word2[j-1]

                    // Every operation costs 1
                    dp[i][j] = 1 + Math.min(insert, Math.min(delete, replace));
                }
            }
        }

        return dp[n][m];
    }
}