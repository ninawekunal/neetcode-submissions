class Solution {
    public int uniquePathsWithObstacles(int[][] obs) {
        int m = obs.length;
        int n = obs[0].length;
        int[][] dp = new int[m + 1][n + 1];
        for (int[] row: dp) {
            Arrays.fill(row, -1);
        }
        dp[m - 1][n - 1] = 1;
        return dfs(0, 0, obs, dp);
    }

    int dfs (int i, int j, int[][] obs, int[][] dp) {
        int m = obs.length;
        int n = obs[0].length;
        // possible ways to reach bottom right from cell i,j
        if (i == m - 1 && j == n - 1) {
            return obs[i][j] == 1 ?  0: 1;
        }
        if (i >= m || j >= n || obs[i][j] == 1) {
            // impossible to get to the end.
            return 0;
        }
        if (dp[i][j] != -1) return dp[i][j];

        dp[i][j] = dfs(i + 1, j, obs, dp) + dfs(i, j + 1, obs, dp);
        return dp[i][j];
    }
}