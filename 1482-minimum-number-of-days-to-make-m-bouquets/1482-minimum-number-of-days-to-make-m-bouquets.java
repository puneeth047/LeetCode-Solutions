class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        long need = (long) m * k;
        if (need > bloomDay.length) return -1; // not enough flowers

        int lo = 1, hi = 0;
        for (int day : bloomDay) hi = Math.max(hi, day);

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (canMake(bloomDay, m, k, mid)) {
                hi = mid;       // try to make it faster
            } else {
                lo = mid + 1;   // need more days
            }
        }
        return lo;
    }

    private boolean canMake(int[] bloomDay, int m, int k, int day) {
        int bouquets = 0, flowers = 0;
        for (int b : bloomDay) {
            if (b <= day) {
                flowers++;
                if (flowers == k) {
                    bouquets++;
                    flowers = 0; // reset streak
                }
            } else {
                flowers = 0; // break in adjacency
            }
        }
        return bouquets >= m;
    }
}