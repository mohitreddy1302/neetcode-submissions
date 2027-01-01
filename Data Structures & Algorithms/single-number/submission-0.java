class Solution {

    public int singleNumber(int[] nums) {

        // XOR of all numbers. Two equal numbers cancel out (x ^ x = 0),
        // and 0 does nothing (x ^ 0 = x). So the pairs disappear,
        // and only the single number is left.
        int ans = 0;
        for (int num : nums) {
            ans ^= num;
        }

        return ans;
    }
}