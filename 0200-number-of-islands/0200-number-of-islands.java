class Solution {
    public int numIslands(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];
        int count = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (grid[i][j] == '1' && !visited[i][j]) {
                    count++;

                    Queue<int[]> q = new LinkedList<>();
                    q.add(new int[]{i, j});
                    visited[i][j] = true;

                    while (!q.isEmpty()) {
                        int[] curr = q.poll();

                        int r = curr[0];
                        int c = curr[1];

                        // Up
                        if (r - 1 >= 0 && grid[r - 1][c] == '1' && !visited[r - 1][c]) {
                            visited[r - 1][c] = true;
                            q.add(new int[]{r - 1, c});
                        }

                        // Down
                        if (r + 1 < rows && grid[r + 1][c] == '1' && !visited[r + 1][c]) {
                            visited[r + 1][c] = true;
                            q.add(new int[]{r + 1, c});
                        }

                        // Left
                        if (c - 1 >= 0 && grid[r][c - 1] == '1' && !visited[r][c - 1]) {
                            visited[r][c - 1] = true;
                            q.add(new int[]{r, c - 1});
                        }

                        // Right
                        if (c + 1 < cols && grid[r][c + 1] == '1' && !visited[r][c + 1]) {
                            visited[r][c + 1] = true;
                            q.add(new int[]{r, c + 1});
                        }
                    }
                }
            }
        }

        return count;
    }
}