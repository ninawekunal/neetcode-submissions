class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m + 1][n + 1];
        for (int[] row: dp) {
            Arrays.fill(row, -1);
        }
        return minimumPathSum(grid, 0, 0, dp);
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