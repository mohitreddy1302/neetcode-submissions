class Solution {

    /*
     * Question: Longest Palindromic Substring
     *
     * Given a string s, return the longest substring that reads the same
     * forwards and backwards.
     *
     * Example:
     * s = "babad"  -> output "bab" (or "aba")
     * s = "cbbd"   -> output "bb"
     */
    public String longestPalindrome(String s) {
        int n = s.length();
        int maxLen = 0;   // length of the longest palindrome found so far
        int start = 0;    // where that palindrome begins

        // memo[i][j] stores whether s[i..j] is a palindrome
        // null means "not calculated yet"
        Boolean memo[][] = new Boolean[n][n];

        // Try every substring s[i..j]
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                // Update the answer only if this substring is longer
                if (isPalindrome(s, i, j, memo) && j - i + 1 > maxLen) {
                    maxLen = j - i + 1;
                    start = i;
                }
            }
        }

        return s.substring(start, start + maxLen);
    }

    /*
     * isPalindrome(s, i, j, memo)
     *
     * s[i..j] is a palindrome if:
     * 1) the outer characters match: s[i] == s[j]
     * 2) the inside s[i+1..j-1] is also a palindrome
     *
     * Base case: a single character or an empty range is a palindrome.
     */
    private boolean isPalindrome(String s, int i, int j, Boolean memo[][]) {
        if (i >= j) {
            return true;
        }

        // Already calculated: return the saved answer
        if (memo[i][j] != null) {
            return memo[i][j];
        }

        boolean ans = s.charAt(i) == s.charAt(j)
                && isPalindrome(s, i + 1, j - 1, memo);

        // Save before returning
        memo[i][j] = ans;
        return ans;
    }
}