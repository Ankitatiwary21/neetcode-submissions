class Solution {
    public int maxCoins(int[] nums) {
        int[] a = new int[nums.length + 2];
        int n = 1;
        for (int num : nums) {
            if (num > 0) {
                a[n++] = num; // Skip 0s to shrink N
            }
        }
        a[0] = 1;
        a[n] = 1;
        n--; // Actual count of positive numbers

        int[][] dp = new int[n + 2][n + 2];

        for (int i = n; i >= 1; i--) {
            int[] dpi = dp[i]; // Cache row reference
            int left = a[i - 1];
            for (int j = i; j <= n; j++) {
                int maxi = 0;
                int leftRight = left * a[j + 1]; // Hoist multiplication
                for (int ind = i; ind <= j; ind++) {
                    int cost = leftRight * a[ind] + dpi[ind - 1] + dp[ind + 1][j];
                    if (cost > maxi) {
                        maxi = cost;
                    }
                }
                dpi[j] = maxi;
            }
        }

        return dp[1][n];
    }
}