class Solution {

    public int uniquePaths(int m, int n) {

        // memo[i][j] = number of paths from cell (i, j) to the bottom-right corner
        // -1 means not computed yet
        int[][] memo = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                memo[i][j] = -1;
            }
        }

        // Start at the top-left corner
        return solve(0, 0, m, n, memo);
    }

    // Returns the number of paths from (i, j) to the bottom-right corner
    private int solve(int i, int j, int m, int n, int[][] memo) {

        // Outside the grid, so this path doesn't count
        if (i < 0 || i >= m || j < 0 || j >= n) {
            return 0;
        }

        // Reached the bottom-right corner, so this path is one valid path
        if (i == m - 1 && j == n - 1) {
            return 1;
        }

        // Already worked out this cell before, so reuse the answer
        if (memo[i][j] != -1) {
            return memo[i][j];
        }

        // Paths that start by moving right
        int right = solve(i, j + 1, m, n, memo);

        // Paths that start by moving down
        int down = solve(i + 1, j, m, n, memo);

        // Store the total for this cell, then return it
        memo[i][j] = right + down;
        return memo[i][j];
    }
}