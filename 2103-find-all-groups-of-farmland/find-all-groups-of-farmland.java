class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;

        int[][] vis = new int[n][m];
        for (int[] r : vis) Arrays.fill(r, -1);

        List<int[]> res = new ArrayList<>();

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                if (vis[r][c] == -1 && farm(land[r][c])) {
                    int[] tmp = dfs(r, c, n, m, land, vis);
                    res.add(new int[]{r, c, tmp[0], tmp[1]});
                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }

    private boolean farm(int val) {
        return val == 1;
    }

    private int[] dfs(int r, int c, int n, int m, int[][] land, int[][] vis) {
        if (r >= n || c >= m || vis[r][c] == 1 || !farm(land[r][c])) {
            return new int[] {r - 1, c - 1};
        }

        vis[r][c] = 1;
        int[] t1 = dfs(r, c + 1, n, m, land, vis);
        int[] t2 = dfs(r + 1, c, n, m, land, vis);

        int[] t = new int[] { Math.max(r, t2[0]), Math.max(c, t1[1]) };

        return t;
    }
}