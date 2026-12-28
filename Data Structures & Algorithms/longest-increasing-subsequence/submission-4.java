

class Solution {

    public int lengthOfLIS(int[] nums) {

        // Keep only the unique values, so the sorted copy has no repeats
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        // Copy the unique values into an array
        int[] sorted = new int[set.size()];
        int k = 0;
        for (int num : set) {
            sorted[k] = num;
            k++;
        }

        // Sort so the values are in increasing order
        Arrays.sort(sorted);

        // LIS of nums = LCS of nums and its sorted unique values
        return lcs(nums, sorted);
    }

    // Standard LCS with a 2D table (bottom-up)
    private int lcs(int[] arr1, int[] arr2) {
        int n = arr1.length;
        int m = arr2.length;

        // dp[i][j] = LCS length of arr1[0..i-1] and arr2[0..j-1]
        int[][] dp = new int[n + 1][m + 1];

        // Row 0 and column 0 stay 0, since an empty array shares nothing

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (arr1[i - 1] == arr2[j - 1]) {
                    // Matching values extend the common subsequence
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    // Otherwise, take the better of skipping one value from either array
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[n][m];
    }
}