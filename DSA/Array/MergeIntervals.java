// Problem: Merge overlapping intervals.

import java.util.*;

public class MergeIntervals {

    public static void main(String[] args) {

        int[][] intervals = {
            {1,3},
            {2,6},
            {8,10},
            {15,18}
        };

        Arrays.sort(intervals, (a,b) -> a[0] - b[0]);

        ArrayList<int[]> ans = new ArrayList<>();

        ans.add(intervals[0]);

        for(int i = 1; i < intervals.length; i++) {

            int[] last = ans.get(ans.size() - 1);

            if(intervals[i][0] <= last[1]) {

                last[1] = Math.max(last[1], intervals[i][1]);

            } else {

                ans.add(intervals[i]);
            }
        }

        for(int[] interval : ans) {
            System.out.println(
                "[" + interval[0] + "," + interval[1] + "]"
            );
        }
    }
}