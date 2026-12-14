class Solution {
    
    public int countPyramids(int[][] grid) {
        
        int n = grid.length; int m = grid[0].length;
        int[][] dp = new int[n][m];
        int cnt = 0;
        
        for (int r = n - 1; r > -1; r--) {
            for (int c = 0; c < m; c++) {
                if (barren(grid[r][c])) dp[r][c] = 0;
                else if (edge(r, c, n - 1, m)) dp[r][c] = grid[r][c];
                else dp[r][c] = 1 + Math.min(
                        Math.min(dp[r + 1][c - 1], dp[r + 1][c]),
                            dp[r + 1][c + 1]
                    );
                
                cnt += Math.max(dp[r][c] - 1, 0);
            }
        }
        
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                if (barren(grid[r][c])) dp[r][c] = 0;
                else if (edge(r, c, 0, m)) dp[r][c] = grid[r][c];
                else dp[r][c] = 1 + Math.min(
                            Math.min(dp[r - 1][c - 1], dp[r - 1][c]),
                            dp[r - 1][c + 1]
                    );

                cnt += Math.max(dp[r][c] - 1, 0);
            }
        }
        
        return cnt;
    }
    
    private boolean barren(int val) {
        return val == 0;
    }
    
    private boolean edge(int r, int c, int n, int m) {
        return r == n || c == 0 || c == m - 1;
    }
}