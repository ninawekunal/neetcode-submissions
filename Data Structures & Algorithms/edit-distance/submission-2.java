class Solution {
    public int minDistance(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int[][] dp = new int[n + 1][m + 1];

        for (int i = n; i >= 0; i--) {
            for (int j = m; j >= 0; j--) {
                if (i == n) {
                    dp[i][j] = m - j;
                } else {
                    dp[i][j] = -1;
                }
            }
        }
        for (int i = 0; i <= n; i++) {
            dp[i][m] = n - i;
        }
        dp[n][m] = 0;

        for (int i = n; i >= 0; i--) {
            for (int j = m; j >= 0; j--) {
                if (i == n || j == m) continue;

                if (s1.charAt(i) == s2.charAt(j)) {
                    // equal, no choice
                    dp[i][j] = dp[i + 1][j + 1];
                } else {
                    // 3 choices.
                    // insert at i in s1
                    int c1 = dp[i][j + 1];
                    // delete
                    int c2 = dp[i + 1][j];

                    // replace
                    int c3 = dp[i + 1][j + 1];
                    dp[i][j] = 1 + Math.min(c1, Math.min(c2, c3));
                }
            }
        }

        return dp[0][0];
    }

    /** 1. Promise: what does minOps(i, j) return? 
        -> min operations to convert s1 starting at i to s2 starting at j
        2. Base cases
            
            
            both empty, return 0
        3. Choices:
            s1[i] == s2[j] -> do nothing, move i & j
            s1[i] != s2[j] -> move either pointers whichever gives shorter count.
    */
}
