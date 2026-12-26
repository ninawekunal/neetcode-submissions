class Solution {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'O' && (i == 0 || j == 0 || i == m - 1 || j == n - 1)) {
                    dfs(board, i, j);
                }
            }
        }

        for (int i = 1; i < m - 1; i++) {
            for (int j = 1; j < n - 1; j++) {
                if (board[i][j] == 'O') board[i][j] = 'X';
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'E') board[i][j] = 'O';
            }
        }
    }

    int[][] dirs = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};
    void dfs(char[][] board, int i, int j) {
        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length || board[i][j] == 'X' || board[i][j] == 'E') {
            return;
        }

        board[i][j] = 'E';
        for (int[] dir: dirs) {
            int x = dir[0];
            int y = dir[1];
            dfs(board, i + x, j + y);
        }
    }
}
