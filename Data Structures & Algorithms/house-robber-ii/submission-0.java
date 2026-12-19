class Solution {

    /*
     * helper(nums, st, end)
     * House Robber I on the straight range nums[st..end]
     * dp[j] = best money from the first j+1 houses of the range
     */
    public int helper(int[] nums, int st, int end) {
        int n = nums.length;

        // Range length is n-1, so dp has n-1 slots
        int dp[] = new int[n - 1];

        // Base cases
        dp[0] = nums[st];                       // only the first house
        dp[1] = Math.max(nums[st], nums[st + 1]); // best of the first two

        // Fill the rest of the range
        for (int i = st + 2, j = 2; i <= end; i++, j++) {
            // Skip house i: dp[j-1]
            // Rob house i: nums[i] + dp[j-2]
            dp[j] = Math.max(dp[j - 1], dp[j - 2] + nums[i]);
        }

        // Last filled slot is the best for the whole range
        return dp[n - 2];
    }

    public int rob(int[] nums) {
        // One house: rob it
        if (nums.length == 1) {
            return nums[0];
        }

        // Two houses: they are neighbors, so take the bigger one
        if (nums.length == 2) {
            return Math.max(nums[0], nums[1]);
        }

        // Circle: skip the last house, or skip the first house
        return Math.max(helper(nums, 0, nums.length - 2),
                        helper(nums, 1, nums.length - 1));
    }
}