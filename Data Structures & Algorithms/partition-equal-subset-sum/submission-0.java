class Solution {

    public boolean canPartition(int[] nums) {

        // Add up all the numbers
        int sum = 0;
        for (int x : nums) {
            sum += x;
        }

        // An odd total can't be split into two equal halves
        if (sum % 2 != 0) {
            return false;
        }

        // Each half must add up to this target
        int target = sum / 2;

        // memo[i][x] = answer for the state "can nums[i..] make exactly x?"
        //   null  -> not computed yet
        //   TRUE  -> yes, some subset of nums[i..] adds up to x
        //   FALSE -> no, no subset of nums[i..] adds up to x
        //
        // Rows: one per starting index i (0 to nums.length - 1)
        // Columns: one per amount x. x can be any value from 0 to target,
        // including 0, so there are target + 1 columns (indices 0 to target).
        Boolean[][] memo = new Boolean[nums.length][target + 1];

        // Start with the full array and the full target
        return solve(nums, 0, target, memo);
    }

    // Returns true if some subset of nums[i..] adds up to exactly x.
    // nums[i..] means the numbers from index i to the end of the array.
    private boolean solve(int[] nums, int i, int x, Boolean[][] memo) {

        // x == 0 means the amount is already made (by taking some earlier numbers,
        // or by picking the empty subset). This is the base case that succeeds.
        // It's checked before the memo, so memo[i][0] is never written.
        if (x == 0) {
            return true;
        }

        // i == nums.length means no numbers are left, but x is still above 0,
        // so there's no way to make x
        if (i >= nums.length) {
            return false;
        }

        // memo[i][x] already holds the answer for this state, so reuse it
        if (memo[i][x] != null) {
            return memo[i][x];
        }

        // Option 1: take nums[i] into the subset, which leaves x - nums[i] to make
        // from nums[i+1..]. Only possible if nums[i] doesn't overshoot x.
        boolean take = false;
        if (nums[i] <= x) {
            take = solve(nums, i + 1, x - nums[i], memo);
        }

        // Option 2: skip nums[i], so x still has to be made from nums[i+1..]
        boolean notTake = solve(nums, i + 1, x, memo);

        // Save the answer for this state, then return it
        memo[i][x] = take || notTake;
        return memo[i][x];
    }
}