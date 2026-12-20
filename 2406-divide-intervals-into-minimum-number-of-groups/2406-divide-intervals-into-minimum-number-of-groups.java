import java.util.Arrays;

class Solution {
    public int minGroups(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n];
        int[] ends = new int[n];

        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }

        Arrays.sort(starts);
        Arrays.sort(ends);

        int groups = 0;
        int j = 0; // pointer to the earliest-ending interval

        for (int i = 0; i < n; i++) {
            if (starts[i] > ends[j]) {
                j++;        // earliest group is free, so reuse it
            } else {
                groups++;   // overlaps with every active group, so open a new one
            }
        }

        return groups;
    }
}