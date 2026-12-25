class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;

        // pre = product of nums[0..i], built from the left
        // suf = product of nums[n-1-i..n-1], built from the right
        int pre = 1;
        int suf = 1;

        // Start at the smallest int so that any real product beats it
        int maxProd = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {

            // A 0 wipes out every product after it.
            // Restart at 1 so the next segment begins fresh.
            if (pre == 0) {
                pre = 1;
            }
            if (suf == 0) {
                suf = 1;
            }

            // Extend the prefix product from the left
            pre = pre * nums[i];

            // Extend the suffix product from the right
            suf = suf * nums[n - i - 1];

            // The best subarray is either a prefix or a suffix of a zero-free segment
            maxProd = Math.max(maxProd, Math.max(pre, suf));
        }

        return maxProd;
    }
}