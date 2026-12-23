class Solution {
    public int coinChange(int[] coins, int amount) {

        // dp[a] = the fewest coins needed to make the exact amount a
        // Index a goes from 0 to amount, so the array has amount + 1 slots
        int[] dp = new int[amount + 1];

        // Fill every slot with "impossible" first.
        // amount + 1 works as infinity: a real answer can never need more than amount coins
        // (each coin is at least 1), so amount + 1 can never be a valid answer.
        Arrays.fill(dp, amount + 1);

        // Making 0 money needs 0 coins. This is the base case everything else builds on.
        dp[0] = 0;

        // Compute dp[a] for every amount from 1 up to the target.
        // We go upward so that dp[a - coin] (a smaller amount) is already final when we need it.
        for (int a = 1; a <= amount; a++) {

            // Try every coin as the LAST coin used to make a.
            // Whatever coin we choose, the rest of the money is a - coin.
            for (int coin : coins) {

                // A coin bigger than a can't be used to make a, so skip it
                if (coin <= a) {

                    // Coins needed = coins for the rest (a - coin) + this one coin
                    int coinsForRest = dp[a - coin];

                    // If "impossible" was stored, coinsForRest + 1 is amount + 2 at most,
                    // which is never smaller than dp[a] (at most amount + 1), so the check below ignores it.
                    if (coinsForRest + 1 < dp[a]) {
                        dp[a] = coinsForRest + 1; // keep the smallest count found so far
                    }
                }
            }
        }

        // If dp[amount] is still "impossible", the amount can't be made, so return -1.
        // Otherwise, dp[amount] holds the minimum number of coins.
        if (dp[amount] > amount) {
            return -1;
        }
        return dp[amount];
    }
}
