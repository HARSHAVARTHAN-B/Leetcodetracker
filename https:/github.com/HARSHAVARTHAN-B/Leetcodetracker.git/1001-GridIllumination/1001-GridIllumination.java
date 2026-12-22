// Last updated: 12/22/2026, 2:23:41 PM
import java.util.*;

class Solution {
    Map<Integer, Integer> row = new HashMap<>();
    Map<Integer, Integer> col = new HashMap<>();
    Map<Integer, Integer> diag = new HashMap<>();
    Map<Integer, Integer> anti = new HashMap<>();
    Set<Long> lampsSet = new HashSet<>();

    int[][] dirs = {
        {0,0},{-1,-1},{-1,0},{-1,1},
        {0,-1},{0,1},{1,-1},{1,0},{1,1}
    };

    public int[] gridIllumination(int n, int[][] lamps, int[][] queries) {

        // Add unique lamps
        for (int[] lamp : lamps) {
            int r = lamp[0], c = lamp[1];
            long key = ((long) r << 32) | (c & 0xffffffffL);

            if (lampsSet.contains(key))
                continue;

            lampsSet.add(key);

            row.put(r, row.getOrDefault(r, 0) + 1);
            col.put(c, col.getOrDefault(c, 0) + 1);
            diag.put(r - c, diag.getOrDefault(r - c, 0) + 1);
            anti.put(r + c, anti.getOrDefault(r + c, 0) + 1);
        }

        int[] ans = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {
            int r = queries[i][0];
            int c = queries[i][1];

            if (row.getOrDefault(r, 0) > 0 ||
                col.getOrDefault(c, 0) > 0 ||
                diag.getOrDefault(r - c, 0) > 0 ||
                anti.getOrDefault(r + c, 0) > 0) {
                ans[i] = 1;
            }

            // Turn off lamp in query cell and adjacent cells
            for (int[] d : dirs) {
                int nr = r + d[0];
                int nc = c + d[1];

                if (nr < 0 || nr >= n || nc < 0 || nc >= n)
                    continue;

                long key = ((long) nr << 32) | (nc & 0xffffffffL);

                if (!lampsSet.contains(key))
                    continue;

                lampsSet.remove(key);

                decrease(row, nr);
                decrease(col, nc);
                decrease(diag, nr - nc);
                decrease(anti, nr + nc);
            }
        }

        return ans;
    }

    private void decrease(Map<Integer, Integer> map, int key) {
        int val = map.get(key);
        if (val == 1)
            map.remove(key);
        else
            map.put(key, val - 1);
    }
}