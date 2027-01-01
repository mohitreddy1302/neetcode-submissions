class Solution {

    public int reverseBits(int n) {

        // result starts empty, and we build the reversed bits into it
        int result = 0;

        // A 32-bit integer has 32 bits, so process each one
        for (int i = 0; i < 32; i++) {

            // Read the lowest bit of n (0 or 1)
            int lowestBit = n & 1;

            // Shift result left to make room, then put the bit in the lowest spot
            result = (result << 1) | lowestBit;

            // Remove the bit we just read.
            // >>> (unsigned shift) fills with 0 on the left, so it also works
            // when the top bit of n is 1 (negative Java int).
            n = n >>> 1;
        }

        return result;
    }
}