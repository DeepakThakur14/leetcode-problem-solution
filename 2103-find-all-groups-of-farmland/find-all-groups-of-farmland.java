class Solution {

    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {

                    int[] coordinates = new int[4];

                    coordinates[0] = i;
                    coordinates[1] = j;

                    dfs(land, i, j, coordinates);

                    result.add(coordinates);
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }

    private void dfs(int[][] land, int i, int j, int[] coordinates) {

        int m = land.length;
        int n = land[0].length;

        if (i < 0 || j < 0 || i >= m || j >= n || land[i][j] == 0) {
            return;
        }

        // Mark visited
        land[i][j] = 0;

        // Update bottom-right coordinates
        coordinates[2] = Math.max(coordinates[2], i);
        coordinates[3] = Math.max(coordinates[3], j);

        // Explore four directions
        dfs(land, i + 1, j, coordinates);
        dfs(land, i - 1, j, coordinates);
        dfs(land, i, j + 1, coordinates);
        dfs(land, i, j - 1, coordinates);
    }
}