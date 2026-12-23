class Solution {
    public int numDecodings(String s) {
        int n = s.length();

        // dp[i] = number of ways to decode the suffix s[i..n-1]
        // dp[n] = ways to decode the empty suffix = 1 (nothing left, one way to finish)
        int[] dp = new int[n + 1];
        dp[n] = 1;

        // Fill from the end, because dp[i] depends on dp[i+1] and dp[i+2]
        for (int i = n - 1; i >= 0; i--) {

            if (s.charAt(i) == '0') {
                // A '0' can't start a letter, so no way to decode the suffix from here
                dp[i] = 0;
            } else {
                // Option 1: decode s[i] alone as one letter (1..9).
                // Then the rest is the suffix starting at i+1, so add dp[i+1] ways.
                dp[i] = dp[i + 1];

                // Option 2: decode s[i] and s[i+1] together as a two-digit letter.
                // This is only valid if s[i+1] exists and the pair is 10..19 or 20..26.
                if (i + 1 < n) {
                    char first = s.charAt(i);
                    char second = s.charAt(i + 1);

                    if (first == '1' || (first == '2' && second <= '6')) {
                        // The pair uses two digits, so the rest is the suffix starting at i+2
                        dp[i] += dp[i + 2];
                    }
                }
            }
        }

        // dp[0] = ways to decode the whole string
        return dp[0];
    }
}