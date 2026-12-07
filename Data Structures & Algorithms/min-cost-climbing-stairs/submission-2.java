class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
/*cost has n floors at indexes 0 to n - 1, and the top is "just past the last index," which is index n. So dp needs indexes 0 through n, which is n + 1 slots.*/
        // dp[i] is the minimum cost to reach step i
        int[] dp = new int[n + 1];

        // dp[0] = dp[1] = 0, since we can start on either floor for free
        for (int i = 2; i <= n; i++) {
            // Reach step i from step i-1 or i-2, paying that floor's cost
        dp[i] = Math.min(dp[i - 1] + cost[i - 1], dp[i - 2] + cost[i - 2]);
        }

        return dp[n];
    }
}
//Yes, the time is O(n)