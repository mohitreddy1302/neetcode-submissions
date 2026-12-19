class Solution {

    /*
     * helper(nums, st, end)
     * House Robber I on the straight range nums[st..end]
     *
     * dp[k] = best money from the first k+1 houses of this range
     * (k is the offset from st, so house index = st + k)
     */
    public int helper(int[] nums, int st, int end) {
        int len = end - st + 1;          // number of houses in this range
        int dp[] = new int[len];

        // Base cases
        dp[0] = nums[st];                          // first house
        dp[1] = Math.max(nums[st], nums[st + 1]);  // best of the first two

        // k is the offset in the range, so the house is st + k
        for (int k = 2; k < len; k++) {
            int house = st + k;
            // Skip this house: dp[k-1]
            // Rob this house: nums[house] + dp[k-2]
            dp[k] = Math.max(dp[k - 1], dp[k - 2] + nums[house]);
        }

        // Last slot holds the answer for the whole range
        return dp[len - 1];
    }

    public int rob(int[] nums) {
        int n = nums.length;

        // One house: rob it
        if (n == 1) {
            return nums[0];
        }

        // Two houses: they are neighbors, so take the bigger one
        if (n == 2) {
            return Math.max(nums[0], nums[1]);
        }

        // Circle: skip the last house, or skip the first house
        return Math.max(helper(nums, 0, n - 2),
                        helper(nums, 1, n - 1));
    }
}