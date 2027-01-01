class Solution {

    public int[] countBits(int n) {

        // result[i] = number of 1 bits in the binary form of i
        int[] result = new int[n + 1];

        // result[0] is 0, since 0 has no 1 bits

        for (int i = 1; i <= n; i++) {

            // i / 2 is i with its last bit removed (same as i >> 1).
            // Its count is already known, because i / 2 < i.
            if (i % 2 != 0) {
                // i is odd, so its last bit is 1. Add one to the count.
                result[i] = result[i / 2] + 1;
            } else {
                // i is even, so its last bit is 0. The count stays the same.
                result[i] = result[i / 2];
            }
        }

        return result;
    }
}