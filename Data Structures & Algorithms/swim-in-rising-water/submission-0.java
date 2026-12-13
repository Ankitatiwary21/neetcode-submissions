class Solution {

    int[][] directions = {
        {1, 0},
        {-1, 0},
        {0, 1},
        {0, -1}
    };

    int n;

    boolean possibleToReach(int[][] grid, int i, int j, int t, boolean[][] visited) {

        if (i < 0 || i >= n || j < 0 || j >= n ||
            visited[i][j] || grid[i][j] > t) {
            return false;
        }

        visited[i][j] = true;

        if (i == n - 1 && j == n - 1) {
            return true;
        }

        for (int[] dir : directions) {

            int ni = i + dir[0];
            int nj = j + dir[1];

            if (possibleToReach(grid, ni, nj, t, visited)) {
                return true;
            }
        }

        return false;
    }

    public int swimInWater(int[][] grid) {

        n = grid.length;

        int l = grid[0][0];
        int r = n * n - 1;

        int result = 0;

        while (l <= r) {

            int mid = l + (r - l) / 2;

            boolean[][] visited = new boolean[n][n];

            if (possibleToReach(grid, 0, 0, mid, visited)) {

                result = mid;
                r = mid - 1;

            } else {

                l = mid + 1;
            }
        }

        return result;
    }
}