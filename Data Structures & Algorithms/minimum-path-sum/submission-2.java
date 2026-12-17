class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m + 1][n + 1];
        for (int i = 0; i <= m; i++) {
            dp[i][n] = Integer.MAX_VALUE;
        }

        for (int j = 0; j <= n; j++) {
            dp[m][j] = Integer.MAX_VALUE;
        }

        dp[m][n - 1] = 0;
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                int min = Math.min(dp[i + 1][j], dp[i][j + 1]);
                dp[i][j] = grid[i][j] + min;
            }
        }
        return dp[0][0];
    }

    // min(i, j) -> gives us the minimum path sum for that i, j
    int minimumPathSum(int[][] grid, int i, int j, int[][] dp) {
        if (i >= grid.length || j >= grid[0].length) return Integer.MAX_VALUE;
        if (dp[i][j] != -1) return dp[i][j];
        if (i == grid.length - 1 && j == grid[0].length - 1) {
            // min path sum will be the current cell.
            dp[i][j] = grid[i][j];
            return grid[i][j];
        }
        int sumDown = minimumPathSum(grid, i + 1, j, dp);
        int sumRight = minimumPathSum(grid, i, j + 1, dp);
        dp[i][j] = grid[i][j] + Math.min(sumDown, sumRight);
        return dp[i][j];
    }
}