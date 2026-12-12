class Solution {
    public int minDistance(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();
        int[][] dp = new int[n + 1][m + 1];
        for (int[] row: dp) {
            Arrays.fill(row, -1);
        }
        return minOps(word1, word2, 0, 0, dp);
    }

    /** 1. Promise: what does minOps(i, j) return? 
        -> min operations to convert s1 starting at i to s2 starting at j
        2. Base cases
            
            
            both empty, return 0
        3. Choices:
            s1[i] == s2[j] -> do nothing, move i & j
            s1[i] != s2[j] -> move either pointers whichever gives shorter count.
    */
    int minOps (String s1, String s2, int i, int j, int[][] dp) {
        if (i >= s1.length() && j >= s2.length()) {
            return 0;
            // no operations need be performed.
        }
        if (dp[i][j] != -1) return dp[i][j];
        if (i == s1.length() && j < s2.length()) {
            // s1 empty, we can add all chars from s2 in s1
            dp[i][j] = s2.length() - j;
            return dp[i][j];
        } else if (j == s2.length() && i < s1.length()) {
            // s2 empty, we can delete all chars from s1
            dp[i][j] = s1.length() - i;
            return dp[i][j];
        }
        
        if (s1.charAt(i) == s2.charAt(j)) {
            // move both pointers, don't need a choice here
            dp[i][j] = minOps(s1, s2, i + 1, j + 1, dp);
            return dp[i][j];
        } else {
            /** 3 choices -> 
                - insert s2[j] in s1 at ith pos
                - delete ith char from s1
                - replace s1[i] = s2[j]
            */
            int c1 = minOps(s1, s2, i, j + 1, dp);

            int c2 = minOps(s1, s2, i + 1, j, dp);

            int c3 = minOps(s1, s2, i + 1, j + 1, dp);

            int pick = 1 + Math.min(c1, Math.min(c2, c3));
            dp[i][j] = pick;
            return pick;
        }
    }

}
