class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {

         if (intervals.length == 0) {
            return 0;
        }
        Arrays.sort(intervals, (first, second) -> Integer.compare(first[1], second[1]));
        
        int cnt = 1;
        int n = intervals.length;
        int lastendtime = intervals[0][1];
        for( int i=1;i<=n-1;i++){
            if(intervals[i][0]>=lastendtime){
                cnt = cnt+1;
                lastendtime = intervals[i][1];
            }
        }
        return n-cnt;
    }
}