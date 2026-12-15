class Solution {
    int m;
    int n;
    List<int[]> result = new ArrayList<>();
    int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

    private void dfs(int[][] land, int i, int j, int[] bottomRight) {
        land[i][j] = 0;

        bottomRight[0] = Math.max(bottomRight[0], i);
        bottomRight[1] = Math.max(bottomRight[1], j);

        for (int[] dir : directions) {
            int i_ = i + dir[0];
            int j_ = j + dir[1];

            if (i_ >= 0 && i_ < m && j_ >= 0 && j_ < n && land[i_][j_] == 1) {
                dfs(land, i_, j_, bottomRight);
            }
        }
    }

    public int[][] findFarmland(int[][] land) {
        m = land.length;
        n = land[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    int r1 = i;
                    int c1 = j;
                    int[] bottomRight = {-1, -1}; // stores {r2, c2}

                    dfs(land, i, j, bottomRight);
                    result.add(new int[]{r1, c1, bottomRight[0], bottomRight[1]});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}