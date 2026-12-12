class Solution {
    int[][] dirs = {{0, 1}, {1, 0}, {-1, 0}, {0, -1}, {1, 1,}, {-1, -1}, {1, -1}, {-1, 1}};
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if (grid[0][0] == 1) return -1;

        Deque<int[]> q = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();

        q.offer(new int[]{0, 0});
        visited.add("0,0");
        int len = 0;
        while (!q.isEmpty()) {
            int size = q.size();
            len++;
            for (int i = 0; i < size; i++) {
                int[] cell = q.poll();
                int x = cell[0];
                int y = cell[1];
                if (x == n-1 && y == n-1 && grid[x][y] == 0) return len;

                for (int[] dir: dirs) {
                    int dx = x + dir[0];
                    int dy = y + dir[1];
                    if (isCellValid(grid, dx, dy, visited)) {
                        q.offer(new int[]{dx, dy});
                        String cellS = dx + "," + dy;
                        visited.add(cellS);
                    }
                }
            }
        }

        return -1;
    }

    boolean isCellValid(int[][] grid, int i, int j, Set<String> visited) {
        int n = grid.length;
        String cell = i + "," + j;

        return i >= 0 && i < n && j >= 0 && j < n && !visited.contains(cell) && grid[i][j] == 0;
    }
}