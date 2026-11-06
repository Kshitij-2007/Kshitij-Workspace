// Problem: Count equal row and column pairs in a matrix.

import java.util.*;

public class EqualRowColumnPairs {

    public static int equalPairs(int[][] grid) {

        int n = grid.length;

        HashMap<String, Integer> map = new HashMap<>();

        // Store rows
        for (int i = 0; i < n; i++) {

            StringBuilder sb = new StringBuilder();

            for (int j = 0; j < n; j++) {
                sb.append(grid[i][j]).append(",");
            }

            String key = sb.toString();

            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        int count = 0;

        // Check columns
        for (int j = 0; j < n; j++) {

            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < n; i++) {
                sb.append(grid[i][j]).append(",");
            }

            String key = sb.toString();

            count += map.getOrDefault(key, 0);
        }

        return count;
    }

    public static void main(String[] args) {

        int[][] grid = {
            {3, 2, 1},
            {1, 7, 6},
            {2, 7, 7}
        };

        System.out.println(equalPairs(grid));
    }
}