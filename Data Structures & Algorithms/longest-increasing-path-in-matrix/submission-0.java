class Solution {

    int[][] dp;
    int ROWS, COLS;

    public int dfs(int r, int c, int prevVal, int[][] matrix) {

        if (r < 0 || r >= ROWS ||
            c < 0 || c >= COLS ||
            matrix[r][c] <= prevVal) {
            return 0;
        }

        if (dp[r][c] != 0) {
            return dp[r][c];
        }

        int res = 1;

        // Down
        res = Math.max(res, 1 + dfs(r + 1, c, matrix[r][c], matrix));

        // Up
        res = Math.max(res, 1 + dfs(r - 1, c, matrix[r][c], matrix));

        // Right
        res = Math.max(res, 1 + dfs(r, c + 1, matrix[r][c], matrix));

        // Left
        res = Math.max(res, 1 + dfs(r, c - 1, matrix[r][c], matrix));

        dp[r][c] = res;

        return res;
    }

    public int longestIncreasingPath(int[][] matrix) {

        ROWS = matrix.length;
        COLS = matrix[0].length;

        dp = new int[ROWS][COLS];

        int ans = 0;

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {

                ans = Math.max(ans, dfs(r, c, -1, matrix));

            }
        }

        return ans;
    }
}