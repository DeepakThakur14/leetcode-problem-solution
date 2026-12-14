class Solution {

    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];

        int ans = 0;

        // Copy grid into DP
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = grid[i][j];
            }
        }

        // Count normal pyramids (top to bottom)
        for (int i = m - 2; i >= 0; i--) {

            for (int j = 1; j < n - 1; j++) {

                if (grid[i][j] == 1) {

                    dp[i][j] = 1 + Math.min(
                        dp[i + 1][j - 1],
                        Math.min(
                            dp[i + 1][j],
                            dp[i + 1][j + 1]
                        )
                    );

                    ans += dp[i][j] - 1;
                }
            }
        }

        // Reset DP
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = grid[i][j];
            }
        }

        // Count inverse pyramids (bottom to top)
        for (int i = 1; i < m; i++) {

            for (int j = 1; j < n - 1; j++) {

                if (grid[i][j] == 1) {

                    dp[i][j] = 1 + Math.min(
                        dp[i - 1][j - 1],
                        Math.min(
                            dp[i - 1][j],
                            dp[i - 1][j + 1]
                        )
                    );

                    ans += dp[i][j] - 1;
                }
            }
        }

        return ans;
    }
}