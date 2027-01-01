class Solution {

    public int hammingWeight(int n) {

        // count = number of 1 bits found so far
        int count = 0;

        while (n != 0) {
            // n & 1 is 1 if the lowest bit is 1, and 0 otherwise
            count += n & 1;

            // Shift right by one bit, filling with 0s from the left.
            // This moves the next bit into the lowest position.
            n = n >>> 1;
        }

        return count;
    }
}