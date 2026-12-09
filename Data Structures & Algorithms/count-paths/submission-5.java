class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m + 1][n + 1];
        for (int j = 0; j <= n; j++) {
            dp[m][j] = 0;
        }
        for (int i = 0; i <= m; i++) {
            dp[i][n] = 0;
        }
        dp[m - 1][n - 1] = 1;
        for (int i = m - 1; i >= 0; i-- ) {
            for (int j = n - 1; j >= 0; j--) {
                if (i == m - 1 && j == n - 1) continue;
                dp[i][j] = dp[i + 1][j] + dp[i][j + 1];
            }
        }
        for (int[] row: dp) {
            System.out.println(Arrays.toString(row));
        }
        return dp[0][0];
    }
}
