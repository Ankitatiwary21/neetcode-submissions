class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        
        int n = intervals.length;
        
        int count = 0;
        int i = 1;
        
        int[] lastInterval = intervals[0];
        
        while (i < n) {
            
            int curr_end = intervals[i][1];
            int curr_start = intervals[i][0];
            
            int last_end = lastInterval[1];
            
            if (curr_start >= last_end) {
                lastInterval = intervals[i];
            } 
            else if (curr_end >= last_end) {
                count++;
            } 
            else {
                lastInterval = intervals[i];
                count++;
            }
            
            i++;
        }
        
        return count;
    }
}
