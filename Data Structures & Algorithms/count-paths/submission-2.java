class Solution {

    public int uniquePaths(int m, int n) {

        // dp[i][j] = number of paths from cell (i, j) to the bottom-right corner
        int[][] dp = new int[m][n];

        // Fill from the last row up, and from the last column left.
        // Each cell needs the cell below it and the cell to its right,
        // so those must already be filled.
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {

                if (i == m - 1 && j == n - 1) {
                    // The bottom-right corner is the goal, so there's one path from it
                    dp[i][j] = 1;
                } else {
                    // Paths going down, if there's a row below
                    int down = 0;
                    if (i + 1 < m) {
                        down = dp[i + 1][j];
                    }

                    // Paths going right, if there's a column to the right
                    int right = 0;
                    if (j + 1 < n) {
                        right = dp[i][j + 1];
                    }

                    dp[i][j] = down + right;
                }
            }
        }

        // The top-left corner holds the answer
        return dp[0][0];
    }
}