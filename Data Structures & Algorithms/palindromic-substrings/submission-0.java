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
     * t[i][j] = memo for s[i..j]
     *   -1 = not calculated yet
     *    0 = not a palindrome
     *    1 = palindrome
     */
    public int countSubstrings(String s) {
        int n = s.length();
        int t[][] = new int[n][n];

        // Mark every cell as "not calculated yet"
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                t[i][j] = -1;
            }
        }

        // Check every substring s[i..j] and count the palindromes
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                if (check(s, i, j, t)) {
                    count++;
                }
            }
        }
        return count;
    }

    /*
     * check(s, i, j, t)
     *
     * s[i..j] is a palindrome if:
     * 1) the outer characters match: s[i] == s[j]
     * 2) the inside s[i+1..j-1] is a palindrome too
     *
     * If i > j, the range is empty and counts as a palindrome.
     */
    private boolean check(String s, int i, int j, int t[][]) {
        // Empty range
        if (i > j) {
            return true;
        }

        // Already calculated: return the saved answer
        if (t[i][j] != -1) {
            if (t[i][j] == 1) {
                return true;
            } else {
                return false;
            }
        }

        // Outer characters match, so the answer depends on the inside
        if (s.charAt(i) == s.charAt(j)) {
            boolean ans = check(s, i + 1, j - 1, t);

            // Save the answer as 1 (palindrome) or 0 (not a palindrome)
            if (ans) {
                t[i][j] = 1;
            } else {
                t[i][j] = 0;
            }
            return ans;
        }

        // Outer characters differ: not a palindrome
        t[i][j] = 0;
        return false;
    }
}