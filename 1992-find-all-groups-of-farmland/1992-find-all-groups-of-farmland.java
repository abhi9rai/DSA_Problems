import java.util.*;
class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> list = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1 &&
                    (i == 0 || land[i - 1][j] == 0) &&
                    (j == 0 || land[i][j - 1] == 0)) {

                    int r = i;
                    int c = j;

                    // Find bottom row
                    while (r + 1 < m && land[r + 1][j] == 1) {
                        r++;
                    }

                    // Find right column
                    while (c + 1 < n && land[i][c + 1] == 1) {
                        c++;
                    }

                    list.add(new int[]{i, j, r, c});
                }
            }
        }

        return list.toArray(new int[list.size()][]);
    }
}
