class Solution {

    public boolean wordBreak(String s, List<String> wordDict) {

        // Put the words in a HashSet so each lookup is fast
        Set<String> dict = new HashSet<>(wordDict);

        // memo[idx] = null means not computed yet, TRUE/FALSE means already known
        Boolean[] memo = new Boolean[s.length()];

        return solve(s, 0, dict, memo);
    }

    // Returns true if the suffix s[idx..] can be split into dictionary words
    private boolean solve(String s, int idx, Set<String> dict, Boolean[] memo) {

        // We've used up every character, so the split is complete
        if (idx == s.length()) {
            return true;
        }

        // Already worked out this suffix before, so reuse the answer
        if (memo[idx] != null) {
            return memo[idx];
        }

        // Try every piece that starts at idx
        for (int endIdx = idx + 1; endIdx <= s.length(); endIdx++) {

            String split = s.substring(idx, endIdx);

            // If the piece is a word, the rest of the string (starting at endIdx) must also split
            if (dict.contains(split) && solve(s, endIdx, dict, memo)) {
                memo[idx] = true; // store before returning
                return true;
            }
        }

        // No piece worked, so this suffix can't be split
        memo[idx] = false; // store before returning
        return false;
    }
}